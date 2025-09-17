package com.zxys.common.exception;

/**
 * 自定义异常
 *
 * @author fuqiang
 */
public class BizException extends RuntimeException {
    private final String errorCode;
    private final String errorMsg;

    public BizException(String errorCode, String errorMsg) {
        super(errorMsg);
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }


    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }
}
