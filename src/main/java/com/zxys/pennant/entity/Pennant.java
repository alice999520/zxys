package com.zxys.pennant.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 锦旗
 *
 * @author fuqiang
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("pennant")
public class Pennant implements Serializable {

    /**
     * 主键
     */
    @NotNull(message = "[主键]不能为空")
    @Schema(description = "主键")
    private String id;

    @TableField(exist = false)
    private Date startOrderDate;
    @TableField(exist = false)
    private Date endOrderDate;
    /**
     * 订单日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @NotNull(message = "[订单日期]不能为空")
    @Schema(description = "订单日期")
    private Date orderDate;
    /**
     * 订单号
     */
    @NotNull(message = "[订单号]不能为空")
    @Schema(description = "订单号")
    private String orderId;
    /**
     * 收货人信息
     */
    @NotBlank(message = "[收货人信息]不能为空")
    @Size(max = 2000, message = "编码长度不能超过2000")
    @Schema(description = "收货人信息")
    @Length(max = 2000, message = "编码长度不能超过2,000")
    private String info;
    /**
     * 锦旗款式
     */
    @NotBlank(message = "[锦旗款式]不能为空")
    @Size(max = 2000, message = "编码长度不能超过2000")
    @Schema(description = "锦旗款式")
    @Length(max = 2000, message = "编码长度不能超过2,000")
    private String style;
    /**
     * 配件
     */
    @Schema(description = "配件")
    private String fittings;

    /**
     * 是否重复
     */
    @Schema(description = "订单ID是否能重复 1是 2否")
    private Integer isRepeat;
    /**
     * 数量
     */
    @NotNull(message = "[数量]不能为空")
    @Schema(description = "数量")
    private Integer count;
    /**
     * 锦旗文案
     */
    @NotBlank(message = "[锦旗文案]不能为空")
    @Size(max = 2000, message = "编码长度不能超过2000")
    @Schema(description = "锦旗文案")
    @Length(max = 2000, message = "编码长度不能超过2,000")
    private String text;
    /**
     * 备注
     */
    @Size(max = 2000, message = "编码长度不能超过2000")
    @Schema(description = "备注")
    @Length(max = 2000, message = "编码长度不能超过2,000")
    private String remark;
    /**
     * 效果图
     */
    @Size(max = 300, message = "编码长度不能超过300")
    @Schema(description = "效果图")
    @Length(max = 300, message = "编码长度不能超过300")
    private String picture;
    /**
     * 销售人
     */
    @Size(max = 10, message = "编码长度不能超过10")
    @Schema(description = "销售人")
    @Length(max = 10, message = "编码长度不能超过10")
    private String salesman;
    /**
     * 销售人ID
     */
    @Schema(description = "销售人ID")
    private String salesmanId;
    /**
     * 付款价格
     */
    @Schema(description = "付款价格")
    private BigDecimal pay;
    /**
     * 成本
     */
    @Schema(description = "成本")
    private BigDecimal cost;
    /**
     * 备注2
     */
    @Size(max = 255, message = "编码长度不能超过255")
    @Schema(description = "备注2")
    @Length(max = 255, message = "编码长度不能超过255")
    private String remarks;
    /**
     * 开票信息
     */
    @Size(max = 255, message = "编码长度不能超过255")
    @Schema(description = "开票信息")
    @Length(max = 255, message = "编码长度不能超过255")
    private String billInfo;
    /**
     * 售后责任方
     */
    @Size(max = 38, message = "编码长度不能超过38")
    @Schema(description = "售后责任方")
    @Length(max = 38, message = "编码长度不能超过38")
    private String afterSaleSide;
    /**
     * 售后赔偿金额
     */
    @Schema(description = "售后赔偿金额")
    private BigDecimal afterSalePay;
    /**
     * 版本号
     */
    @Schema(description = "版本号")
    private Integer objectVersionNumber;
    /**
     * 创建日期
     */
    @Schema(description = "创建日期")
    private Date creationDate;
    /**
     * 更新日期
     */
    @Schema(description = "更新日期")
    private Date lastUpdateDate;
    /**
     * 更新人ID
     */
    @Size(max = 10, message = "编码长度不能超过38")
    @Schema(description = "更新人ID")
    @Length(max = 38, message = "编码长度不能超过38")
    private String lastUpdateBy;
    /**
     * 是否删除 1是 2否
     */
    @TableLogic
    @Schema(description = "是否删除 1是 2否")
    private Integer deleted;

    /**
     * 是否售后 1是 2否
     */
    @Schema(description = "是否售后 1是 2否")
    private Integer afterSales;

    /**
     * 厂家
     */
    @Schema(description = "厂家")
    private Integer factory;

    /**
     * 订单状态是否可以修改 1是 2 否
     */
    @Schema(description = "订单状态是否可以修改 1是 2 否")
    private String lockStatus;

    /**
     * 快递单号
     */
    @Schema(description = "快递单号")
    private String deliveryId;

    /**
     * 快递公司 8默认顺丰
     */
    @Schema(description = "快递公司 8默认顺丰")
    private String delivery;

    /**
     * 订单状态 0已登记 1已下单2待发货3待结账4已完成
     */
    @Schema(description = "订单状态 0已登记 1已下单2待发货3待结账4已完成")
    private Integer orderStatus;

    /**
     * 通用字段1
     */
    @Schema(description = "通用字段1")
    private String generalField1;

    /**
     * 通用字段2
     */
    @Schema(description = "通用字段2")
    private String generalField2;

    /**
     * 通用字段3
     */
    @Schema(description = "通用字段3")
    private String generalField3;

    /**
     * 通用字段4
     */
    @Schema(description = "通用字段4")
    private String generalField4;

    /**
     * 通用字段5
     */
    @Schema(description = "通用字段5")
    private String generalField5;


}
