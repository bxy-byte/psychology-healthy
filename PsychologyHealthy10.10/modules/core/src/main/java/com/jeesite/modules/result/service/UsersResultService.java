package com.jeesite.modules.result.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.jeesite.modules.result.entity.UsersResult;
import com.jeesite.modules.sys.entity.FileEncryptionUtil;
import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.result.dao.UsersResultDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * 用户表Service
 * @author dhx
 * @version 2024-05-11
 */
@Service
public class UsersResultService extends CrudService<UsersResultDao, UsersResult> {

	@Autowired
	private UsersResultDao usersResultDao;
	/**
	 * 获取单条数据
	 * @param users
	 * @return
	 */
	@Override
	public UsersResult get(UsersResult users) {
		return super.get(users);
	}
	
	/**
	 * 查询分页数据
	 * @param users 查询条件
	 * @param users page 分页对象
	 * @return
	 */
	@Override
	public Page<UsersResult> findPage(UsersResult users) {
		return super.findPage(users);
	}
	
	/**
	 * 查询列表数据
	 * @param users
	 * @return
	 */
	@Override
	public List<UsersResult> findList(UsersResult users) {
		return super.findList(users);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param users
	 */
	@Override
	@Transactional
	public void save(UsersResult users) {
		super.save(users);
	}
	
	/**
	 * 更新状态
	 * @param
	 */
	@Override
	@Transactional
	public void updateStatus(UsersResult users) {
		super.updateStatus(users);
	}
	
	/**
	 * 删除数据
	 * @param
	 */
	@Override
	@Transactional
	public void delete(UsersResult testNumber) {
		super.delete(testNumber);
	}

	public long insertBatch(List<UsersResult> Users1, Integer batchSize){
		return usersResultDao.insertBatch(Users1, batchSize);
	}

	/**
	 * @Description: MySQL导出，导出任务批次数据
	 * @param path java.lang.String:
	 * @return: void
	 * @Author: dhx
	 * @Update:
	 * @Date: 2024/5/10 16.30
	 */
	public void exportUser(String path){
		// 获取要导出的数据
		List<UsersResult> userNumbers = usersResultDao.findUserForm();
		// 定义文件存储路径以及文件名
		path = path + "/" + "用户信息_js_sys_user.csv";
		path = path.replace("\\\\","/");
		File file = new File(path);
		CsvOperationUtils.export(userNumbers,file,",", UsersResult.class);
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
	public void importEmpUsers(MultipartFile multipartFile) throws IOException {
		// multipartFile转file文件，生成临时文件
		File file = FileUploadUtils.toFile(multipartFile);

		// 读取文件的字节数组
		byte[] fileBytes = Files.readAllBytes(file.toPath());

		// 解密文件字节数组
		byte[] decryptedBytes = FileEncryptionUtil.decryptFile(fileBytes,"4E@c5!zqF8X&2DkT"); // 请使用实际的加密密钥

		// 创建一个新的临时文件用于保存解密后的内容
		File decryptedFile = File.createTempFile("decrypted_", ".csv"); // 根据需要指定后缀名
		try (FileOutputStream fos = new FileOutputStream(decryptedFile)) {
			fos.write(decryptedBytes);
		}

		// 将解密后的文件转换为 List<UsersResult>
		List<UsersResult> userNumbers = CsvOperationUtils.read(",", decryptedFile, UsersResult.class);

		// 删除临时文件
		decryptedFile.delete();
		file.delete(); // 也可以选择删除原始文件

		for (UsersResult usersResult : userNumbers) {
			boolean flag = usersResultDao.findResultByUserCode(usersResult.getUserCode()).size() == 0;
			if (flag) {
				usersResultDao.batchUserSave(usersResult);
			} else {
				usersResultDao.batchUserUpdate(usersResult);
			}
		}
	}



}