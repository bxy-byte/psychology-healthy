package com.jeesite.modules.face.web;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jeesite.modules.face.service.FaceEngineService;
import com.jeesite.modules.subject.service.SubjectInformationService;
import com.jeesite.modules.sys.dao.EmpUserDao;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.utils.MinioUtils;
import com.jeesite.modules.test.entity.TestNumber;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.expression.spel.ast.NullLiteral;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.jeesite.common.config.Global;
import com.jeesite.common.entity.Page;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.face.entity.FaceInformation;
import com.jeesite.modules.face.service.FaceInformationService;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;


/**
 * face_informationController
 * @author ztf
 * @version 2024-03-29
 */
@Controller
@RequestMapping(value = "${adminPath}/face/faceInformation")
public class FaceInformationController extends BaseController {

	@Autowired
	private FaceInformationService faceInformationService;
	@Autowired
	private SubjectInformationService subjectInformationService;
	@Autowired
	private FaceEngineService faceEngineService;
	@Autowired
	private MinioUtils minioUtils;
	@Autowired
	private EmpUserDao empUserDao;

	@Value("${projectFile.path}")
	private String projectFilePath;
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public FaceInformation get(String pidcard, boolean isNewRecord) {
		return faceInformationService.get(pidcard, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("face:faceInformation:view")
	@RequestMapping(value = {"list", ""})
	public String list(FaceInformation faceInformation, Model model) {
		model.addAttribute("faceInformation", faceInformation);
		return "modules/face/faceInformationList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("face:faceInformation:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<FaceInformation> listData(FaceInformation faceInformation, HttpServletRequest request, HttpServletResponse response) {
		faceInformation.setPage(new Page<>(request, response));
		Page<FaceInformation> page = faceInformationService.findPage(faceInformation);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("face:faceInformation:view")
	@RequestMapping(value = "form")
	public String form(FaceInformation faceInformation, Model model) {
		model.addAttribute("faceInformation", faceInformation);
		return "modules/face/faceInformationForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("face:faceInformation:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated FaceInformation faceInformation) {
		faceInformationService.save(faceInformation);
		return renderResult(Global.TRUE, text("保存face_information成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("face:faceInformation:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(FaceInformation faceInformation) {
		faceInformationService.delete(faceInformation);
		return renderResult(Global.TRUE, text("删除face_information成功！"));
	}

	/**
	* @Description: 保存、填写或修改身份信息数据
	* @param pname java.lang.String:姓名
	 * @param age java.lang.Integer:年龄
	 * @param pgender java.lang.String:性别
	 * @param pidcard java.lang.String:身份证号
	 * @param company com.jeesite.modules.sys.entity.Company:部职别
	 * @param idFile org.springframework.web.multipart.MultipartFile:证件照
	 * @param shotFile org.springframework.web.multipart.MultipartFile: 近期照
	* @return: void
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/31 9:07
	*/
	@RequestMapping(value = "insertOrModifyInformation")
	@ResponseBody
	public void insertOrModifyInformation(@RequestParam("pname") String pname,
										  @RequestParam("age") Integer age,
										  @RequestParam("pgender") String pgender,
										  @RequestParam("pidcard") String pidcard,
										  Company company,
										  @RequestParam("idFile") MultipartFile idFile,
										  @RequestParam("shotFile") MultipartFile shotFile) throws Exception {
		StringBuilder encryptedId = new StringBuilder();

		// 遍历身份证号的每一位
		for (int i = 0; i < pidcard.length(); i++) {
			// 将每位数字加上固定值（例如：5），并对10取模
			int newDigit = (Character.getNumericValue(pidcard.charAt(i)) + 5) % 10;
			encryptedId.append(newDigit);
		}
		String encryptedPidcard = encryptedId.toString();
		byte[] feature = faceEngineService.getFaceFeature(shotFile);
		String path = projectFilePath + "/人员照片";
		path = path.replace("\\\\","/");
		File file = new File(path);
		if (!file.exists()) {
			file.mkdirs();
		}
		String shotFilePath = path +"/"+ pname + "_" + encryptedPidcard + "_"+"近期照.jpg";
		String idFilePath = path +"/" +pname + "_" + encryptedPidcard + "_"+"身份证照.jpg";
		try {
			idFile.transferTo(new File(idFilePath)); // 存储文件到指定路径
			shotFile.transferTo(new File(shotFilePath));
		} catch (IOException e) {
			e.printStackTrace();
			// 处理存储文件时的异常
		}
		subjectInformationService.insertOrModifyInformation(pname, age, pgender, encryptedPidcard, company,idFilePath, shotFilePath, feature);
	}

//	public static MultipartFile convert(String filePath) throws IOException {
//		File file = new File(filePath);
//		FileInputStream input = new FileInputStream(file);
//		byte[] bytes = new byte[(int) file.length()];
//		input.read(bytes);
//		input.close();
//		return new MockMultipartFile(file.getName(), file.getName(), null, bytes);
//	}

	@RequestMapping(value = "insertFile")
	@ResponseBody
	public void insertFile(MultipartFile file) throws Exception {
		faceInformationService.readExcel(file);
	}

	/**
	* @Description: 存储文件，并返回相应路径
	* @param multipartFile org.springframework.web.multipart.MultipartFile:
	* @return: void
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/6 11:29
	*/
	@RequestMapping(value = "insert")
	@ResponseBody
	public void insert(MultipartFile multipartFile) throws Exception {
//		faceInformationService.insert(multipartFile);
		Map<String, Object> stringObjectMap = minioUtils.uploadInputStream(multipartFile);
		System.out.println("success!");
	}

	/**
	* @Description: 根据相应路径，获取图片url并显示出来
	* @param filename java.lang.String:
	* @return: java.lang.String
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/6 11:29
	*/
	public String getPreviewFileUrl(String filename) {
		return minioUtils.getPreviewFileUrl(filename);
	}

	@RequestMapping(value = "get1")
	@ResponseBody
	public List<String> get1(){
		List<String> result = empUserDao.findLoginCode();
		return result;
	}


//读卡器读取身份证信息
	@RequestMapping(value = "duka")
	@ResponseBody
	public List<String> duka(){
		List<String> result = faceInformationService.duka();
		return result;
	}


}