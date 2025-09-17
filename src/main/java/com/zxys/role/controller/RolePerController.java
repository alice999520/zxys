package com.zxys.role.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.entity.AjaxResult;
import com.zxys.common.permission.service.PermissionService;
import com.zxys.role.entity.RolePermission;
import com.zxys.role.service.RolePermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * 角色分配权限
 *
 * @author fu qiang
 * @date 2025/4/25 0025
 */
@Tag(name = "角色权限管理", description = "角色权限管理")
@RestController("角色权限管理")
@RequestMapping("/rolePer")
public class RolePerController {
    @Resource
    private RolePermissionService rolePermissionService;
    @Resource
    private PermissionService permissionService;

    @ScanPermission(name = "查询全部权限", desc = "查询全部权限")
    @Operation(summary = "查询全部权限", description = "查询全部权限")
    @PostMapping("/listPer")
    public AjaxResult listPer() {
        return AjaxResult.me().setData(permissionService.list());
    }

    @ScanPermission(name = "根据角色ID查询分配的权限", desc = "根据角色ID查询分配的权限")
    @Operation(summary = "根据角色ID查询分配的权限", description = "根据角色ID查询分配的权限")
    @PostMapping("/getRole/{roleId}")
    public AjaxResult getRole(@PathVariable String roleId) {
        QueryWrapper<RolePermission> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("ROLE_ID", roleId);
        return AjaxResult.me().setData(rolePermissionService.list(queryWrapper));
    }

    @ScanPermission(name = "根据角色ID分配的权限", desc = "根据角色ID分配的权限")
    @Operation(summary = "根据角色ID分配的权限", description = "根据角色ID分配的权限")
    @PostMapping("/allocation")
    public AjaxResult allocation(String roleId, String[] perIds) {
        List<RolePermission> insert = new ArrayList<>();
        for (String perId : perIds) {
            RolePermission rolePermission = new RolePermission();
            rolePermission.setRoleId(roleId);
            rolePermission.setPermissionId(perId);
            insert.add(rolePermission);
        }
        return AjaxResult.me().setData(rolePermissionService.saveBatch(insert));
    }

    @ScanPermission(name = "根据角色ID删除分配的权限", desc = "根据角色ID删除分配的权限")
    @Operation(summary = "根据角色ID删除分配的权限", description = "根据角色ID删除分配的权限")
    @PostMapping("/del")
    public AjaxResult del(String roleId, String[] perIds) {
        QueryWrapper<RolePermission> queryWrapper = new QueryWrapper<>();
        for (String perId : perIds) {
            queryWrapper.eq("ROLE_ID", roleId);
            queryWrapper.eq("PERMISSION_ID", perId);
        }
        return AjaxResult.me().setData(rolePermissionService.remove(queryWrapper));
    }
}
