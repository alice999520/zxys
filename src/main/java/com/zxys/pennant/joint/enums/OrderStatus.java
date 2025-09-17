package com.zxys.pennant.joint.enums;

/**
 * 订单状态枚举
 *
 * @author fuqiang
 */

public enum OrderStatus {
    /**
     * 订单状态 0已登记 1已下单2待发货3待结账4已完成
     */
    REGISTERED(0, "已登记"),
    ORDERED(1, "已下单"),
    TO_BE_SHIPPED(2, "待发货"),
    TO_BE_SETTLED(3, "待结账"),
    COMPLETED(4, "已完成");

    private final int code;
    private final String description;

    OrderStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static OrderStatus fromCode(int code) {
        for (OrderStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知订单状态码: " + code);
    }

    public static boolean existsByCode(int code) {
        for (OrderStatus status : values()) {
            if (status.code == code) {
                return true;
            }
        }
        return false;
    }
}
