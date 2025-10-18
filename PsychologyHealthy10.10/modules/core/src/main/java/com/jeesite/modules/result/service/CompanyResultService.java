package com.jeesite.modules.result.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.jeesite.modules.sys.entity.EncryptionConfig;
import com.jeesite.modules.sys.entity.FileEncryptionUtil;
import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.result.entity.CompanyResult;
import com.jeesite.modules.result.dao.CompanyResultDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * 公司表Service
 * @author dhx
 * @version 2024-05-11
 */
@Service
public class CompanyResultService {
	@Autowired
	private CompanyResultDao companyResultDao;
	@Autowired
	private EncryptionConfig encryptionConfig;
	public long insertBatch(List<CompanyResult> CompanyResult, Integer batchSize){
		return companyResultDao.insertBatch(CompanyResult, batchSize);
	}

	/**
	 * @Description: MySQL导出，导出任务批次数据
	 * @param path java.lang.String:
	 * @return: void
	 * @Author: dhx
	 * @Update:
	 * @Date: 2024/5/10 16.30
	 */
	public void exportCompany(String path){
		// 获取要导出的数据
		List<CompanyResult> CompanyNumbers = companyResultDao.findCompanyForm();
		// 定义文件存储路径以及文件名
		path = path + "/" + "公司信息_js_sys_company.csv";
		path = path.replace("\\\\","/");
		File file = new File(path);
		if (!file.getParentFile().exists()) {
			file.getParentFile().mkdirs();
		}
		CsvOperationUtils.export(CompanyNumbers,file,",", CompanyResult.class);
		System.out.println("success");

	}
	/**
	 * @Description: MySQL导入：导入任务批次数据
	 * @param multipartFile org.springframework.web.multipart.MultipartFile:
	 * @return: void
	 * @Author: dhx
	 * @Update:
	 * @Date: 2024/5/11 10.30
	 */
	public void importCompany(MultipartFile multipartFile) throws IOException {
		// multipartFile转file文件，生成临时文件
		File file = FileUploadUtils.toFile(multipartFile);

		// 读取文件的字节数组
		byte[] fileBytes = Files.readAllBytes(file.toPath());

		// 解密文件字节数组
		byte[] decryptedBytes = FileEncryptionUtil.decryptFile(fileBytes, "4E@c5!zqF8X&2DkT"); // 请使用实际的加密密钥

		// 创建一个新的临时文件用于保存解密后的内容
		File decryptedFile = File.createTempFile("decrypted_", ".csv"); // 根据需要指定后缀名
		try (FileOutputStream fos = new FileOutputStream(decryptedFile)) {
			fos.write(decryptedBytes);
		}

		// 将解密后的文件转换为 List<CompanyResult>
		List<CompanyResult> companyNumbers = CsvOperationUtils.read(",", decryptedFile, CompanyResult.class);

		// 删除临时文件
		decryptedFile.delete();
		file.delete(); // 也可以选择删除原始文件

		for (CompanyResult companyResult : companyNumbers) {
			boolean flag = companyResultDao.findResultByCompanyCode(companyResult.getCompanyCode()).size() == 0;
			if (flag) {
				companyResultDao.batchSave(companyResult);
			} else {
				companyResultDao.batchUpdate(companyResult);
			}
		}
	}

}