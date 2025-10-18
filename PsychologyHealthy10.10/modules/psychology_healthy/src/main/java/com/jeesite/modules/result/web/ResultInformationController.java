package com.jeesite.modules.result.web;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jeesite.modules.enumpackage.UserIdentity;
import com.jeesite.modules.result.dao.ResultInformationDao;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import com.jeesite.modules.sys.dao.CompanyDao;
import com.jeesite.modules.sys.dao.EmpUserDao;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.entity.User;
import com.jeesite.modules.sys.service.CompanyService;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.sys.utils.UserUtils;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jeesite.common.config.Global;
import com.jeesite.common.entity.Page;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.result.entity.ResultInformation;
import com.jeesite.modules.result.service.ResultInformationService;

/**
 * emotion_subjectController
 * @author ztf
 * @version 2024-05-13
 */
@Controller
@RequestMapping(value = "${adminPath}/result/resultInformation")
public class ResultInformationController extends BaseController {

	@Autowired
	private ResultInformationService resultInformationService;
	@Autowired
	private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
	@Autowired
	private CompanyService companyService;
	@Autowired
	private SubjectInformationDao subjectInformationDao;
	@Autowired
	private ResultInformationDao resultInformationDao;
	@Autowired
	private EmpUserDao empUserDao;
	@Autowired
	private CompanyDao companyDao;

	/**
	 * 获取数据
	 */
	@ModelAttribute
	public ResultInformation get(Long mid, boolean isNewRecord) {
		return resultInformationService.get(mid, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("result:resultInformation:view")
	@RequestMapping(value = {"list", ""})
	public String list(ResultInformation resultInformation, Model model) {
		model.addAttribute("resultInformation", resultInformation);
		return "modules/result/resultInformationList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("result:resultInformation:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<ResultInformation> listData(ResultInformation resultInformation, HttpServletRequest request, HttpServletResponse response) {
		resultInformation.setPage(new Page<>(request, response));
		Page<ResultInformation> page = resultInformationService.findPage(resultInformation);
		return page;
	}

	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("result:resultInformation:view")
	@RequestMapping(value = "listData1")
	@ResponseBody
	public Page<ResultInformation> listData1(ResultInformation resultInformation, HttpServletRequest request, HttpServletResponse response) {
		User currentUser = UserUtils.getUser();
		String userCode = currentUser.getUserCode();
		String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
		Integer pageNo = resultInformation.getPageNo();
		List<String> testNumbers = new ArrayList<>();
		String type = UserIdentity.part.getName();
		if (!resultInformation.getTestNumber().equals("")) {
			testNumbers.add(resultInformation.getTestNumber());
		} else {
			String loginCode = EmpUtils.getEmployee().getEmpCode();
			testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
		}
		if (pageNo == null) {
			pageNo = 1;
		}
		pageNo = (pageNo - 1) * 20;
		List<String> departments = new ArrayList<>();
		if (userIdentity.equals(UserIdentity.superAdministrator.getName())){
			departments = companyDao.findAllCompanyCode();
		}else {
			departments = EmpUtils.getChildrenAndItselfCompanyCodes();
		}
		if (!resultInformation.getPposition().equals("")) {
			Company company = new Company();
			company.setCompanyCode(resultInformation.getPposition());
			company = companyService.findList(company).get(0);
			departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
		}
		String gender = resultInformation.getPgender();
		String name = resultInformation.getPname();
		String pidcard = resultInformation.getPidcard();
		String age = "null";
		Long psychologyStatus = resultInformation.getPsychologyStatus();
		Long alarmStatus = resultInformation.getAlarmStatus();
		Integer no = subjectInformationDao.findAllNumByTestNumber(type, departments, testNumbers.size(), testNumbers, gender, name, pidcard, age,alarmStatus,psychologyStatus);
		List<ResultInformation> resultInformations = resultInformationDao.findResultInformationByLevel(pageNo, departments, testNumbers.size(), testNumbers, gender, name, pidcard, age,alarmStatus,psychologyStatus);
		Page<ResultInformation> pages = new Page<>();
		pages.setCount(no);
		pages.setPageNo(pageNo / 20 + 1);
		pages.setList(resultInformations);
		return pages;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("result:resultInformation:view")
	@RequestMapping(value = "form")
	public String form(ResultInformation resultInformation, Model model) {
		model.addAttribute("resultInformation", resultInformation);
		return "modules/result/resultInformationForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("result:resultInformation:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated ResultInformation resultInformation) {
		resultInformationService.save(resultInformation);
		return renderResult(Global.TRUE, text("保存emotion_subject成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("result:resultInformation:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(ResultInformation resultInformation) {
		resultInformationService.delete(resultInformation);
		return renderResult(Global.TRUE, text("删除emotion_subject成功！"));
	}

	/**
	 * 查询列表
	 */
	@RequiresPermissions("result:resultInformation:view")
	@RequestMapping(value = {"index", ""})
	public String index(ResultInformation resultInformation, Model model) {
		model.addAttribute("resultInformation", resultInformation);
		model.addAttribute("ctrlPermi", Global.getConfig("user.adminCtrlPermi", "2"));
		return "modules/result/resultInformationIndex";
	}
}