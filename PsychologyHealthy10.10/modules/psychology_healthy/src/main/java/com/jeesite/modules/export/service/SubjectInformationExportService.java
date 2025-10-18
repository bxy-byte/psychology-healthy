package com.jeesite.modules.export.service;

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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.export.entity.SubjectInformationExport;
import com.jeesite.modules.export.dao.SubjectInformationExportDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * subject_informationService
 * @author ztf
 * @version 2024-05-16
 */
@Service
public class SubjectInformationExportService extends CrudService<SubjectInformationExportDao, SubjectInformationExport> {
	@Autowired
	private SubjectInformationExportDao subjectInformationExportDao;
	@Autowired
	private EncryptionConfig encryptionConfig;
	/**
	 * 获取单条数据
	 * @param subjectInformationExport
	 * @return
	 */
	@Override
	public SubjectInformationExport get(SubjectInformationExport subjectInformationExport) {
		return super.get(subjectInformationExport);
	}
	
	/**
	 * 查询分页数据
	 * @param subjectInformationExport 查询条件
	 * @param subjectInformationExport page 分页对象
	 * @return
	 */
	@Override
	public Page<SubjectInformationExport> findPage(SubjectInformationExport subjectInformationExport) {
		return super.findPage(subjectInformationExport);
	}
	
	/**
	 * 查询列表数据
	 * @param subjectInformationExport
	 * @return
	 */
	@Override
	public List<SubjectInformationExport> findList(SubjectInformationExport subjectInformationExport) {
		return super.findList(subjectInformationExport);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param subjectInformationExport
	 */
	@Override
	@Transactional
	public void save(SubjectInformationExport subjectInformationExport) {
		super.save(subjectInformationExport);
	}
	
	/**
	 * 更新状态
	 * @param subjectInformationExport
	 */
	@Override
	@Transactional
	public void updateStatus(SubjectInformationExport subjectInformationExport) {
		super.updateStatus(subjectInformationExport);
	}
	
	/**
	 * 删除数据
	 * @param subjectInformationExport
	 */
	@Override
	@Transactional
	public void delete(SubjectInformationExport subjectInformationExport) {
		super.delete(subjectInformationExport);
	}

	public void exportSubjectInformation(String path){
		// 获取要导出的数据
		List<SubjectInformationExport> subjectInformationResults= subjectInformationExportDao.findSubjectInformation();
		// 定义文件存储路径以及文件名
		path = path + "/" + "人员列表_subject_information.csv";
		path = path.replace("\\\\","/");
		File file = new File(path);
		CsvOperationUtils.export(subjectInformationResults,file,",",SubjectInformationExport.class);
	}

	public void importSubjectInformationFile(MultipartFile multipartFile) throws IOException {
		// multipartFile转file文件，生成临时文件
		File file = FileUploadUtils.toFile(multipartFile);

		// 读取文件的字节数组
		byte[] fileBytes = Files.readAllBytes(file.toPath());

		// 解密文件字节数组
		byte[] decryptedBytes = FileEncryptionUtil.decryptFile(fileBytes, "4E@c5!zqF8X&2DkT");

		// 创建一个新的临时文件用于保存解密后的内容
		File decryptedFile = File.createTempFile("decrypted_", ".csv"); // 根据需要指定后缀名
		try (FileOutputStream fos = new FileOutputStream(decryptedFile)) {
			fos.write(decryptedBytes);
		}

		// 将解密后的文件转换为 List<SubjectInformationExport>
		List<SubjectInformationExport> subjectInformationResults = CsvOperationUtils.read(",", decryptedFile, SubjectInformationExport.class);

		// 删除临时文件
		decryptedFile.delete();
		file.delete(); // 也可以选择删除原始文件

		for (SubjectInformationExport subjectInformationExport : subjectInformationResults) {
			boolean flag = subjectInformationExportDao.findSubjectInformationByPidCard(subjectInformationExport.getPidcard()).size() == 0;
			if (flag) {
				subjectInformationExportDao.insertSubjectInformation(subjectInformationExport);
			} else {
				subjectInformationExportDao.updateSubjectInformation(subjectInformationExport);
			}
		}
}}