package com.zxys.role.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zxys.role.entity.Role;

import java.util.List;

/**
 * @author fuqiang
 */
public interface RoleService extends IService<Role> {

    /**
     * 查询所有
     *
     * @return List<Role>
     */
    List<Role> selectList();

    /**
     * 分页查询所有
     *
     * @param page 分页条件
     * @param role 查询条件
     * @return IPage<Role>
     */
    IPage<Role> selectPage(Page<Role> page, Role role);

    /**
     * 根据条件查询
     *
     * @param role 条件
     * @return List<Role>
     */
    List<Role> getRole(Role role);

    /**
     * 根据条件查询
     *
     * @param userId 条件
     * @return List<Role>
     */
    List<Role> getRoleByUserId(String userId);

    /**
     * 根据SN删除
     *
     * @param sn sn
     * @return List<Role>
     */
    String delBySn(String sn);

    /**
     * 修改角色信息
     *
     * @param role 角色
     * @return Role
     */
    Role add(Role role);

    /**
     * 修改角色信息
     *
     * @param role 角色
     * @return Role
     */
    Role update(Role role);
}
