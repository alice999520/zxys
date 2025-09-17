package com.zxys.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zxys.user.entity.User;

import java.util.List;

/**
 * @author fuqiang
 */
public interface UserService {
    /**
     * 查询所有锦旗信息
     *
     * @return 列表
     */
    List<User> selectList();

    /**
     * 分页查询所有
     *
     * @param page 分页参数
     * @param user 查询条件
     * @return 分页
     */
    IPage<User> selectPage(Page<User> page, User user);

    /**
     * 根据条件查询
     *
     * @param user 查询条件
     * @return 用户信息
     */
    List<User> getUser(User user);

    /**
     * 根据登录名查询
     *
     * @param loginName 订单号
     * @return 用户信息
     */
    User getByLoginName(String loginName);


    /**
     * 根据登录名删除
     *
     * @param loginName 订单号
     * @return 成功?
     */
    String delByLoginName(String loginName);

    /**
     * 添加
     *
     * @param user 用户信息
     * @return 用户信息
     */
    User add(User user);

    /**
     * 修改
     *
     * @param user 用户信息
     * @return 用户信息
     */
    User update(User user);
}
