package com.zxys.common.annotation;

import java.lang.annotation.*;

/**
 * 权限扫描注解
 *
 * @author fuqiang
 */
@Target(ElementType.METHOD) //这个注解加到方法上面
@Retention(RetentionPolicy.RUNTIME) //运行时
@Documented
public @interface ScanPermission {
    String name();//不能为null

    String desc() default ""; //默认值
}
