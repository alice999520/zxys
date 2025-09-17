package com.zxys.role.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @author fuqiang
 * @TableName role
 */
@TableName(value = "role")
@Data
public class Role implements Serializable {
    private String id;

    private String name;

    private String sn;

}
