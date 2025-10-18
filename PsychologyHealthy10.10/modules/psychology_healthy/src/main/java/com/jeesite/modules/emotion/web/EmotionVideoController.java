package com.jeesite.modules.emotion.web;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jeesite.modules.emotion.service.EmotionResultService;
import com.jeesite.modules.subject.entity.VideoSubject;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.test.entity.TestNumber;
import io.swagger.annotations.Api;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.jeesite.common.config.Global;
import com.jeesite.common.entity.Page;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.emotion.entity.EmotionVideo;
import com.jeesite.modules.emotion.service.EmotionVideoService;
import org.springframework.web.multipart.MultipartFile;

/**
 * emotion_videoController
 * @author ztf
 * @version 2024-03-04
 */
@Api(tags = "EmotionVideo - 情绪视频")
@Controller
@RequestMapping(value = "${adminPath}/emotion/emotionVideo")
public class EmotionVideoController extends BaseController {

	@Autowired
	private EmotionVideoService emotionVideoService;
	@Autowired
	private EmotionResultService emotionResultService;


	/**
	 * 获取数据
	 */
	@ModelAttribute
	public EmotionVideo get(String videoId, boolean isNewRecord) {
		return emotionVideoService.get(videoId, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("emotion:emotionVideo:view")
	@RequestMapping(value = {"list", ""})
	public String list(EmotionVideo emotionVideo, Model model) {
		model.addAttribute("emotionVideo", emotionVideo);
		return "modules/emotion/emotionVideoList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("emotion:emotionVideo:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<EmotionVideo> listData(EmotionVideo emotionVideo, HttpServletRequest request, HttpServletResponse response) {
		emotionVideo.setPage(new Page<>(request, response));
		Page<EmotionVideo> page = emotionVideoService.findPage(emotionVideo);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("emotion:emotionVideo:view")
	@RequestMapping(value = "form")
	public String form(EmotionVideo emotionVideo, Model model) {
		model.addAttribute("emotionVideo", emotionVideo);
		return "modules/emotion/emotionVideoForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("emotion:emotionVideo:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated EmotionVideo emotionVideo) {
		emotionVideoService.save(emotionVideo);
		return renderResult(Global.TRUE, text("保存emotion_video成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("emotion:emotionVideo:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(EmotionVideo emotionVideo) {
		emotionVideoService.delete(emotionVideo);
		return renderResult(Global.TRUE, text("删除emotion_video成功！"));
	}



	/**
	* @Description: 返回无效视频个数
	* @param  :
	* @return: java.lang.Integer
	* @Author: ztf
	* @Update:
	* @Date: 2024/4/28 11:38
	*/
	@RequestMapping(value = "getTheNumberOfInvalidVideos")
	@ResponseBody
	public Integer getTheNumberOfInvalidVideos(@RequestParam("gender") String gender,
											   @RequestParam("startTime") String startDate,
											   @RequestParam("endTime") String endDate,
											   @RequestParam("startAge") String startAge,
											   @RequestParam("endAge") String endAge,
											   Company company,
											   @RequestParam("testNumbers") List<String> testNumbers){
		Integer num = emotionVideoService.getTheNumberOfInvalidVideos(gender, startDate, endDate, startAge, endAge, company, testNumbers);
		return num;
	}

	/**
	* @Description: 人员管理界面，按身份信息更新视频数据
	* @param videoId java.lang.String:
	 * @param videoFile org.springframework.web.multipart.MultipartFile:
	 * @param nirVideoFile org.springframework.web.multipart.MultipartFile:
	 * @param pidCard java.lang.String:
	 * @param pname java.lang.String:
	 * @param testNumber com.jeesite.modules.test.entity.TestNumber:
	* @return: void
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/23 11:41
	*/
	@RequestMapping(value = "updateOrInsertVideoByPidCard")
	@ResponseBody
	public void updateOrInsertVideoByPidCard(String videoId, MultipartFile videoFile,MultipartFile nirVideoFile,String pidCard,String pname,TestNumber testNumber) {
		emotionVideoService.updateOrInsertVideoByPidCard(videoId, videoFile, nirVideoFile, pidCard, pname ,testNumber);
	}

	/**
	* @Description: 采集视频存储
	* @param videoFile org.springframework.web.multipart.MultipartFile:正常视频
	 * @param nirVideoFile org.springframework.web.multipart.MultipartFile:红外视频
	 * @param pidCard java.lang.String:身份证
	 * @param pname java.lang.String:姓名
	 * @param testNumber com.jeesite.modules.test.entity.TestNumber: 任务批次
	* @return: void
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/23 10:18
	*/
	@RequestMapping(value = "insertVideoInformation")
	@ResponseBody
	public void insertVideoInformation(MultipartFile videoFile,MultipartFile nirVideoFile,String pidCard,String pname,TestNumber testNumber){
		emotionVideoService.insertEmotionVideo(videoFile,nirVideoFile,pidCard,pname,testNumber);
	}




	/**
	 * @Description: 返回无效视频详细人员列表
	 * @param  :
	 * @return: java.util.List<com.jeesite.modules.subject.entity.VideoSubject>
	 * @Author: 鄢文杰
	 * @Update: ztf
	 * @Date: 2024/4/28 15:25
	 */
	@RequestMapping(value = "findInformationByInvalidVideo")
	@ResponseBody
	public List<VideoSubject> findInformationByInvalidVideo(@RequestParam("gender") String gender,
															@RequestParam("startTime") String startDate,
															@RequestParam("endTime") String endDate,
															@RequestParam("startAge") String startAge,
															@RequestParam("endAge") String endAge,
															Company company,
															@RequestParam("testNumbers") List<String> testNumbers){
		List<VideoSubject> result = emotionVideoService.findInformationByInvalidVideo(gender,startDate,endDate,startAge,endAge,company,testNumbers);
		return result;
	}



	/**
	 * @Description: 根据身份证查找视频存储路径
	 * @return: java.util.List<java.lang.String>
	 * @Author: 鄢文杰,ztf
	 * @Date: 2024/4/29 15:41
	 **/
	@RequestMapping(value = "findVideoPathByPidCard")
	@ResponseBody
	public ResponseEntity<?> findVideoPathByPidCard(String videoId,HttpServletResponse response) {
		EmotionVideo emotionVideo = emotionVideoService.findVideoPathByPidCard(videoId);
		String videoPath = emotionVideo.getVideoPath();
		FileInputStream fis = null;
		ServletOutputStream os = null;
		if (new File(videoPath).exists()) {
			try {
				//创建输入流
				fis = new FileInputStream(videoPath);
				//os用于输出字符流数据或者二进制的字节流数据都可以。
				os = response.getOutputStream();
				int count = 0;
				//开始读，每次读1024*8
				byte[] buffer = new byte[1024 * 8];
				//将filepath的文件放入buffer作为内存缓冲区并获得可读的长度len
				while ((count = fis.read(buffer)) != -1) {
					//写到OutputStream中，每次都是从buffer内存处的0偏移开始写，每次写count字节
					os.write(buffer, 0, count);
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					if (fis != null) {
						fis.close();
					}
					if (os != null) {
						os.close();
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			return ResponseEntity.ok().build();
		} else {
			return ResponseEntity.badRequest().body(videoPath + "  " + "当前路径下文件不存在！");
		}
	}




	@RequestMapping(value = "deleteRelevantInformationByVideoId")
	@ResponseBody
	public String deleteRelevantInformationByVideoId(@RequestParam("videoIds") List<String> videoIds){
		for (String videoId:videoIds) {
			emotionVideoService.deleteVideoIdFromEmotionVideo(videoId);
			emotionResultService.deleteVideoIdFromEmotionResult(videoId);
		}
		return renderResult(Global.TRUE, text("删除测试数据成功！"));
	}

	/**
	 * @Description: 获取当天录取视频的视频状态
	 * @return:
	 * @Author: ztf
	 * @Update:
	 * @Date: 2024/5/20 16:33
	 */
	@RequestMapping(value = "findVideoStatusByDate")
	@ResponseBody
	public List<VideoSubject> findVideoStatusByDate(String testNumber) {
		List<VideoSubject> result = emotionVideoService.findVideoStatusByDate(testNumber);
		return result;
	}

	/**
	 * @param testnumber java.lang.String:
	 * @Description: 获取当前任务批次未测试人员名单
	 * @return: java.util.List<com.jeesite.modules.subject.entity.VideoSubject>
	 * @Author: ztf
	 * @Update:
	 * @Date: 2024/5/22 11:40
	 */
	@RequestMapping(value = "findListOfUntestedPersonnel")
	@ResponseBody
	public List<VideoSubject> findListOfUntestedPersonnel(String testnumber) {
		List<VideoSubject> unTestedPerson = emotionVideoService.findListOfUntestedPersonnel(testnumber);
		return unTestedPerson;
	}

	/**
	 * @Description: 返回测试人员名单
	 * @param testnumber java.lang.String:
	 * @return: java.util.List<com.jeesite.modules.subject.entity.VideoSubject>
	 * @Author: ztf
	 * @Update:
	 * @Date: 2024/5/22 15:50
	 */
	@RequestMapping(value = "findListOfTestingPersonnel")
	@ResponseBody
	public List<VideoSubject> findListOfTestingPersonnel(String testnumber){
		List<VideoSubject> result = emotionVideoService.findListOfTestingPersonnel(testnumber);
		return result;
	}
}