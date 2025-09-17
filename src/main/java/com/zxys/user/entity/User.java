package com.zxys.user.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * @author fuqiang
 * @TableName user
 */
@TableName(value = "user")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {
    /**
     * 主键
     */
    @TableId
    private String id;

    /**
     * 昵称
     */
    private String userName;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 登录名
     */
    private String loginName;

    /**
     * 密码
     */
    private String password;

    /**
     * 权限等级 1超级管理员 2管理用户 3普通用户 4 兼职用户 5厂商用户
     */
    private Integer level;

    /**
     * 版本号
     */
    private Integer objectVersionNumber;

    /**
     * 创建日期
     */
    private Date creationDate;

    /**
     * 创建人ID
     */
    private String creationBy;

    /**
     * 更新日期
     */
    private Date lastUpdateDate;

    /**
     * 更新人ID
     */
    private String lastUpdateBy;

    /**
     * 是否删除 1是 2 否
     */
    private Integer deleted;

}
