package com.zxys.sys.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 数据字典项表
 *
 * @author fuqiang
 * @TableName dict_item
 */
@TableName(value = "dict_item")
@Data
public class DictItem implements Serializable {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 字典类型编码
     */
    private String typeCode;

    /**
     * 字典项编码
     */
    private String itemCode;

    /**
     * 字典项名称
     */
    private String itemName;

    /**
     * 排序值
     */
    private Integer sortOrder;

    /**
     * 状态 1启用，0禁用
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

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
