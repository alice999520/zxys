package com.zxys.common.permission.service;

/**
 * 权限扫描的业务类
 *
 * @author fuqiang
 */
public interface PermissionScanService {
    /**
     * 扫描
     */
    void scan();

    /**
     * 删除权限
     */
    void delAll();
}
