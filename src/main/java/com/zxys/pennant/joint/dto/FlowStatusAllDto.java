package com.zxys.pennant.joint.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 全量流转订单状态DTO
 *
 * @author fu qiang
 * @date 2025/4/24 0024
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlowStatusAllDto {
    private Date startDate;
    private Date endDate;
    private Integer status;
}
