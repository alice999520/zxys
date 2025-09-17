package com.zxys.sys.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 数据字典类型表
 *
 * @author fuqiang
 * @TableName dict_type
 */
@TableName(value = "dict_type")
@Data
public class DictType implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private String id;

    /**
     * 字典类型编码
     */
    private String typeCode;

    /**
     * 字典类型名称
     */
    private String typeName;

    /**
     * 描述
     */
    private String description;

    /**
     * 状态 1启用，0禁用
     */
    private Integer status;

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
    private Integer creationBy;

    /**
     * 更新日期
     */
    private Date lastUpdateDate;

    /**
     * 更新人ID
     */
    private String lastUpdateBy;

}
