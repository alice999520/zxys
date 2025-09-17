package com.zxys.common.permission.service.impl;

import com.zxys.common.annotation.ScanPermission;
import com.zxys.common.permission.entity.Permission;
import com.zxys.common.permission.mapper.PermissionMapper;
import com.zxys.common.permission.service.PermissionScanService;
import com.zxys.common.utils.ClassUtils;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * 权限扫描
 *
 * @author fuqiang
 */
@Service
public class PermissionScanServiceImpl implements PermissionScanService {

    @Value("${permission.scan-package}")
    private String permissionScanPackage;

    @Resource
    private PermissionMapper permissionMapper;

    @Override
    public void delAll() {
        permissionMapper.delete(null);
    }

    @Override
    public void scan() {
        //1 找到特定包下面的所有的类
        List<String> allClassName = ClassUtils.getAllClassName(permissionScanPackage);
        List<Permission> permissions = new ArrayList<>();
        //2 遍历这些类，找到它的所有的方法
        allClassName.forEach(className -> {
            try {
                //获取字节码对象
                Class<?> clazz = Class.forName(className);
                //获取所有的方法
                Method[] methods = clazz.getMethods();
                //3 判断这个方法是否加了权限注解
                for (Method method : methods) {
                    ScanPermission annotation = method
                            .getAnnotation(ScanPermission.class);
                    if (annotation == null) {

                        continue; //跳出把本次循环
                    }

                    //4 把它解析为一个Permission对象
                    String name = annotation.name();
                    String desc = annotation.desc();
                    String sn = clazz.getSimpleName() + ":" + method.getName(); //MainController:index
                    String url = getUrl(clazz, method);
                    permissions.add(new Permission(null, name, url, desc, sn));
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        });
        permissionMapper.insert(permissions);
    }

    private String getUrl(Class<?> clazz, Method method) {
        RequestMapping classMapping = clazz.getAnnotation(RequestMapping.class);
        StringBuilder sb = new StringBuilder();
        //类地址
        if (classMapping != null) {
            String path = classMapping.value().length > 0 ? classMapping.value()[0] : "";
            sb.append(path);
        }

        //方法地址
        GetMapping methodGetMapping = method.getAnnotation(GetMapping.class);
        if (methodGetMapping != null) {

            String path = methodGetMapping.value().length > 0 ? methodGetMapping.value()[0] : "";
            sb.append(path);
        }
        PostMapping methodPostMapping = method.getAnnotation(PostMapping.class);
        if (methodPostMapping != null) {

            String path = methodPostMapping.value().length > 0 ? methodPostMapping.value()[0] : "";
            sb.append(path);
        }
        PutMapping methodPutMapping = method.getAnnotation(PutMapping.class);
        if (methodPutMapping != null) {

            String path = methodPutMapping.value().length > 0 ? methodPutMapping.value()[0] : "";
            sb.append(path);
        }
        DeleteMapping methodDeleteMapping = method.getAnnotation(DeleteMapping.class);
        if (methodDeleteMapping != null) {

            String path = methodDeleteMapping.value().length > 0 ? methodDeleteMapping.value()[0] : "";
            sb.append(path);
        }
        return sb.toString();
    }
}
