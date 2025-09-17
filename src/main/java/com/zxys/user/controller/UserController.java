package com.zxys.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.user.entity.User;
import com.zxys.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理
 *
 * @author fu qiang
 * @date 2025/4/8 0008
 */
@Tag(name = "用户", description = "用户相关接口")
@RestController("用户")
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @ScanPermission(name = "查询所有", desc = "查询所有用户信息")
    @Operation(summary = "查询所有", description = "查询所有用户信息")
    @PostMapping("/list")
//    @PreAuthorize("hasRole('ROLE_SUP_ADMIN')")
    public List<User> list() {
        return userService.selectList();
    }

    @ScanPermission(name = "分页查询所有", desc = "分页查询所有用户信息")
    @Operation(summary = "分页查询所有", description = "分页查询所有用户信息")
    @PostMapping("/page")
    public IPage<User> getUsersByPage(int pageNum, int pageSize, @RequestBody User user) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return userService.selectPage(page, user);
    }

    @ScanPermission(name = "根据条件查询", desc = "根据条件查询用户信息")
    @Operation(summary = "根据条件查询", description = "根据条件查询用户信息")
    @PostMapping("/getUser")
    public List<User> getUser(@RequestBody User user) {
        return userService.getUser(user);
    }

    @ScanPermission(name = "根据登录名查询", desc = "根据登录名查询用户信息")
    @Operation(summary = "根据登录名查询", description = "根据登录名查询用户信息")
    @PostMapping("/getByLoginName/{loginName}")
    public User getByLoginName(@PathVariable String loginName) {
        return userService.getByLoginName(loginName);
    }

    @ScanPermission(name = "根据登录名删除", desc = "根据登录名删除用户信息")
    @Operation(summary = "根据登录名删除", description = "根据登录名删除用户信息")
    @PostMapping("/delByLoginName/{loginName}")
    public String delByLoginName(@PathVariable String loginName) {
        return userService.delByLoginName(loginName);
    }

    @ScanPermission(name = "新增用户信息", desc = "新增用户信息")
    @Operation(summary = "新增用户", description = "新增用户信息")
    @PostMapping("/add")
    public User add(@RequestBody User user) {
        return userService.add(user);
    }

    @ScanPermission(name = "修改用户信息", desc = "修改用户信息")
    @Operation(summary = "修改用户信息", description = "修改用户信息")
    @PostMapping("/update")
    public User update(@RequestBody User user) {
        return userService.update(user);
    }
}
