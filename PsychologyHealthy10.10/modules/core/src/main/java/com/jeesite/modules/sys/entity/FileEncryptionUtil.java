package com.jeesite.modules.sys.entity;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.nio.file.Files;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;

public class FileEncryptionUtil {

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding"; // 使用 AES 加密
    private static final String ENCRYPTION_ALGORITHM = "AES";

    // 解密文件
    public static byte[] decryptFile(byte[] fileBytes, String encryptionKey) throws IOException {
        try {
            // 生成密钥
            SecretKeySpec secretKey = new SecretKeySpec(encryptionKey.getBytes("UTF-8"), ENCRYPTION_ALGORITHM);

            // 提取 IV
            byte[] iv = new byte[16];
            System.arraycopy(fileBytes, 0, iv, 0, iv.length); // 从字节数组中提取 IV

            // 提取加密数据
            byte[] encryptedData = new byte[fileBytes.length - iv.length];
            System.arraycopy(fileBytes, iv.length, encryptedData, 0, encryptedData.length);

            // 创建 Cipher 实例，使用提取的 IV
            IvParameterSpec ivParams = new IvParameterSpec(iv);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, ivParams);

            // 解密文件字节数组
            return cipher.doFinal(encryptedData);
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException("解密失败", e);
        }
    }


    // 加密文件夹中的所有文件
    public static void encryptFolder(File folder, String encryptionKey) throws Exception {
        if (!folder.isDirectory()) {
            throw new IllegalArgumentException("Provided path is not a directory: " + folder.getAbsolutePath());
        }

        // 获取文件夹中的所有文件
        File[] files = folder.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    encryptIndividualFile(file, encryptionKey); // 加密文件
                } else if (file.isDirectory()) {
                    encryptFolder(file, encryptionKey); // 递归加密子文件夹
                }
            }
        }
    }

    // 加密单个文件
    private static void encryptIndividualFile(File file, String encryptionKey) throws Exception {
        if (!file.canRead()) {
            throw new IOException("Cannot read file: " + file.getAbsolutePath());
        }

        byte[] fileBytes = Files.readAllBytes(file.toPath());
        byte[] encryptedBytes = performEncryption(fileBytes, encryptionKey);

        // 将加密后的内容写回到文件
        Files.write(file.toPath(), encryptedBytes);
        System.out.println("加密成功: " + file.getAbsolutePath());
    }

    // 执行加密
    private static byte[] performEncryption(byte[] data, String encryptionKey) throws Exception {
        // 生成密钥
        SecretKeySpec keySpec = new SecretKeySpec(encryptionKey.getBytes("UTF-8"), ENCRYPTION_ALGORITHM);

        // 初始化向量 (IV)，需要长度为 16 字节
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv); // 使用随机 IV
        IvParameterSpec ivParams = new IvParameterSpec(iv);

        // 创建 Cipher 实例
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivParams);

        // 执行加密
        byte[] encryptedData = cipher.doFinal(data);

        // 组合 IV 和加密数据
        byte[] combined = new byte[iv.length + encryptedData.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encryptedData, 0, combined, iv.length, encryptedData.length);

        return combined; // 返回包含 IV 和加密数据的字节数组
    }

}
