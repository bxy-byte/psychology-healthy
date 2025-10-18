package com.jeesite.modules.emotion.service;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

import com.jeesite.modules.enumpackage.UserIdentity;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.VideoSubject;
import com.jeesite.modules.sys.dao.CompanyDao;
import com.jeesite.modules.sys.dao.EmpUserDao;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.entity.User;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.sys.utils.NewDateUtils;
import com.jeesite.modules.sys.utils.UserUtils;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.test.service.TestNumberService;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import com.jeesite.modules.user.entity.UserLimitOfAuthority;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.emotion.entity.EmotionVideo;
import com.jeesite.modules.emotion.dao.EmotionVideoDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * emotion_videoService
 * @author ztf
 * @version 2024-03-04
 */
@Service
public class EmotionVideoService extends CrudService<EmotionVideoDao, EmotionVideo> {
	@Autowired
	private EmotionVideoDao emotionVideoDao;
	@Autowired
	private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
	@Autowired
	private NewDateUtils newDateUtils;
	@Autowired
	private TestNumberService testNumberService;
	@Autowired
	private EmpUserDao empUserDao;
	@Autowired
	private CompanyDao companyDao;

	@Value("${projectFile.path}")
	private String projectFilePath;
	/**
	 * 获取单条数据
	 * @param emotionVideo
	 * @return
	 */
	@Override
	public EmotionVideo get(EmotionVideo emotionVideo) {
		return super.get(emotionVideo);
	}
	
	/**
	 * 查询分页数据
	 * @param emotionVideo 查询条件
	 * @param emotionVideo page 分页对象
	 * @return
	 */
	@Override
	public Page<EmotionVideo> findPage(EmotionVideo emotionVideo) {
		return super.findPage(emotionVideo);
	}
	
