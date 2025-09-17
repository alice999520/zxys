package com.zxys.sys.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.entity.AjaxResult;
import com.zxys.sys.entity.DictItem;
import com.zxys.sys.entity.DictType;
import com.zxys.sys.service.DictItemService;
import com.zxys.sys.service.DictTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

/**
 * 系统管理
 *
 * @author fu qiang
 * @date 2025/4/24 0024
 */
@Tag(name = "系统管理", description = "系统相关接口")
@RestController("系统管理")
@RequestMapping("/sys")
public class DictController {

    @Resource
    private DictTypeService dictTypeService;
    @Resource
    private DictItemService dictItemService;

    @ScanPermission(name = "查询所有类型", desc = "查询所有类型")
    @Operation(summary = "查询所有类型", description = "查询所有类型")
    @PostMapping("/getList")
    public AjaxResult getList() {
        return AjaxResult.me().setData(dictTypeService.list());
    }

    @ScanPermission(name = "条件查询类型", desc = "条件查询类型")
    @Operation(summary = "条件查询类型", description = "条件查询类型")
    @PostMapping("/getType")
    public AjaxResult getType(@RequestBody DictType dictType) {
        QueryWrapper<DictType> queryWrapper = new QueryWrapper<>();
        if (ObjectUtils.isNotEmpty(dictType.getId())) {
            queryWrapper.eq("ID", dictType.getId());
        }
        if (ObjectUtils.isNotEmpty(dictType.getTypeCode())) {
            queryWrapper.like("TYPE_CODE", dictType.getTypeCode());
        }
        if (ObjectUtils.isNotEmpty(dictType.getTypeName())) {
            queryWrapper.like("TYPE_NAME", dictType.getTypeName());
        }
        if (ObjectUtils.isNotEmpty(dictType.getStatus())) {
            queryWrapper.eq("STATUS", dictType.getStatus());
        }
        return AjaxResult.me().setData(dictTypeService.list(queryWrapper));
    }

    @ScanPermission(name = "新增字典类型", desc = "新增字典类型")
    @Operation(summary = "新增字典类型", description = "新增字典类型")
    @PostMapping("/addType")
    public AjaxResult addType(@RequestBody DictType dictType) {
        return AjaxResult.me().setData(dictTypeService.save(dictType));
    }

    @ScanPermission(name = "删除字典类型", desc = "删除字典类型")
    @Operation(summary = "删除字典类型", description = "删除字典类型")
    @PostMapping("/delType/{id}")
    public AjaxResult delType(@PathVariable String id) {
        return AjaxResult.me().setData(dictTypeService.removeById(id));
    }

    @ScanPermission(name = "修改字典类型", desc = "修改字典类型")
    @Operation(summary = "修改字典类型", description = "修改字典类型")
    @PostMapping("/updateType")
    public AjaxResult updateType(@RequestBody DictType dictType) {
        return AjaxResult.me().setData(dictTypeService.updateById(dictType));
    }

    @ScanPermission(name = "根据字典类型查询字典详情", desc = "根据字典类型查询字典详情")
    @Operation(summary = "根据字典类型查询字典详情", description = "根据字典类型查询字典详情")
    @PostMapping("/getItem/{typeCode}")
    public AjaxResult getItem(@PathVariable String typeCode) {
        QueryWrapper<DictItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("TYPE_CODE", typeCode);
        return AjaxResult.me().setData(dictItemService.list(queryWrapper));
    }

    @ScanPermission(name = "新增字典类型", desc = "新增字典类型")
    @Operation(summary = "新增字典类型", description = "新增字典类型")
    @PostMapping("/addItem")
    public AjaxResult addItem(@RequestBody DictItem dictItem) {
        return AjaxResult.me().setData(dictItemService.save(dictItem));
    }

    @ScanPermission(name = "删除字典类型", desc = "删除字典类型")
    @Operation(summary = "删除字典类型", description = "删除字典类型")
    @PostMapping("/delItem/{id}")
    public AjaxResult delItem(@PathVariable String id) {
        return AjaxResult.me().setData(dictItemService.removeById(id));
    }

    @ScanPermission(name = "修改字典类型", desc = "修改字典类型")
    @Operation(summary = "修改字典类型", description = "修改字典类型")
    @PostMapping("/updateItem")
    public AjaxResult updateItem(@RequestBody DictItem dictItem) {
        return AjaxResult.me().setData(dictItemService.updateById(dictItem));
    }
}
