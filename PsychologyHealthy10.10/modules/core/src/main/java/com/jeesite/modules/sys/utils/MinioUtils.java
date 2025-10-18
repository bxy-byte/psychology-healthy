package com.jeesite.modules.sys.utils;

import io.minio.*;
import io.minio.errors.*;
import io.minio.http.Method;
import io.minio.messages.Part;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.*;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * @program: PsychologyHealthy
 * @description: 工具类
 * @author: ztf
 * @create: 2024-04-22 16:15
 **/

@Slf4j
@Configuration
@Component
public class MinioUtils {

    private String endpoint = "http://8.134.177.59:9000";

    private String accessKey = "2lwPylTToy893i5RrugV";

    private String secretKey = "CU3ZksoayajoR5uToAUBf1sUuA3L7IL9pG3fWYOm";
    // 桶名
    private String bucketName = "java";

    private static MinioClient minioClient;

    @Bean
    public MinioClient getMinioClient() {
        MinioClient minioClient = null;
        try {
            minioClient = MinioClient.builder().endpoint(endpoint).credentials(accessKey, secretKey).build();
        } catch (Exception e) {
            log.error("连接MinIO服务器异常：{}", e);
        }
        return minioClient;
    }

    @PostConstruct
    public void setMinioClient() {
        try {
            minioClient = MinioClient.builder().endpoint(endpoint).credentials(accessKey, secretKey).build();
        } catch (Exception e) {
            log.error("连接MinIO服务器异常：{}", e);
        }
    }

    /**
     * 判断文件是否存在
     *
     * @param bucketName 存储桶
     * @param objectName 对象
     * @return true：存在
     */
    public static boolean doesObjectExist(String bucketName, String objectName) {
        boolean exist = true;
        try {
            minioClient.statObject(StatObjectArgs.builder().bucket(bucketName).object(objectName).build());
        } catch (Exception e) {
            exist = false;
        }
        return exist;
    }

    /**
     * 获取文件流
     *
     * @param bucketName bucket名称
     * @param objectName 文件名称
     * @return 二进制流
     */
    public static InputStream getObject(String bucketName, String objectName) throws Exception {
        return minioClient.getObject(GetObjectArgs.builder().bucket(bucketName).object(objectName).build());
    }


    /**
     * 流式上传文件
     */
    public Map<String,Object> uploadInputStream(MultipartFile multipartFile) throws Exception {
        Map<String,Object> map = new HashMap<String, Object>();
        InputStream inputStream = multipartFile.getInputStream();
        String newFileName = multipartFile.getOriginalFilename();
        try {
            minioClient.putObject(PutObjectArgs.builder().bucket(bucketName).object(newFileName).contentType("image/jpeg")
                    .stream(inputStream, inputStream.available(), -1).build());
            //文件名称
            map.put("objectName", newFileName);
            //桶名称
            map.put("bucket", bucketName);
        } catch (Exception e) {
            map = null;
        }
        return map;
    }

    public String getPreviewFileUrl(String fileName) {
        try {
            String url = minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(bucketName)
                            .object(fileName)
                            .extraQueryParams(new HashMap<String, String>() {{
                                put("Content-Type", "image/jpeg"); // 替换为你实际图片的Content-Type
                            }})
                            .build());
            return url;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }

    }


//    public void save(){
//        try {
//
//            String bucketName = "videos";
//            String objectName = "your-video.mp4";
//            String filePath = "/path/to/your/video.mp4";
//
//            // 初始化一个List来保存分片上传的Part信息
//            List<Part> parts = new LinkedList<>();
//
//            // 设置分片大小，这里设置为10MB
//            long partSize = 10 * 1024 * 1024;
//
//            // 打开文件
//            File file = new File(filePath);
//            long fileSize = file.length();
//
//            // 计算需要上传多少个分片
//            int partCount = (int) (fileSize / partSize);
//            if (fileSize % partSize != 0) {
//                partCount++;
//            }
//
//            // 开始上传分片
//            for (int i = 0; i < partCount; i++) {
//                long offset = i * partSize;
//                long size = Math.min(partSize, fileSize - offset);
//
//                // 读取分片数据
//                try (FileInputStream fis = new FileInputStream(file);
//                     BufferedInputStream bis = new BufferedInputStream(fis)) {
//                    bis.skip(offset);
//                    byte[] data = new byte[(int) size];
//                    bis.read(data);
//
//                    // 上传分片
//                    Part part = minioClient.uploadPart(bucketName, objectName, i + 1, new ByteArrayInputStream(data), size);
//                    parts.add(part);
//                }
//            }
//
//            // 完成分片上传，合并分片
//            CompleteMultipartUpload completeMultipartUpload = new CompleteMultipartUpload(parts);
//            minioClient.completeMultipartUpload(bucketName, objectName, completeMultipartUpload);
//
//            System.out.println("Video uploaded successfully!");
//        } catch (MinioException | IOException | NoSuchAlgorithmException | InvalidKeyException e) {
//            System.out.println("Error occurred: " + e.getMessage());
//        }
//    }



}

