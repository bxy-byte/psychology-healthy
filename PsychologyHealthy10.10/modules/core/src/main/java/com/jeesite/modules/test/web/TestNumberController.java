package com.jeesite.modules.test.web;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.service.CompanyService;
import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import com.jeesite.modules.test.dao.TestNumberDao;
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
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.test.service.TestNumberService;
import org.springframework.web.multipart.MultipartFile;

/**
 * 测试编码Controller
 * @author YWJ
 * @version 2024-04-25
 */
@Controller
@RequestMapping(value = "${adminPath}/test/testNumber")
public class TestNumberController extends BaseController {

	@Autowired
	private TestNumberService testNumberService;
	@Autowired
	private TestNumberDao testNumberDao;
	@Autowired
	private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
	@Autowired
	private CompanyService companyService;
	
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public TestNumber get(String testNumber, boolean isNewRecord) {
		return testNumberService.get(testNumber, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("test:testNumber:view")
	@RequestMapping(value = {"list", ""})
	public String list(TestNumber testNumber, Model model) {
		model.addAttribute("testNumber", testNumber);
		return "modules/test/testNumberList";
	}
	
	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("test:testNumber:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<TestNumber> listData(TestNumber testNumber, HttpServletRequest request, HttpServletResponse response) {
		testNumber.setPage(new Page<>(request, response));
		Page<TestNumber> page = testNumberService.findPage(testNumber);
		return page;
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("test:testNumber:view")
	@RequestMapping(value = "form")
	public String form(TestNumber testNumber, Model model) {
		model.addAttribute("testNumber", testNumber);
		return "modules/test/testNumberForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("test:testNumber:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated TestNumber testNumber) {
		testNumberService.save(testNumber);
		return renderResult(Global.TRUE, text("保存测试编码成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("test:testNumber:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(TestNumber testNumber) {
		testNumberService.delete(testNumber);
		return renderResult(Global.TRUE, text("删除测试编码成功！"));
	}

	/**
	* @Description: 根据登陆账号返回任务清单
	* @param  :
	* @return: java.util.List<com.jeesite.modules.test.entity.TestNumber>
	* @Author: ztf
	* @Date: 2024/4/25 16:21
	*/
	@RequestMapping(value = "findTestNumberByLimit")
	@ResponseBody
	public List<TestNumber> findTestNumberByLimit(){
		String loginCode = EmpUtils.getEmployee().getEmpCode();
		List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
		List<TestNumber> result = testNumberDao.findTestNumberByLimit(testNumbers.size(),testNumbers);
		return result;
	}

	/**
	* @Description: 新建任务
	* @param testNumberName java.lang.String: 任务名字
	* @return: void
	* @Author: ztf
	* @Date: 2024/4/25 16:22
	*/
	@RequestMapping(value = "insertTestNumberInformation")
	@ResponseBody
	public void insertTestNumberInformation(String testNumberName,String department,String departmentsName){
		long timestamp = System.currentTimeMillis();
		String testNUmber = String.valueOf(timestamp);
		testNumberDao.insertTestNumberInfomation(testNUmber,testNumberName,department,departmentsName);
	}

	/**
	* @Description: 根据身份信息获取任务批次
	* @param pidCard java.lang.String:
	* @return: java.util.List<com.jeesite.modules.test.entity.TestNumber>
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/21 16:59
	*/
	@RequestMapping(value = "findTestNumbersByPidCard")
	@ResponseBody
	public List<TestNumber> findTestNumbersByPidCard(String pidCard){
		List<TestNumber> result = testNumberDao.findTestNumbersByPidCard(pidCard);
		return result;
	}

	/**
	* @Description: 根据任务查询执行任务的部别
	* @param testNumber java.lang.String:
	* @return: java.util.List<com.jeesite.modules.sys.entity.Company>
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/22 19:45
	*/
	@RequestMapping(value = "findCompanyByTestNUmber")
	@ResponseBody
	public List<Company> findCompanyByTestNUmber(String testNumber){
		List<Company> result = new ArrayList<>();
		TestNumber cacheTestNumber = new TestNumber();
		cacheTestNumber.setTestNumber(testNumber);
		TestNumber currentTestNumber = testNumberService.get(cacheTestNumber);
		String departments = currentTestNumber.getDepartments();
		if (departments.equals("")||departments==null){
			return result;
		}else {
			String[] parts = departments.split(";");
			List<String> positions = Arrays.asList(parts);
			List<String> companyList = EmpUtils.getChildernCompanyCodes();
			List<String> commonCode = aAndB(positions,companyList);
			for (String position:commonCode) {
				Company company = new Company();
				company.setCompanyCode(position);
				company = companyService.get(company);
				result.add(company);
			}
			return result;
		}
	}

	public List<String> aAndB(List<String> a, List<String> b) {
		Set<String> setB = new HashSet<>(b); // 将列表b转换为HashSet以提高查找效率
		List<String> result = new ArrayList<>();
		for (String companyCode : a) {
			if (setB.contains(companyCode)) { // 仅当setB中不包含a中的元素时添加到结果列表
				result.add(companyCode);
			}
		}
		return result;
	}



	
}