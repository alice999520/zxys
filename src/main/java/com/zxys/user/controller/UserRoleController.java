package com.zxys.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.entity.AjaxResult;
import com.zxys.user.entity.UserRole;
import com.zxys.user.service.UserRoleService;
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
 * 用户分配角色
 *
 * @author fu qiang
 * @date 2025/4/25 0025
 */
@Tag(name = "用户角色管理", description = "用户角色管理")
@RestController("用户角色管理")
@RequestMapping("/userRole")
public class UserRoleController {
    @Resource
    private UserRoleService userRoleService;

    @ScanPermission(name = "根据用户ID查询分配的角色", desc = "根据用户ID查询分配的角色")
    @Operation(summary = "根据用户ID查询分配的角色", description = "根据用户ID查询分配的角色")
    @PostMapping("/getRole/{userId}")
    public AjaxResult getRole(@PathVariable String userId) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("USER_ID", userId);
        return AjaxResult.me().setData(userRoleService.list(queryWrapper));
    }

    @ScanPermission(name = "根据用户ID分配的角色", desc = "根据用户ID分配的角色")
    @Operation(summary = "根据用户ID分配的角色", description = "根据用户ID分配的角色")
    @PostMapping("/allocation")
    public AjaxResult allocation(String userId, String[] roleIds) {
        List<UserRole> insert = new ArrayList<>();
        for (String roleId : roleIds) {
            UserRole userRole = new UserRole();
            userRole.setRoleId(roleId);
            userRole.setUserId(userId);
            insert.add(userRole);
        }
        return AjaxResult.me().setData(userRoleService.saveBatch(insert));
    }

    @ScanPermission(name = "根据用户ID删除分配的角色", desc = "根据用户ID删除分配的角色")
    @Operation(summary = "根据用户ID删除分配的角色", description = "根据用户ID删除分配的角色")
    @PostMapping("/del")
    public AjaxResult del(String userId, String[] roleIds) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        for (String roleId : roleIds) {
            queryWrapper.eq("ROLE_ID", roleId);
            queryWrapper.eq("USER_ID", userId);
        }
        return AjaxResult.me().setData(userRoleService.remove(queryWrapper));
    }
}
