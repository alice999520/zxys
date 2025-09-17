package com.zxys.role.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @author fuqiang
 * @TableName role_permission
 */
@TableName(value = "role_permission")
@Data
public class RolePermission implements Serializable {
    private String roleId;

    private String permissionId;
}
