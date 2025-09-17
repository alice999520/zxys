package com.zxys.pennant.joint.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * 分配订单DTO
 *
 * @author fu qiang
 * @date 2025/4/24 0024
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllocationDto {
    private List<String> ids;
    private Integer factory;
}
