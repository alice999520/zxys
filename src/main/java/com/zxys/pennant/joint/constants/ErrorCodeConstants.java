package com.zxys.pennant.joint.constants;

import com.zxys.common.exception.ErrorCode;

/**
 * 锦旗异常编码
 *
 * @author fuqiang
 * @date 2025/4/7
 */
public interface ErrorCodeConstants {
    String PENNANT_CODE = "PENNANT";

    ErrorCode PENNANT_0001 = new ErrorCode(PENNANT_CODE, "0001", "订单号不存在!");
    ErrorCode PENNANT_0002 = new ErrorCode(PENNANT_CODE, "0002", "订单号已存在,请不要重复添加!");
    ErrorCode PENNANT_0003 = new ErrorCode(PENNANT_CODE, "0003", "日期不是标准格式!");
    ErrorCode PENNANT_0004 = new ErrorCode(PENNANT_CODE, "0004", "新增锦旗信息不能为空!");
    ErrorCode PENNANT_0005 = new ErrorCode(PENNANT_CODE, "0005", "订单号不能为空!");
    ErrorCode PENNANT_0006 = new ErrorCode(PENNANT_CODE, "0006", "锦旗信息不存在!");
    ErrorCode PENNANT_0007 = new ErrorCode(PENNANT_CODE, "0007", "请选择至少一个字段!");
    ErrorCode PENNANT_0008 = new ErrorCode(PENNANT_CODE, "0008", "是否重复参数错误!");
    ErrorCode PENNANT_0009 = new ErrorCode(PENNANT_CODE, "0009", "结束时间不能晚于开始时间!");
    ErrorCode PENNANT_0010 = new ErrorCode(PENNANT_CODE, "0010", "订单状态不合法!");

}
