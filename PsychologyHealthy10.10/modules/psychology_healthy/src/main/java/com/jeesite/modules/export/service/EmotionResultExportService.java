package com.jeesite.modules.export.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.jeesite.modules.sys.entity.FileEncryptionUtil;
import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.export.entity.EmotionResultExport;
import com.jeesite.modules.export.dao.EmotionResultExportDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * emotion_resultService
 * @author szj
 * @version 2024-05-16
 */
@Service
public class EmotionResultExportService extends CrudService<EmotionResultExportDao, EmotionResultExport> {

	@Autowired
	private EmotionResultExportDao emotionResultExportDao;
	/**
	 * 获取单条数据
	 * @param emotionResultExport
	 * @return
	 */
	@Override
	public EmotionResultExport get(EmotionResultExport emotionResultExport) {
		return super.get(emotionResultExport);
	}
	
	/**
	 * 查询分页数据
	 * @param emotionResultExport 查询条件
	 * @param emotionResultExport page 分页对象
	 * @return
	 */
	@Override
	public Page<EmotionResultExport> findPage(EmotionResultExport emotionResultExport) {
		return super.findPage(emotionResultExport);
	}
	
	/**
	 * 查询列表数据
	 * @param emotionResultExport
	 * @return
	 */
	@Override
	public List<EmotionResultExport> findList(EmotionResultExport emotionResultExport) {
		return super.findList(emotionResultExport);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param emotionResultExport
	 */
	@Override
	@Transactional
	public void save(EmotionResultExport emotionResultExport) {
		super.save(emotionResultExport);
	}
	
	/**
	 * 更新状态
	 * @param emotionResultExport
	 */
	@Override
	@Transactional
	public void updateStatus(EmotionResultExport emotionResultExport) {
		super.updateStatus(emotionResultExport);
	}
	
	/**
	 * 删除数据
	 * @param emotionResultExport
	 */
	@Override
	@Transactional
	public void delete(EmotionResultExport emotionResultExport) {
		super.delete(emotionResultExport);
	}

	public void exportEmotionResult(String path){
		// 获取要导出的数据
		List<EmotionResultExport> emotionResults= emotionResultExportDao.findEmotionResult();
		// 定义文件存储路径以及文件名
		path = path + "/" + "情绪结果_emotion_result.csv";
		path = path.replace("\\\\","/");
		File file = new File(path);
		CsvOperationUtils.export(emotionResults,file,",",EmotionResultExport.class);
	}

	public void importEmotionResultFile(MultipartFile multipartFile) throws IOException {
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

		// 将解密后的文件转换为 List<EmotionResultExport>
		List<EmotionResultExport> emotionResults = CsvOperationUtils.read(",", decryptedFile, EmotionResultExport.class);

		// 删除临时文件
		decryptedFile.delete();
		file.delete(); // 也可以选择删除原始文件

		for (EmotionResultExport emotionResultExport : emotionResults) {
			boolean flag = emotionResultExportDao.findEmotionResultByVideoId(emotionResultExport.getVideoId()).size() == 0;
			if (flag) {
				emotionResultExportDao.insertIntoEmotionResult(emotionResultExport);
			} else {
				emotionResultExportDao.updateEmotionResult(emotionResultExport);
			}
		}
	}

}