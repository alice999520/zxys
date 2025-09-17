package com.zxys.user.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @author fuqiang
 * @TableName user_role
 */
@TableName(value = "user_role")
@Data
public class UserRole implements Serializable {

    @TableId
    private String userId;

    private String roleId;

}
