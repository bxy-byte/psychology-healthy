//package com.jeesite.modules.sys.utils;
//
//
//import io.minio.MinioClient;
//
//import io.minio.errors.*;
//import io.minio.http.Method;
//import org.springframework.stereotype.Component;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.util.UriUtils;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.nio.charset.StandardCharsets;
//import java.security.InvalidKeyException;
//import java.security.NoSuchAlgorithmException;
//import java.util.HashMap;
//import java.util.Map;
//
///**
// * @program: PsychologyHealthy
// * @description: 视频存储工具类
// * @author: ztf
// * @create: 2024-04-22 15:49
// **/
//@Component
//public class MinioHelper {
//    private static String bucket="java";
//
//    private static final String host="http://8.134.177.59:9000";
//
//    private static final String url=host+"/";
//
//    private static final String accessKey="2lwPylTToy893i5RrugV";
//
//    private static final String secretKey="CU3ZksoayajoR5uToAUBf1sUuA3L7IL9pG3fWYOm";
//
//    public Map<String,String> putObject(MultipartFile multipartFile) throws
//            IOException, InvalidKeyException, ErrorResponseException, IllegalArgumentException,
//            InsufficientDataException, InternalException, InvalidResponseException,
//            NoSuchAlgorithmException, XmlParserException, InvalidPortException, InvalidEndpointException, InvalidBucketNameException, RegionConflictException {
//        MinioClient minioClient = new MinioClient(this.host, this.accessKey, this.secretKey);
//
//        Map<String,String> map=new HashMap<>();
////    bucket = bucket+"dailyselect";
//        // bucket 不存在，创建
//        if (!minioClient.bucketExists(bucket)) {
//            minioClient.makeBucket(bucket);
//        }
//        try (InputStream inputStream = multipartFile.getInputStream()) {
//
//            // 上传文件的名称由上述给定
//            String fileName=generateFileName(multipartFile.getOriginalFilename());
//            // PutObjectOptions，上传配置(文件大小，内存中文件分片大小)
//            PutObjectOptions putObjectOptions = new PutObjectOptions(multipartFile.getSize(), PutObjectOptions.MIN_MULTIPART_SIZE);
//            // 文件的ContentType
//            putObjectOptions.setContentType(multipartFile.getContentType());
//            minioClient.putObject(bucket , fileName, inputStream, putObjectOptions);
//            map.put("fileName",fileName);
//            String path=this.url + bucket + UriUtils.encode(fileName, StandardCharsets.UTF_8);
//            map.put("path",path);
//
//            // 返回访问路径
////      return this.url + UriUtils.encode(fileName, StandardCharsets.UTF_8);
//            return map;
//        }
//    }
//    private String generateFileName(String originalFileName) {
//        // Generate a unique file name based on the original file name
//        return "file_" + System.currentTimeMillis() + "_" + originalFileName;
//    }
//
//    public String getPreviewFileUrl(MinioClient minioClient, String fileName) {
//        try {
////      bucket = bucket+"dailyselect";
//            return minioClient.presignedGetObject(bucket ,fileName);
//        }catch (Exception e){
//            e.printStackTrace();
//            return "";
//        }
//    }
//    public MinioClient getMinioClient() {
//        try {
//            return new MinioClient(host, accessKey, secretKey);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//    public String getFilePath(String fileName) throws InvalidBucketNameException, InsufficientDataException, ErrorResponseException, InvalidExpiresRangeException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
//        MinioClient minioClient = getMinioClient();
//        String url =
//                minioClient.getPresignedObjectUrl(Method.GET,this.bucket,fileName,2,(Map)null);
//        return url;
//    }
//}
