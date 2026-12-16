<template>
  <div class="workspace-home">
    <el-card shadow="never" class="welcome-card">
      <div class="welcome-content">
        <div class="eyebrow">AI-ADMIN · WORKSPACE</div>
        <h1>欢迎回来，{{ username }}</h1>
        <p>在这里管理人员、商品、订单和大模型配置。选择下方入口开始工作。</p>
      </div>
    </el-card>

    <div class="section-heading">
      <h2>常用功能</h2>
      <span>按当前账号的权限访问相应页面</span>
    </div>
    <el-row :gutter="16">
      <el-col v-for="item in sections" :key="item.title" :xs="24" :sm="12" :lg="6">
        <el-card shadow="hover" class="entry-card" @click="router.push(item.path)">
          <div class="entry-icon" :style="{ color: item.color, backgroundColor: item.background }">
            <Icon :icon="item.icon" :size="24" />
          </div>
          <h3>{{ item.title }}</h3>
          <p>{{ item.description }}</p>
          <span class="entry-link">进入管理 <Icon icon="ep:right" /></span>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script lang="ts" setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/modules/user'

defineOptions({ name: 'Index' })

const router = useRouter()
const userStore = useUserStore()
const username = computed(() => userStore.getUser.nickname || '管理员')

const sections = [
  { title: '人员管理', description: '查看用户信息与人员数据', path: '/system/user', icon: 'ep:user', color: '#347edf', background: '#eaf2ff' },
  { title: '商品管理', description: '维护商品信息与上下架状态', path: '/mall/product/spu', icon: 'ep:goods', color: '#159eb4', background: '#e5f9fb' },
  { title: '订单管理', description: '查看订单明细与处理进度', path: '/mall/trade/order', icon: 'ep:document', color: '#dc7e25', background: '#fff3e6' },
  { title: '大模型配置', description: '管理模型参数和服务配置', path: '/ai1/model', icon: 'ep:setting', color: '#8953cb', background: '#f4edff' }
]
</script>

<style scoped lang="scss">
.workspace-home { padding: 8px; }
.welcome-card { background: linear-gradient(115deg, #132343, #244c78); border: 0; color: white; }
.welcome-content { padding: 24px 16px; }
.eyebrow { color: #83dce9; font-size: 12px; font-weight: 700; letter-spacing: .16em; }
h1 { margin: 14px 0 10px; font-size: 28px; }
.welcome-content p { margin: 0; color: #d3e1f0; }
.section-heading { display: flex; align-items: baseline; gap: 12px; margin: 28px 0 16px; }
.section-heading h2 { margin: 0; font-size: 18px; }
.section-heading span { color: #8993a3; font-size: 13px; }
.entry-card { min-height: 200px; margin-bottom: 16px; cursor: pointer; }
.entry-icon { display: grid; width: 44px; height: 44px; border-radius: 12px; place-items: center; }
.entry-card h3 { margin: 18px 0 8px; font-size: 16px; }
.entry-card p { margin: 0; color: #768194; font-size: 13px; }
.entry-link { display: inline-flex; align-items: center; gap: 5px; margin-top: 20px; color: #347edf; font-size: 13px; }
@media (max-width: 600px) { .section-heading { flex-direction: column; gap: 4px; } }
</style>
