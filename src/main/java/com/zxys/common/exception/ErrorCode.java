package com.zxys.common.exception;

import com.zxys.common.utils.Utils;

/**
 * 自定义异常编码
 *
 * @author fuqiang
 */
public class ErrorCode {
    private final String code;
    private final String message;

    /**
     * 创建异常错误编码对象
     *
     * @param actionCode 功能编码
     * @param code       错误编码
     * @param message    错误描述
     */
    public ErrorCode(String actionCode, String code, String message) {
        this.code = Utils.addStringBySpace("-", actionCode, code);
        this.message = message;
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }


}
