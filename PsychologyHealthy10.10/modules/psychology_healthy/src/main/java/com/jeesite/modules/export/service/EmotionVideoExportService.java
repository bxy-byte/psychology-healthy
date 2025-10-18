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
import com.jeesite.modules.export.entity.EmotionVideoExport;
import com.jeesite.modules.export.dao.EmotionVideoExportDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * emotion_videoService
 * @author szj
 * @version 2024-05-16
 */
@Service
public class EmotionVideoExportService extends CrudService<EmotionVideoExportDao, EmotionVideoExport> {

	@Autowired
	private EmotionVideoExportDao emotionVideoExportDao;
	/**
	 * 获取单条数据
	 * @param emotionVideoExport
	 * @return
	 */
	@Override
	public EmotionVideoExport get(EmotionVideoExport emotionVideoExport) {
		return super.get(emotionVideoExport);
	}
	
	/**
	 * 查询分页数据
	 * @param emotionVideoExport 查询条件
	 * @param emotionVideoExport page 分页对象
	 * @return
	 */
	@Override
	public Page<EmotionVideoExport> findPage(EmotionVideoExport emotionVideoExport) {
		return super.findPage(emotionVideoExport);
	}
	
	/**
	 * 查询列表数据
	 * @param emotionVideoExport
	 * @return
	 */
	@Override
	public List<EmotionVideoExport> findList(EmotionVideoExport emotionVideoExport) {
		return super.findList(emotionVideoExport);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param emotionVideoExport
	 */
	@Override
	@Transactional
	public void save(EmotionVideoExport emotionVideoExport) {
		super.save(emotionVideoExport);
	}
	
	/**
	 * 更新状态
	 * @param emotionVideoExport
	 */
	@Override
	@Transactional
	public void updateStatus(EmotionVideoExport emotionVideoExport) {
		super.updateStatus(emotionVideoExport);
	}
	
	/**
	 * 删除数据
	 * @param emotionVideoExport
	 */
	@Override
	@Transactional
	public void delete(EmotionVideoExport emotionVideoExport) {
		super.delete(emotionVideoExport);
	}

	public void exportEmotionVideo(String path){
		// 获取要导出的数据
		List<EmotionVideoExport> emotionResults= emotionVideoExportDao.findEmotionVideo();
		// 定义文件存储路径以及文件名
		path = path + "/" + "情绪视频_emotion_video.csv";
		path = path.replace("\\\\","/");
		File file = new File(path);
		CsvOperationUtils.export(emotionResults,file,",",EmotionVideoExport.class);
	}

	public void importEmotionVideoFile(MultipartFile multipartFile) throws IOException {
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

		// 将解密后的文件转换为 List<EmotionVideoExport>
		List<EmotionVideoExport> emotionResults = CsvOperationUtils.read(",", decryptedFile, EmotionVideoExport.class);

		// 删除临时文件
		decryptedFile.delete();
		file.delete(); // 也可以选择删除原始文件

		for (EmotionVideoExport emotionVideoExport : emotionResults) {
			boolean flag = emotionVideoExportDao.findEmotionVideoIdByVideoId(emotionVideoExport.getVideoId()).size() == 0;
			if (flag) {
				emotionVideoExportDao.insertIntoEmotionVideo(emotionVideoExport);
			} else {
				emotionVideoExportDao.updateEmotionVideo(emotionVideoExport);
			}
		}
	}

}