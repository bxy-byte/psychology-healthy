package com.jeesite.modules.test.service;

import com.jeesite.common.service.CrudService;
import com.jeesite.modules.sys.entity.EncryptionConfig;
import com.jeesite.modules.sys.entity.FileEncryptionUtil;
import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import com.jeesite.modules.test.dao.TestNumberDao;
import com.jeesite.modules.test.dao.TestNumberExportDao;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.test.entity.TestNumberExport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 * @program: PsychologyHealthy
 * @description:
 * @author: ztf
 * @create: 2024-05-11 20:45
 **/
@Service
public class TestNumberExportService extends CrudService<TestNumberExportDao,TestNumberExport> {
    @Autowired
    private TestNumberDao testNumberDao;
    @Autowired
    private EncryptionConfig encryptionConfig;
    /**
     * @Description: MySQL导出，导出任务批次数据
     * @param path java.lang.String:
     * @return: void
     * @Author: ztf
     * @Update:
     * @Date: 2024/5/10 10:23
     */
    public void export(String path){
        // 获取要导出的数据
        List<TestNumberExport> testNumbers = testNumberDao.findResult();
        // 定义文件存储路径以及文件名
        path = path + "/" + "任务列表_test_number.csv";
        path = path.replace("\\\\","/");
        File file = new File(path);
        CsvOperationUtils.export(testNumbers,file,",",TestNumberExport.class);
    }

    /**
     * @Description: MySQL导入：导入任务批次数据
     * @param multipartFile org.springframework.web.multipart.MultipartFile:
     * @return: void
     * @Author: ztf
     * @Update:
     * @Date: 2024/5/10 10:22
     */
    public void importCSVFile(MultipartFile multipartFile) throws IOException {
        // multipartFile 转 file 文件，生成临时文件
        File file = FileUploadUtils.toFile(multipartFile);

        // 读取文件的字节数组
        byte[] fileBytes = Files.readAllBytes(file.toPath());

        // 解密文件字节数组
        byte[] decryptedBytes = FileEncryptionUtil.decryptFile(fileBytes,"4E@c5!zqF8X&2DkT");

        // 创建一个新的临时文件用于保存解密后的内容
        File decryptedFile = File.createTempFile("decrypted_", ".csv"); // 根据需要指定后缀名
        try (FileOutputStream fos = new FileOutputStream(decryptedFile)) {
            fos.write(decryptedBytes);
        }

        // 将解密后的文件转换为 List<TestNumberExport>
        List<TestNumberExport> testNumbers = CsvOperationUtils.read(",", decryptedFile, TestNumberExport.class);

        // 删除临时文件
        decryptedFile.delete();
        file.delete(); // 也可以选择删除原始文件

        for (TestNumberExport testNumber : testNumbers) {
            boolean flag = testNumberDao.findList(new TestNumber(testNumber.getTestNumber())).size() == 0;
            if (flag) {
                insert(testNumber);
            } else {
                update(testNumber);
            }
        }
}}
