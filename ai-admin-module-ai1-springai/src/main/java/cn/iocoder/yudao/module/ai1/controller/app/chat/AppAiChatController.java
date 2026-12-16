package cn.iocoder.yudao.module.ai1.controller.app.chat;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.ai1.dal.dataobject.agent.AiAgentDO;
import cn.iocoder.yudao.module.ai1.dal.dataobject.model.AiModelDO;
import cn.iocoder.yudao.module.ai1.enums.model.AiModelTypeEnum;
import cn.iocoder.yudao.module.ai1.enums.model.AiPlatformEnum;
import cn.iocoder.yudao.module.ai1.service.agent.AiAgentService;
import cn.iocoder.yudao.module.ai1.service.model.AiModelService;
import cn.iocoder.yudao.module.ai1.util.AiChatUtils;
import com.google.common.collect.ImmutableList;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "用户 App - AI 对话代理")
@RestController
@RequestMapping("/ai1/app")
@Validated
public class AppAiChatController {

    @Resource
    private AiModelService modelService;
    @Resource
    private AiAgentService agentService;

    @GetMapping("/config")
    @Operation(summary = "获取当前生效的 AI 配置（不包含密钥）")
    public CommonResult<AppAiConfigRespVO> getConfig() {
        AiModelDO model = modelService.getRequiredDefaultModel(AiModelTypeEnum.CHAT.getType());
        AppAiConfigRespVO result = new AppAiConfigRespVO();
        result.setName(model.getName());
        result.setModel(model.getModel());
        result.setTemperature(model.getTemperature());
        result.setMaxTokens(model.getMaxTokens());
        return success(result);
    }

    @PostMapping("/chat")
    @Operation(summary = "由后台代理调用当前 Agent 的模型")
    public CommonResult<AppAiChatRespVO> chat(@Valid @RequestBody AppAiChatReqVO reqVO) {
        Long userId = getLoginUserId();
        AiAgentDO agent = agentService.validateAgentUsable(reqVO.getAgentId(), userId);
        AiModelDO model = modelService.validateChatModel(agent.getProviderId(), agent.getModelId());
        try {
            ChatResponse response = modelService.getChatModel(model.getId()).call(new Prompt(ImmutableList.of(
                    new SystemMessage(agent.getSystemPrompt()), new UserMessage(reqVO.getMessage())),
                    AiChatUtils.buildChatOptions(AiPlatformEnum.validatePlatform(model.getPlatform()), model.getModel(),
                            agent.getTemperature() != null ? agent.getTemperature() : model.getTemperature(),
                            agent.getMaxTokens() != null ? agent.getMaxTokens() : model.getMaxTokens())));
            AppAiChatRespVO result = new AppAiChatRespVO();
            result.setContent(AiChatUtils.getChatResponseContent(response));
            return success(result);
        } catch (Exception ex) {
            // Do not return provider URLs, credentials, or raw upstream error messages to the App.
            return CommonResult.error(500, "模型暂时不可用");
        }
    }

    @Data
    public static class AppAiConfigRespVO {
        private String name;
        private String model;
        private Double temperature;
        private Integer maxTokens;
    }

    @Data
    public static class AppAiChatReqVO {
        @NotNull
        private Long agentId;
        @NotBlank
        @Size(max = 4000)
        private String message;
    }

    @Data
    public static class AppAiChatRespVO {
        private String content;
        private String error;
    }
}
