package com.jeesite.modules.result.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.jeesite.modules.result.dao.UsersResultDao;
import com.jeesite.modules.result.entity.CompanyResult;
import com.jeesite.modules.sys.entity.FileEncryptionUtil;
import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.result.entity.EmployeeResult;
import com.jeesite.modules.result.dao.EmployeeResultDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * employ表Service
 * @author dhx
 * @version 2024-05-11
 */
@Service
public class EmployeeResultService extends CrudService<EmployeeResultDao, EmployeeResult> {
	@Autowired
	private EmployeeResultDao employeeResultDao;
	/**
	 * 获取单条数据
	 * @param employeeResult
	 * @return
	 */
	@Override
	public EmployeeResult get(EmployeeResult employeeResult) {
		return super.get(employeeResult);
	}
	
	/**
	 * 查询分页数据
	 * @param employeeResult 查询条件
	 * @param employeeResult page 分页对象
	 * @return
	 */
	@Override
	public Page<EmployeeResult> findPage(EmployeeResult employeeResult) {
		return super.findPage(employeeResult);
	}
	
	/**
	 * 查询列表数据
	 * @param employeeResult
	 * @return
	 */
	@Override
	public List<EmployeeResult> findList(EmployeeResult employeeResult) {
		return super.findList(employeeResult);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param employeeResult
	 */
	@Override
	@Transactional
	public void save(EmployeeResult employeeResult) {
		super.save(employeeResult);
	}
	
	/**
	 * 更新状态
	 * @param employeeResult
	 */
	@Override
	@Transactional
	public void updateStatus(EmployeeResult employeeResult) {
		super.updateStatus(employeeResult);
	}
	
	/**
	 * 删除数据
	 * @param employeeResult
	 */
	@Override
	@Transactional
	public void delete(EmployeeResult employeeResult) {
		super.delete(employeeResult);
	}

	public long insertBatch(List<EmployeeResult> EmployeeResult, Integer batchSize){
		return employeeResultDao.insertBatch(EmployeeResult, batchSize);
	}

	/**
	 * @Description: MySQL导出，导出任务批次数据
	 * @param path java.lang.String:
	 * @return: void
	 * @Author: dhx
	 * @Update:
	 * @Date: 2024/5/10 16.30
	 */
	public void exportEmployee(String path){
		// 获取要导出的数据
		List<EmployeeResult> EmployeeNumbers = employeeResultDao.findEmployeeForm();
		// 定义文件存储路径以及文件名
		path = path + "/" + "employee信息_js_sys_employee.csv";
		path = path.replace("\\\\","/");
		File file = new File(path);
		CsvOperationUtils.export(EmployeeNumbers,file,",", EmployeeResult.class);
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
	public void importEmployee(MultipartFile multipartFile) throws IOException {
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

		// 将解密后的文件转换为 List<EmployeeResult>
		List<EmployeeResult> employeeNumbers = CsvOperationUtils.read(",", decryptedFile, EmployeeResult.class);

		// 删除临时文件
		decryptedFile.delete();
		file.delete(); // 也可以选择删除原始文件

		for (EmployeeResult employeeResult : employeeNumbers) {
			boolean flag = employeeResultDao.findResultByEmployeeCode(employeeResult.getEmpCode()).size() == 0;
			if (flag) {
				employeeResultDao.batchEmployeeSave(employeeResult);
			} else {
				employeeResultDao.batchEmployeeUpdate(employeeResult);
			}
		}
	}

}