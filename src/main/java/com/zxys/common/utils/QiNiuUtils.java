package com.zxys.common.utils;


import com.qiniu.common.QiniuException;
import com.qiniu.common.Zone;
import com.qiniu.http.Response;
import com.qiniu.storage.BucketManager;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.BatchStatus;
import com.qiniu.util.Auth;

import java.io.IOException;

/**
 * 七牛云工具类
 *
 * @author fuqiang
 */
public class QiNiuUtils {
    private static final String ACCESS_KEY = "VMdTE0KK4I4t9ULm4X_8AR_f9Im_4Rbgg2-gsnLg";
    private static final String SECRET_KEY = "uJUaLqhgH4Caa6171jzPGYMdSO5yiJ3puJcKxaJU";
    private static final String BUCKET = "zxysfile";

    /**
     * 上传文件
     *
     * @param bytes    文件
     * @param fileName 文件名
     */
    public static void uploadQiNiu(byte[] bytes, String fileName) {
        //构造一个带指定Zone对象的配置类（具体是指对应的哪一个区，就是指新建存储空间的时候用的是哪一个区）
        Configuration cfg = new Configuration(Zone.zone2());
        UploadManager uploadManager = new UploadManager(cfg);
        //默认不指定key的情况下，以文件内容的hash值作为文件名
        String key = fileName;
        //鉴权
        Auth auth = Auth.create(ACCESS_KEY, SECRET_KEY);
        //用于文件上传的token
        String upToken = auth.uploadToken(BUCKET);
        try {
            Response response = uploadManager.put(bytes, key, upToken);
            //解析上传成功的结果
            System.out.println(response);
        } catch (QiniuException ex) {
            Response r = ex.response;
            System.err.println(r.toString());
            try {
                System.err.println(r.bodyString());
            } catch (QiniuException ex2) {
            }
        }
    }

    /**
     * 获取Token
     *
     * @return Token
     */
    public static String getToken() {
        //构造一个带指定Zone对象的配置类（具体是指对应的哪一个区，就是指新建存储空间的时候用的是哪一个区）
        Configuration cfg = new Configuration(Zone.zone2());
        UploadManager uploadManager = new UploadManager(cfg);
        //默认不指定key的情况下，以文件内容的hash值作为文件名
        //鉴权
        Auth auth = Auth.create(ACCESS_KEY, SECRET_KEY);
        //用于文件上传的token
        return auth.uploadToken(BUCKET);
    }

    /**
     * 删除文件
     *
     * @param fileName 文件名
     */
    public static void deleteFileFromQiNiu(String fileName) {
        //构造一个带指定Zone对象的配置类
        Configuration cfg = new Configuration(Zone.zone0());
        //指定文件名
        String key = fileName;
        //鉴权
        Auth auth = Auth.create(ACCESS_KEY, SECRET_KEY);
        //获取存储空间
        BucketManager bucketManager = new BucketManager(auth, cfg);
        try {
            //删除指定图片
            bucketManager.delete(BUCKET, key);
        } catch (QiniuException ex) {
            //如果遇到异常，说明删除失败
            System.err.println(ex.code());
            System.err.println(ex.response.toString());
        }
    }

    /**
     * 批量删除文件
     * 单次批量请求的文件数量不得超过1000
     *
     * @param keyList 文件名列表
     */
    public static void batchDeleteFileFromQiNiu(String[] keyList) {
        //构造一个带指定Zone对象的配置类
        Configuration cfg = new Configuration(Zone.zone0());
        //鉴权
        Auth auth = Auth.create(ACCESS_KEY, SECRET_KEY);
        //获取存储空间
        BucketManager bucketManager = new BucketManager(auth, cfg);
        try {
            BucketManager.BatchOperations batchOperations = new BucketManager.BatchOperations();
            batchOperations.addDeleteOp(BUCKET, keyList);
            Response response = bucketManager.batch(batchOperations);
            BatchStatus[] batchStatusList = response.jsonToObject(BatchStatus[].class);
            for (int i = 0; i < keyList.length; i++) {
                BatchStatus status = batchStatusList[i];
                String key = keyList[i];
                System.out.print(key + "\t");
                if (status.code == 200) {
                    System.out.println("delete success");
                } else {
                    System.out.println(status.data.error);
                }
            }
        } catch (QiniuException ex) {
            System.err.println(ex.response.toString());
        }
    }

    public static void main(String[] args) throws IOException {
//        String imagePath = "C:/Users/Administrator/Desktop/111.jpg";
//        byte[] imageBytes = Files.readAllBytes(Paths.get(imagePath));
//        System.out.println("图片读取成功，大小：" + imageBytes.length + " 字节");
//        uploadQiNiu(imageBytes,"222");
        deleteFileFromQiNiu("111");
    }
}
