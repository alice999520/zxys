package com.zxys.common.listener;

import com.zxys.common.permission.service.PermissionScanService;
import jakarta.annotation.Resource;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;


/**
 * 初始化权限表监听
 *
 * @author fuqiang
 */
@Component
public class InitDataListener {
    @Resource
    private PermissionScanService permissionScanService;

    @EventListener
    public void onApplicationEvent(ContextRefreshedEvent event) {
        // Spring 容器初始化完成后执行
        System.out.println("初始化开始===============================================");
        permissionScanService.delAll();
        permissionScanService.scan();
        System.out.println("初始化完成===============================================");
    }
}
