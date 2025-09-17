package com.zxys.pennant.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.entity.AjaxResult;
import com.zxys.pennant.entity.Pennant;
import com.zxys.pennant.joint.dto.*;
import com.zxys.pennant.service.PennantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

/**
 * 锦旗
 *
 * @author fuqiang
 * @date 2025/4/7
 */
@Tag(name = "锦旗管理", description = "锦旗相关接口")
@RestController("锦旗")
@RequestMapping("/pennant")
public class PennantController {
    @Resource
    private PennantService pennantService;


    @ScanPermission(name = "查询所有锦旗信息", desc = "查询所有锦旗信息")
    @Operation(summary = "查询所有", description = "查询所有锦旗信息")
    @PostMapping("/list")
    public AjaxResult list() {
        return AjaxResult.me().setData(pennantService.selectList());
    }

    @ScanPermission(name = "分页查询所有", desc = "分页查询所有锦旗信息")
    @Operation(summary = "分页查询所有", description = "分页查询所有锦旗信息")
    @PostMapping("/page")
    public AjaxResult getUsersByPage(int pageNum, int pageSize, @RequestBody Pennant pennant) {
        Page<Pennant> page = new Page<>(pageNum, pageSize);
        return AjaxResult.me().setData(pennantService.selectPage(page, pennant));
    }

    @ScanPermission(name = "根据条件查询", desc = "根据条件查询锦旗信息")
    @Operation(summary = "根据条件查询", description = "根据条件查询锦旗信息")
    @PostMapping("/getPennant")
    public AjaxResult getPennant(@RequestBody Pennant pennant) {
        return AjaxResult.me().setData(pennantService.getPennant(pennant));
    }

    @ScanPermission(name = "根据订单ID查询", desc = "根据订单ID查询")
    @Operation(summary = "根据订单ID查询", description = "根据订单ID查询锦旗信息")
    @PostMapping("/getByOrderId/{orderId}")
    public AjaxResult getByOrderId(@PathVariable String orderId) {
        return AjaxResult.me().setData(pennantService.getByOrderId(orderId));
    }

    @ScanPermission(name = "根据订单ID删除", desc = "根据订单ID删除")
    @Operation(summary = "根据订单ID删除", description = "根据订单ID删除锦旗信息")
    @PostMapping("/delByOrderId/{orderId}")
    public AjaxResult delByOrderId(@PathVariable String orderId) {
        return AjaxResult.me().setData(pennantService.delByOrderId(orderId));
    }

    @ScanPermission(name = "新增锦旗信息", desc = "新增锦旗信息")
    @Operation(summary = "新增锦旗", description = "新增锦旗信息")
    @PostMapping("/add")
    public AjaxResult add(@RequestBody List<Pennant> pennant) {
        return AjaxResult.me().setData(pennantService.add(pennant));
    }

    @ScanPermission(name = "修改锦旗信息", desc = "修改锦旗信息")
    @Operation(summary = "修改锦旗信息", description = "修改锦旗信息")
    @PostMapping("/update")
    public AjaxResult update(@RequestBody Pennant pennant) {
        return AjaxResult.me().setData(pennantService.update(pennant));
    }

    @ScanPermission(name = "分配订单", desc = "分配订单,不允许二次修改")
    @Operation(summary = "分配订单", description = "分配订单,不允许二次修改")
    @PostMapping("/allocation")
    public AjaxResult allocation(@RequestBody AllocationDto dto) {
        return AjaxResult.me().setData(pennantService.allocation(dto));
    }

    @ScanPermission(name = "根据时间全量全量分配订单", desc = "批量修改时间段中的订单的数据")
    @Operation(summary = "根据时间全量全量分配订单", description = "批量修改时间段中的订单的数据")
    @PostMapping("/allocationAll")
    public AjaxResult allocationAll(@RequestBody AllocationAllDto dto) {
        return AjaxResult.me().setData(pennantService.allocationAll(dto));
    }

    @ScanPermission(name = "流转订单状态", desc = "流转订单状态,不允许二次修改")
    @Operation(summary = "流转订单状态", description = "流转订单状态,不允许二次修改")
    @PostMapping("/flowStatus")
    public AjaxResult flowStatus(@RequestBody FlowStatusDto dto) {
        return AjaxResult.me().setData(pennantService.flowStatus(dto));
    }

    @ScanPermission(name = "根据时间全量全量流转订单状态", desc = "批量修改时间段中的订单的状态")
    @Operation(summary = "根据时间全量全量流转订单状态", description = "批量修改时间段中的订单的状态")
    @PostMapping("/flowStatusAll")
    public AjaxResult flowStatusAll(@RequestBody FlowStatusAllDto dto) {
        return AjaxResult.me().setData(pennantService.flowStatusAll(dto));
    }

    @ScanPermission(name = "下载订单数据", desc = "传对应的标头,和查询条件下载订单数据excel表")
    @Operation(summary = "下载订单数据", description = "传对应的标头,和查询条件下载订单数据excel表")
    @PostMapping("/exportExcel")
    public void exportExcel(HttpServletRequest request, HttpServletResponse response, @RequestBody ExportExcelDto dto) throws IOException {
        pennantService.exportExcel(request, response, dto);
    }
}
