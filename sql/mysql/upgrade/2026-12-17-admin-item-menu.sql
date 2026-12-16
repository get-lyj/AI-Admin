-- Generated admin_item CRUD menu; repeatable for the local AI-Admin database.
-- The "基础设施" parent menu is id 2 in this installation.
START TRANSACTION;
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, status, component_name)
SELECT '物品管理', '', 2, 0, 2, 'item', '', 'infra/item/index', 0, 'Item'
WHERE NOT EXISTS (SELECT 1 FROM system_menu WHERE parent_id = 2 AND path = 'item' AND deleted = b'0');
SET @item_menu_id = (SELECT id FROM system_menu WHERE parent_id = 2 AND path = 'item' AND deleted = b'0' ORDER BY id LIMIT 1);
INSERT INTO system_menu (name, permission, type, sort, parent_id, path, icon, component, status)
SELECT btn.name, btn.permission, 3, btn.sort, @item_menu_id, '', '', '', 0
FROM (
    SELECT '物品查询' name, 'infra:item:query' permission, 1 sort
    UNION ALL SELECT '物品创建', 'infra:item:create', 2
    UNION ALL SELECT '物品更新', 'infra:item:update', 3
    UNION ALL SELECT '物品删除', 'infra:item:delete', 4
    UNION ALL SELECT '物品导出', 'infra:item:export', 5
) AS btn
WHERE NOT EXISTS (SELECT 1 FROM system_menu m WHERE m.parent_id = @item_menu_id AND m.permission = btn.permission AND m.deleted = b'0');
COMMIT;