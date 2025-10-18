package com.jeesite.modules.sys.utils;

import io.minio.errors.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @program: PsychologyHealthy
 * @description: 文件处理工具类
 * @author: ztf
 * @create: 2024-04-22 15:51
 **/

public class FileUploadUtils {
    // 允许上传的格式 图片形式
    private static final String[] IMAGE_TYPE = new String[]{".bmp", ".jpg", ".jpeg", ".png"};
    /**
     * 静态内部类，延迟加载，懒汉式，线程安全的单例模式
     */
    private static final class Static {

    }
    /**
     * @Description: 将object对象转换为List<clazz>集合
     * @Param: [obj, clazz] 得到的object,要转换list集合的clazz类型
     * @return: java.util.List<T>
     * @Author: zhang
     * @Date: 2023/3/30
     */
    public static <T> List<T> castList(Object obj, Class<T> clazz)
    {
        List<T> result = new ArrayList<>();
        if(obj instanceof List<?>)
        {
            for (Object o : (List<?>) obj)
            {
                result.add(clazz.cast(o));
            }
            return result;
        }
        return null;
    }

    /**
     * @Description: 将multipartFile文件转换为file形式，用于提取表格中的图片信息
     * @param multipartFile org.springframework.web.multipart.MultipartFile:
     * @return: java.io.File
     * @Author: ztf
     * @Date: 2024/4/19 16:38
     */
    public static File toFile(MultipartFile multipartFile) throws IOException {
        // 如果multipartFile为空，则直接返回null
        if (multipartFile == null) {
            return null;
        }
        // 使用JDK的Files工具类创建临时文件
        Path path = Files.createTempFile("prefix", "suffix");
        File tempFile = path.toFile();
        // 将MultipartFile的内容复制到临时文件中
        // 临时文件使用后需要删除，临时文件如果不及时删除，可能会导致磁盘空间浪费或者造成文件泄漏的安全问题
        multipartFile.transferTo(tempFile);
        return tempFile;
    }
}
