package com.zxys.common.permission.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 权限
 *
 * @author fuqiang
 * @TableName permission
 */
@TableName(value = "permission")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Permission implements Serializable {
    private String id;

    private String name;

    private String resource;

    private String descs;

    private String sn;

}
