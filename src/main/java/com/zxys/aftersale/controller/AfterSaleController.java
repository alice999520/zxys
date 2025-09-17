package com.zxys.aftersale.controller;

import com.zxys.aftersale.service.AfterSaleService;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.entity.AjaxResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 售后管理
 *
 * @author fu qiang
 * @date 2025/4/24 0024
 */
@Tag(name = "售后管理", description = "售后相关接口")
@RestController("售后管理")
@RequestMapping("/afterSale")
public class AfterSaleController {

    @Resource
    private AfterSaleService afterSaleService;

    @ScanPermission(name = "查询所有", desc = "查询所有")
    @Operation(summary = "查询所有", description = "查询所有")
    @PostMapping("/list")
    public AjaxResult list() {
        return AjaxResult.me().setData(afterSaleService.list());
    }
}
