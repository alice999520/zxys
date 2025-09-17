package com.zxys.pennant.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zxys.pennant.entity.Pennant;
import com.zxys.pennant.joint.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 锦旗
 *
 * @author fuqiang
 * @date 2025/4/7
 */
public interface PennantService {
    /**
     * 查询所有锦旗信息
     *
     * @return 列表
     */
    List<Pennant> selectList();

    /**
     * 分页查询所有
     *
     * @param page    分页参数
     * @param pennant 查询条件
     * @return 分页
     */
    IPage<Pennant> selectPage(Page<Pennant> page, Pennant pennant);

    /**
     * 根据条件查询
     *
     * @param pennant 查询条件
     * @return 锦旗信息
     */
    List<Pennant> getPennant(Pennant pennant);

    /**
     * 根据订单查询 一个订单号可能会存在多个锦旗
     *
     * @param orderId 订单号
     * @return 锦旗信息
     */
    List<Pennant> getByOrderId(String orderId);

    /**
     * 根据订单删除
     *
     * @param orderId 订单号
     * @return 成功?
     */
    String delByOrderId(String orderId);

    /**
     * 添加
     *
     * @param pennant 锦旗信息
     * @return 锦旗信息
     */
    List<Pennant> add(List<Pennant> pennant);

    /**
     * 修改
     *
     * @param pennant 锦旗信息
     * @return 锦旗信息
     */
    Pennant update(Pennant pennant);

    /**
     * 分配订单
     *
     * @param dto 参数
     * @return ID
     */
    Map<String, Object> allocation(AllocationDto dto);

    /**
     * 全量分配订单
     *
     * @param dto 参数
     * @return 结果
     */
    Map<String, Object> allocationAll(AllocationAllDto dto);

    /**
     * 下载订单数据
     *
     * @param dto 条件
     */
    void exportExcel(HttpServletRequest request, HttpServletResponse response, ExportExcelDto dto) throws IOException;


    /**
     * 流转订单状态
     *
     * @param dto 条件
     * @return 返回值
     */
    Map<String, Object> flowStatus(FlowStatusDto dto);

    /**
     * 根据时间全量流转订单状态
     *
     * @param dto 条件
     * @return 返回值
     */
    Map<String, Object> flowStatusAll(FlowStatusAllDto dto);
}
