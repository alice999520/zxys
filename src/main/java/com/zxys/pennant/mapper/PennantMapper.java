package com.zxys.pennant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zxys.pennant.entity.Pennant;
import com.zxys.pennant.joint.dto.AllocationAllDto;
import com.zxys.pennant.joint.dto.ExportExcelDto;
import com.zxys.pennant.joint.dto.FlowStatusAllDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * @author fuqiang
 * @date 2025/4/7
 */
@Mapper
public interface PennantMapper extends BaseMapper<Pennant> {

    /**
     * 根据时间段分配厂家
     * @param dto 参数
     */
    void allocationAll(@Param("dto") AllocationAllDto dto);

    /**
     * 根据字段查询
     * @param selectedFields 返回字段
     * @param pennant 查询字段
     * @return 锦旗
     */
    List<Map<String, Object>> getUsersByFields(@Param("selectedFields") String[] selectedFields, @Param("pennant") Pennant pennant);

    /**
     * 根据时间段修改状态
     * @param dto 参数
     */
    void flowStatusAll(@Param("dto") FlowStatusAllDto dto);
}
