package com.zxys.common.utils;


import com.zxys.common.exception.BizException;
import com.zxys.common.exception.ErrorCode;

/**
 * 异常工具类
 *
 * @author fuqiang
 */
public class ErrorUtils {


    /**
     * 抛出系统异常
     *
     * @param errorCode 异常信息
     */
    public static void throwError(ErrorCode errorCode) {
        throwError(errorCode.getCode(), errorCode.getMessage());
    }

    /**
     * 抛出异常
     *
     * @param code 异常编码
     * @param msg  异常消息
     */
    public static void throwError(String code, String msg) {
        throw new BizException(code, msg);
    }

}
