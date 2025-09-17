package com.zxys.pennant.joint.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 流转订单状态DTO
 *
 * @author fu qiang
 * @date 2025/4/24 0024
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FlowStatusDto {
    private List<String> ids;
    private Integer status;
}
