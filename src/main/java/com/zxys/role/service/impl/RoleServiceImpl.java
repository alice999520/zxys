package com.zxys.role.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zxys.role.entity.Role;
import com.zxys.role.mapper.RoleMapper;
import com.zxys.role.service.RoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author fuqiang
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role>
        implements RoleService {

    @Resource
    private RoleMapper roleMapper;

    @Override
    public List<Role> selectList() {
        return roleMapper.selectList(null);
    }

    @Override
    public IPage<Role> selectPage(Page<Role> page, Role role) {
        return roleMapper.selectPage(page, new QueryWrapper<>(role));
    }

    @Override
    public List<Role> getRole(Role role) {
        return roleMapper.selectList(new QueryWrapper<>(role));
    }

    @Override
    public List<Role> getRoleByUserId(String userId) {
        return roleMapper.getRoleByUserId(userId);
    }

    @Override
    public String delBySn(String sn) {
        QueryWrapper<Role> wrapper = new QueryWrapper<>();
        wrapper.eq("SN", sn);
        roleMapper.delete(wrapper);
        return "删除成功";
    }

    @Override
    public Role add(Role role) {
        roleMapper.insert(role);
        return role;
    }

    @Override
    public Role update(Role role) {
        roleMapper.updateById(role);
        return role;
    }
}




