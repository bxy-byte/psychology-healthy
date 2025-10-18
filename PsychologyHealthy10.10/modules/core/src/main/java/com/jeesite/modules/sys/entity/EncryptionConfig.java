package com.jeesite.modules.sys.entity;

/**
 * @program: PsychologyHealthy10.10
 * @description: 加密密钥配置
 * @author: 鄢文杰
 * @create: 2024-10-21 16:23
 **/
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EncryptionConfig {

    @Value("${encryption.key}")
    private String encryptionKey;

    public String getEncryptionKey() {
        return encryptionKey;
    }
}