	/**
	 * 查询列表数据
	 * @param emotionVideo
	 * @return
	 */
	@Override
	public List<EmotionVideo> findList(EmotionVideo emotionVideo) {
		return super.findList(emotionVideo);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param emotionVideo
	 */
	@Override
	@Transactional
	public void save(EmotionVideo emotionVideo) {
		super.save(emotionVideo);
	}
	
	/**
	 * 更新状态
	 * @param emotionVideo
	 */
	@Override
	@Transactional
	public void updateStatus(EmotionVideo emotionVideo) {
		super.updateStatus(emotionVideo);
	}
	
	/**
	 * 删除数据
	 * @param emotionVideo
	 */
	@Override
	@Transactional
	public void delete(EmotionVideo emotionVideo) {
		super.delete(emotionVideo);
	}

	/**
	 * @Description: 返回无效视频个数
	 * @param  :
	 * @return: java.lang.Integer
	 * @Author: ztf
	 * @Update:
	 * @Date: 2024/4/28 11:38
	 */
	public Integer getTheNumberOfInvalidVideos(String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers){
		User currentUser = UserUtils.getUser();
		String userCode = currentUser.getUserCode();
		String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
		String levelType = UserIdentity.part.getName();
		List<String> departments = new ArrayList<>();
		if (testNumbers.size()==0){
			String loginCode = EmpUtils.getEmployee().getEmpCode();
			testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
		}
		boolean flag = company.getCompanyCode().equals("null");
		if (!flag){
			departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
		}else {
			if (userIdentity.equals(UserIdentity.superAdministrator.getName())){
				departments = companyDao.findAllCompanyCode();
			} else{
				departments = EmpUtils.getChildrenAndItselfCompanyCodes();
			}
		}
		Integer num = 0;
		num = emotionVideoDao.getTheNumberOfInvalidVideos(levelType,gender, startTime, endTime, startAge, endAge, departments, testNumbers.size(), testNumbers);
		return num;
	}

	public void updateOrInsertVideoByPidCard(String videoId, MultipartFile videoFile,MultipartFile nirVideoFile,String pidCard,String pname,TestNumber testNumber) {
		projectFilePath = "D:\\chu\\Data";
		String path = projectFilePath + "\\人员采集视频";
//		path = path.replace("\\\\","\\");
		File file = new File(path);
		if (!file.exists()) {
			file.mkdirs();
		}
		long currentTimeStamp = System.currentTimeMillis();
		String videoFileName = pname + "_" + "正常视频" + "_"+ testNumber.getTestNumberName()+"_" + currentTimeStamp + ".avi";
		String videoFilePath = path + "\\" + videoFileName;
		String nirVideoFileName = pname + "_" + "红外视频" + "_"+ testNumber.getTestNumberName()+"_"+ currentTimeStamp+".avi";
		String nirVideoFilePath = path + "\\" + nirVideoFileName;
		String newVideoId = pname + "_" + currentTimeStamp;
		int size = (int)videoFile.getSize();
		try {
			// 存储文件到指定路径
			videoFile.transferTo(new File(videoFilePath));
			nirVideoFile.transferTo(new File(nirVideoFilePath));
		} catch (IOException e) {
			e.printStackTrace();
			// 处理存储文件时的异常
		}
		EmotionVideo emotionVideo = emotionVideoDao.findEmotionVideoByVideoId(videoId);
		File oldVideofile = new File(emotionVideo.getVideoPath());
		File oldNirVideoFile = new File(emotionVideo.getNirVideoPath());
		oldVideofile.delete();
		oldNirVideoFile.delete();
		emotionVideoDao.updateEmotionVideoByPidCard(videoFileName,videoFilePath,nirVideoFilePath,size,videoId,newVideoId);
	}

	public void insertEmotionVideo(MultipartFile videoFile,MultipartFile nirVideoFile,String pidCard,String pname,TestNumber testNumber){
		String path = projectFilePath + "/人员采集视频";
		path = path.replace("\\\\","/");
		File file = new File(path);
		if (!file.exists()) {
			file.mkdirs();
		}
		long currentTimeStamp = System.currentTimeMillis();
		String videoFileName = pname + "_" + "正常视频" + "_"+ testNumber.getTestNumberName()+"_" + currentTimeStamp + ".avi";
		String videoFilePath = path + "/" + videoFileName;
		String nirVideoFileName = pname + "_" + "红外视频" + "_"+ testNumber.getTestNumberName()+"_"+ currentTimeStamp+".avi";
		String nirVideoFilePath = path + "/" + nirVideoFileName;
		int size = (int)videoFile.getSize();
		String videoId = pname + "_" + currentTimeStamp;
		try {
			// 存储文件到指定路径
			videoFile.transferTo(new File(videoFilePath));
			nirVideoFile.transferTo(new File(nirVideoFilePath));
		} catch (IOException e) {
			e.printStackTrace();
			// 处理存储文件时的异常
		}
		EmotionVideo emotionVideo = new EmotionVideo();
		emotionVideo.setVideoId(videoId);
		emotionVideo.setPidcard(pidCard);
		emotionVideo.setVideoName(videoFileName);
		emotionVideo.setVideoPath(videoFilePath);
		emotionVideo.setNirVideoPath(nirVideoFilePath);
		emotionVideo.setVideoSize(size);
		emotionVideo.setCreatedAt(new Date());
		emotionVideo.setTestNumber(testNumber.getTestNumber());
		emotionVideo.setTestNumberName(testNumber.getTestNumberName());
		insert(emotionVideo);
	}



	public List<VideoSubject> findInformationByInvalidVideo(String gender, String startDate, String endDate, String startAge, String endAge, Company company, List<String> testNumbers) {
		User currentUser = UserUtils.getUser();
		String userCode = currentUser.getUserCode();
		String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
		String levelType = UserIdentity.part.getName();
		List<String> departments = new ArrayList<>();
		if (testNumbers.size()==0){
			String loginCode = EmpUtils.getEmployee().getEmpCode();
			testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
		}
		boolean flag = company.getCompanyCode().equals("null");
		if (!flag){
			departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
		}else {
			if (userIdentity.equals(UserIdentity.superAdministrator.getName())){
				departments = companyDao.findAllCompanyCode();
			} else{
				departments = EmpUtils.getChildrenAndItselfCompanyCodes();
			}
		}
		List<VideoSubject> result = new ArrayList<>();
		result = emotionVideoDao.findInformationByInvalidVideo(levelType,gender, startDate, endDate, startAge, endAge, departments, testNumbers.size(), testNumbers);
		return result;
	}

	public EmotionVideo findVideoPathByPidCard(String videoId) {
		EmotionVideo emotionVideo = emotionVideoDao.findVideoPathByPidCard(videoId);
		return emotionVideo;

	}

	public void deleteVideoIdFromEmotionVideo(String videoId){
		emotionVideoDao.deleteVideoIdFromEmotionVideo(videoId);
	}

	/**
	* @Description: 返回测试人员视频状态
	* @param testnumber java.lang.String:
	* @return: java.util.List<com.jeesite.modules.subject.entity.VideoSubject>
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/22 15:48
	*/
	public List<VideoSubject> findVideoStatusByDate(String testnumber){
		TestNumber testNumber = new TestNumber();
		testNumber.setTestNumber(testnumber);
		testNumber = testNumberService.get(testNumber);
		List<String> departments = findDepartmentByTestNumber(testNumber.getDepartments());
		Date date = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String startDate = dateFormat.format(date).toString();
		String endDate = newDateUtils.getNextDay(startDate);
		List<VideoSubject> result = emotionVideoDao.findVideoStatusByDate(startDate,endDate,departments,testnumber);
		return result;
	}

	/**
	* @Description: 根据所传字符串，解析成我们可用的字符串
	* @param departs java.lang.String:
	* @return: java.util.List<java.lang.String>
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/22 9:57
	*/
	public List<String> findDepartmentByTestNumber(String departs){
		String[] parts = departs.split(";");
		List<String> departments = Arrays.asList(parts);
		return departments;
	}

	/**
	* @Description: 返回测试人员名单
	* @param testnumber java.lang.String:
	* @return: java.util.List<com.jeesite.modules.subject.entity.VideoSubject>
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/22 15:50
	*/
	public List<VideoSubject> findListOfTestingPersonnel(String testnumber){
		List<VideoSubject> result = emotionVideoDao.findListOfTestingPersonnel(testnumber);
		return result;
	}

	/**
	* @Description: 返回未测试人员名单
	* @param testnumber java.lang.String:
	* @return: java.util.List<com.jeesite.modules.subject.entity.VideoSubject>
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/22 15:57
	*/
	public List<VideoSubject> findListOfUntestedPersonnel(String testnumber){
		List<String> testPerson = emotionVideoDao.findListOfTestingPersonnelPidCard(testnumber);
		TestNumber testNumber = new TestNumber();
		testNumber.setTestNumber(testnumber);
		testNumber = testNumberService.get(testNumber);
		List<String> departments = findDepartmentByTestNumber(testNumber.getDepartments());
		List<VideoSubject> allPerson = emotionVideoDao.findListOfAllPerson(departments);
		List<VideoSubject> unTestedPerson = aSubB(allPerson,testPerson);
		return unTestedPerson;
	}

	public List<VideoSubject> aSubB(List<VideoSubject> a, List<String> b) {
		Set<String> setB = new HashSet<>(b); // 将列表b转换为HashSet以提高查找效率
		List<VideoSubject> result = new ArrayList<>();
		for (VideoSubject videoSubject : a) {
			String pidCard = videoSubject.getPidcard();
			if (!setB.contains(pidCard)) { // 仅当setB中不包含a中的元素时添加到结果列表
				result.add(videoSubject);
			}
		}
		return result;
	}



}

