package com.zxys.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zxys.common.utils.Utils;
import com.zxys.role.entity.Role;
import com.zxys.role.service.RoleService;
import com.zxys.user.entity.User;
import com.zxys.user.joint.constants.Constants;
import com.zxys.user.joint.constants.ErrorCodeConstants;
import com.zxys.user.mapper.UserMapper;
import com.zxys.user.service.UserService;
import com.zxys.common.utils.ErrorUtils;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


/**
 * @author fuqiang
 */
@Service
public class UserServiceImpl implements UserService, UserDetailsService {
    @Resource
    private UserMapper userMapper;
    @Resource
    private RoleService roleService;

    @Override
    public List<User> selectList() {
        return userMapper.selectList(null);
    }

    @Override
    public IPage<User> selectPage(Page<User> page, User user) {
        QueryWrapper<User> query = new QueryWrapper<>(user);
        return userMapper.selectPage(page, query);
    }

    @Override
    public List<User> getUser(User user) {
        QueryWrapper<User> query = new QueryWrapper<>(user);
        return userMapper.selectList(query);
    }

    @Override
    public User getByLoginName(String loginName) {
        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("LOGIN_NAME", loginName);
        User user = userMapper.selectOne(query);
        if (ObjectUtils.isEmpty(user)) {
            ErrorUtils.throwError(ErrorCodeConstants.USER_0001);
        }
        return user;
    }

    @Override
    public UserDetails loadUserByUsername(String loginName) throws UsernameNotFoundException {
        User user = getByLoginName(loginName);
        List<Role> roles = roleService.getRoleByUserId(user.getId());
        List<GrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getSn()))
                .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(
                user.getLoginName(), user.getPassword(), authorities
        );
    }

    @Override
    public String delByLoginName(String loginName) {
        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("LOGIN_NAME", loginName);
        User byLoginName = getByLoginName(loginName);
        if (ObjectUtils.isEmpty(byLoginName)) {
            ErrorUtils.throwError(ErrorCodeConstants.USER_0001);
        }
        userMapper.delete(query);
        //补全信息
        byLoginName.setLastUpdateDate(new Date());
        byLoginName.setLastUpdateBy(Utils.getCurrentUsername());
        userMapper.updateById(byLoginName);
        return "删除成功";
    }

    @Override
    public User add(User user) {
        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("LOGIN_NAME", user.getLoginName());
        User byLoginName = userMapper.selectOne(query);
        if (ObjectUtils.isNotEmpty(byLoginName)) {
            ErrorUtils.throwError(ErrorCodeConstants.USER_0002);
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword()));
        //补全信息
        String username = Utils.getCurrentUsername();
        user.setDeleted(Constants.NO);
        user.setObjectVersionNumber(0);
        user.setCreationDate(new Date());
        user.setCreationBy(username);
        user.setLastUpdateDate(new Date());
        user.setLastUpdateBy(username);
        userMapper.insert(user);
        return user;
    }

    @Override
    public User update(User user) {
        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("LOGIN_NAME", user.getLoginName());
        User byLoginName = getByLoginName(user.getLoginName());
        if (ObjectUtils.isEmpty(byLoginName)) {
            ErrorUtils.throwError(ErrorCodeConstants.USER_0001);
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword()));
        //补全信息
        user.setLastUpdateDate(new Date());
        user.setLastUpdateBy(Utils.getCurrentUsername());
        userMapper.updateById(user);
        return user;
    }
}




