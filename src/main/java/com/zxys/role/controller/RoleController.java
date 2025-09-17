package com.zxys.role.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.role.entity.Role;
import com.zxys.role.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色
 *
 * @author fu qiang
 * @date 2025/4/10
 */
@Tag(name = "角色管理", description = "角色管理相关接口")
@RestController("角色管理")
@RequestMapping("/role")
public class RoleController {
    @Resource
    private RoleService roleService;

    @ScanPermission(name = "查询所有", desc = "查询所有角色信息")
    @Operation(summary = "查询所有", description = "查询所有角色信息")
    @PostMapping("/list")
    public List<Role> list() {
        return roleService.selectList();
    }

    @ScanPermission(name = "分页查询所有", desc = "分页查询所有角色信息")
    @Operation(summary = "分页查询所有", description = "分页查询所有角色信息")
    @PostMapping("/page")
    public IPage<Role> getRolesByPage(int pageNum, int pageSize, @RequestBody Role role) {
        Page<Role> page = new Page<>(pageNum, pageSize);
        return roleService.selectPage(page, role);
    }

    @ScanPermission(name = "根据条件查询", desc = "根据条件查询角色信息")
    @Operation(summary = "根据条件查询", description = "根据条件查询角色信息")
    @PostMapping("/getRole")
    public List<Role> getRole(@RequestBody Role role) {
        return roleService.getRole(role);
    }

    @ScanPermission(name = "根据SN删除", desc = "根据SN删除角色信息")
    @Operation(summary = "根据SN删除", description = "根据SN删除角色信息")
    @PostMapping("/delBySn/{sn}")
    public String delBySn(@PathVariable String sn) {
        return roleService.delBySn(sn);
    }

    @ScanPermission(name = "新增角色信息", desc = "新增角色信息")
    @Operation(summary = "新增用户", description = "新增角色信息")
    @PostMapping("/add")
    public Role add(@RequestBody Role role) {
        return roleService.add(role);
    }

    @ScanPermission(name = "修改角色信息", desc = "修改角色信息")
    @Operation(summary = "修改角色信息", description = "修改角色信息")
    @PostMapping("/update")
    public Role update(@RequestBody Role role) {
        return roleService.update(role);
    }
}
