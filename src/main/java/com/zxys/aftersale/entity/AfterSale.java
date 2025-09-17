package com.zxys.aftersale.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 售后实体类
 *
 * @author fuqiang
 * @TableName after_sale
 */
@TableName(value = "after_sale")
@Data
public class AfterSale implements Serializable {
    /**
     * 主键
     */
    @TableId
    private String id;

    /**
     * 需要售后的订单号
     */
    private String orderId;

    /**
     * 售后责任方  厂商 卖家
     */
    private String respPartyId;

    /**
     * 售后金额
     */
    private BigDecimal pay;

    /**
     * 备注
     */
    private String remark;

    /**
     * 是否删除
     */
    private Integer isDeleted;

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
