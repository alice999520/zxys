package com.zxys.pennant.joint.dto;

import com.zxys.pennant.entity.Pennant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 导出Excel查询参数
 *
 * @author fu qiang
 * @date 2025/4/24 0024
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExportExcelDto {
    private String[] selectedFields;
    private Pennant query;
}
