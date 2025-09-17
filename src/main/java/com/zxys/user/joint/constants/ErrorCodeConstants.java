package com.zxys.user.joint.constants;

import com.zxys.common.exception.ErrorCode;

/**
 * 用户异常编码
 *
 * @author fuqiang
 * @date 2025/4/7
 */
public interface ErrorCodeConstants {
    String PENNANT_CODE = "USER";

    ErrorCode USER_0001 = new ErrorCode(PENNANT_CODE, "0001", "用户不存在!");
    ErrorCode USER_0002 = new ErrorCode(PENNANT_CODE, "0002", "用户已存在!");
    ErrorCode USER_0003 = new ErrorCode(PENNANT_CODE, "0003", "");
    ErrorCode USER_0004 = new ErrorCode(PENNANT_CODE, "0004", "");

}
