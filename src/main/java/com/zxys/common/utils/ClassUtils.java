package com.zxys.common.utils;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * 字节码对象工具类
 * @author fuqiang
 */
public class ClassUtils {
    /**
     * 获取一个包下面的所有类全限定名
     * @param packageNames 包
     * @return 字节码
     */
    public static List<String> getAllClassName(String packageNames){
        String[] split = packageNames.split(",");
        List<String> result = new ArrayList<>();
        for (String packageName : split) {
            // 包相对路径 把包路径中的点替换为目录
            String packagePath = packageName.replace(".","/");
            // 资源URL
            //获取classpath
            URL url = ClassLoader.getSystemResource("");
            if(url == null ){
                continue;
            }
            //获取classpath+packagePath,就是完整的路径
            File[] files = new File(url.getPath() + packagePath)
                    .listFiles(file -> file.getName().endsWith(".class"));
            if(files == null || files.length < 1){
                continue;
            }
            for(File file : files){
                // 输出类名称
                String fileName = file.getName();
                fileName = fileName.substring(0,fileName.lastIndexOf("."));
                //全限定类名
                String allName = packageName+"."+fileName;
                result.add(allName);
            }
        }
        return result;
    }
}
