package com.zxys.common.controller;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.entity.AjaxResult;
import com.zxys.common.utils.QiNiuUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 七牛云
 *
 * @author fu qiang
 * @date 2025/4/18
 */
@Tag(name = "七牛云", description = "七牛云相关接口")
@RestController("七牛云")
@RequestMapping("/qiniu")
public class QiNiuController {
    @ScanPermission(name = "上传文件", desc = "上传文件成功会返回一个文件的ID")
    @Operation(summary = "上传文件", description = "上传文件成功会返回一个文件的ID")
    @PostMapping(consumes = "multipart/form-data", path = "/upload/{orderId}")
    public AjaxResult upload(@RequestParam("file") MultipartFile file, @PathVariable String orderId) throws IOException {
        QiNiuUtils.uploadQiNiu(file.getBytes(), orderId);
        long id = IdWorker.getId();
        return AjaxResult.me().setMessage("上传成功").setData(orderId + "-" + id);
    }

    @ScanPermission(name = "获取Token", desc = "获取Token")
    @Operation(summary = "获取Token", description = "获取Token")
    @PostMapping("/getToken")
    public AjaxResult getToken() {
        return AjaxResult.me().setData(QiNiuUtils.getToken());
    }
}
