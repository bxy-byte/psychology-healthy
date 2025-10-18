package com.jeesite.modules.subject.web;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jeesite.modules.emotion.entity.EmotionResult;
import com.jeesite.modules.enumpackage.UserIdentity;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.PersonnelManagement;
import com.jeesite.modules.sys.dao.CompanyDao;
import com.jeesite.modules.sys.dao.EmpUserDao;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.entity.EmpUser;
import com.jeesite.modules.sys.entity.Employee;
import com.jeesite.modules.sys.entity.User;
import com.jeesite.modules.sys.service.CompanyService;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.sys.utils.NewDateUtils;
import com.jeesite.modules.sys.utils.UserUtils;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.jeesite.common.config.Global;
import com.jeesite.common.entity.Page;
import com.jeesite.common.web.BaseController;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.subject.service.SubjectInformationService;

/**
 * subject_informationController
 * @author ztf
 * @version 2024-03-04
 */
@Controller
@RequestMapping(value = "${adminPath}/subject/subjectInformation")
public class SubjectInformationController extends BaseController {

	@Autowired
	private SubjectInformationService subjectInformationService;
	@Autowired
	private SubjectInformationDao subjectInformationDao;
	@Autowired
	private NewDateUtils newDateUtils;
	@Autowired
	private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
	@Autowired
	private CompanyService companyService;
	@Autowired
	private EmpUserDao empUserDao;
	@Autowired
	private CompanyDao companyDao;
	/**
	 * 获取数据
	 */
	@ModelAttribute
	public SubjectInformation get(Long sid, boolean isNewRecord) {
		return subjectInformationService.get(sid, isNewRecord);
	}
	
	/**
	 * 查询列表
	 */
	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = {"list", ""})
	public String list(SubjectInformation subjectInformation, Model model) {
		model.addAttribute("subjectInformation", subjectInformation);
		return "modules/subject/subjectInformationList";
	}

	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = "index")
	public String codeIndex(SubjectInformation subjectInformation, Model model) {
		model.addAttribute("subjectInformation", subjectInformation);
		model.addAttribute("ctrlPermi", Global.getConfig("user.adminCtrlPermi", "2"));
		return "modules/subject/subjectInformationIndex";
	}

	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = "number")
	public String number(SubjectInformation subjectInformation, Model model) {
		model.addAttribute("subjectInformation", subjectInformation);
		model.addAttribute("ctrlPermi", Global.getConfig("user.adminCtrlPermi", "2"));
		return "modules/subject/subjectInformationNumber";
	}

	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = "numberList")
	public String numberList(SubjectInformation subjectInformation, Model model) {
		model.addAttribute("subjectInformation", subjectInformation);
		model.addAttribute("ctrlPermi", Global.getConfig("user.adminCtrlPermi", "2"));
		return "modules/subject/subjectInformationNumList";
	}

	/**
	 * 查询列表数据
	 */
	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = "listData")
	@ResponseBody
	public Page<SubjectInformation> listData(SubjectInformation subjectInformation, HttpServletRequest request, HttpServletResponse response) {
		subjectInformation.setPage(new Page<>(request, response));
		Page<SubjectInformation> page = subjectInformationService.findPage(subjectInformation);
		return page;
	}

	/**
	 * 查询列表数据(按部职别分类)
	 */
	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = "listData1")
	@ResponseBody
	public Page<SubjectInformation> listData1(SubjectInformation subjectInformation, HttpServletRequest request, HttpServletResponse response) {
		Integer pageNo = subjectInformation.getPageNo();
		if (pageNo == null) {
			pageNo = 1;
		}
		pageNo = (pageNo - 1) * 20;
		User currentUser = UserUtils.getUser();
		String userCode = currentUser.getUserCode();
		String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
		List<String> departments = new ArrayList<>();
		if (!subjectInformation.getPposition().equals("")) {
			Company company = new Company();
			company.setCompanyCode(subjectInformation.getPposition());
			company = companyService.findList(company).get(0);
			departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
		}
		String name = subjectInformation.getPname();
		String pidcard = subjectInformation.getPidcard();
		String gender = subjectInformation.getPgender();
		boolean flag = departments.size()==0;
		if ((userIdentity.equals(UserIdentity.superAdministrator.getName())) && flag){
			subjectInformation.setPage(new Page<>(request, response));
			Page<SubjectInformation> page = subjectInformationService.findPage(subjectInformation);
			return page;
		}else {
			if (flag){
				if (userIdentity.equals(UserIdentity.superAdministrator.getName())){
					departments = companyDao.findAllCompanyCode();
				} else{
					departments = EmpUtils.getChildrenAndItselfCompanyCodes();
				}
			}
			Integer no = subjectInformationDao.findSubjectInformationNoByLevel(departments,name,pidcard,gender);
			List<SubjectInformation> subjectInformations = subjectInformationDao.findSubjectInformationByLevel(pageNo, departments,name,pidcard,gender);
			Page<SubjectInformation> pages = new Page<>();
			pages.setCount(no);
			pages.setPageNo(pageNo/20+1);
			pages.setList(subjectInformations);
			return pages;
		}
	}

	/**
	 * 查看编辑表单
	 */
	@RequiresPermissions("subject:subjectInformation:view")
	@RequestMapping(value = "form")
	public String form(SubjectInformation subjectInformation, Model model) {
		model.addAttribute("subjectInformation", subjectInformation);
		return "modules/subject/subjectInformationForm";
	}

	/**
	 * 保存数据
	 */
	@RequiresPermissions("subject:subjectInformation:edit")
	@PostMapping(value = "save")
	@ResponseBody
	public String save(@Validated SubjectInformation subjectInformation) {
		subjectInformationService.save(subjectInformation);
		return renderResult(Global.TRUE, text("保存subject_information成功！"));
	}
	
	/**
	 * 删除数据
	 */
	@RequiresPermissions("subject:subjectInformation:edit")
	@RequestMapping(value = "delete")
	@ResponseBody
	public String delete(SubjectInformation subjectInformation) {
		subjectInformationService.delete(subjectInformation);
		return renderResult(Global.TRUE, text("删除subject_information成功！"));
	}

	@RequestMapping(value = "countAllDistinctPidcard")
	@ResponseBody
	public Integer countAllDistinctPidcard(){
		Integer num = subjectInformationDao.countAllDistinctPidcard();
		return num;
	}

	@RequestMapping(value = "findWeekPidcardCount")
	@ResponseBody
	public Integer findWeekPidcardCount(){
		Integer num = subjectInformationDao.findWeekPidcardCount();
		return num;
	}

	@RequestMapping(value = "findNowPidcardCount")
	@ResponseBody
	public Integer findNowPidcardCount(){
		Integer num = subjectInformationDao.findNowPidcardCount();
		return num;
	}

	@RequestMapping(value = "findOneYearInformation")
	@ResponseBody
	public List<List<SubjectInformation>> findOneYearInformation(String nowTime){
		List<List<SubjectInformation>> result = subjectInformationService.findOneYearInformation(nowTime);
		return result;
	}

	/**
	 * 按要求返回回访人数个数
	 * type:  0:返回一天，1:返回一周，2：返回所有
	 * @return
	 */
	@RequestMapping(value = "countDistinctPidcard")
	@ResponseBody
	public Integer countDistinctPidcard(){
		Integer num = subjectInformationDao.countDistinctPidcard();
		return num;
	}

	/**
	 * 批量删除身份信息数据
	 */
	@RequestMapping(value = "deletInfoByPidcardList")
	@ResponseBody
	public void deletInfoByPidcardList(List<String> pidcard){
		subjectInformationService.deletInfoByPidcardList(pidcard);
	}

	/**
	* @Description: 按月份和心理状态返回人员名单
	* @param date java.lang.String:时间参数，格式为“2024-04-10”
	 * @param psychologyStatus java.lang.String: 心理状态
	* @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
	* @Author: ztf
	* @Date: 2024/4/12 11:34
	*/
	@RequestMapping(value = "findInfoByMonthAndPsychologyStatus")
	@ResponseBody
	public List<SubjectInformation> findInfoByMonthAndPsychologyStatus(String date,String psychologyStatus){
		// 根据所给时间，获取当月第一天日期
		String startDate = newDateUtils.getFirstDayOfMonth(date);
		// 根据所给时间，获取下月第一天日期
		String endDate = newDateUtils.getNextMonthFirstDay(date);
		List<SubjectInformation> resultList = subjectInformationDao.findInfoBytRangTimeAndStatus(startDate,endDate,psychologyStatus);
		return resultList;
	}

	/**
	 * 按天和跟踪预警状态返回人员名单
	 */
	@RequestMapping(value = "findInfoByDayAndAlarmStatus")
	@ResponseBody
	public List<SubjectInformation> findInfoByDayAndAlarmStatus(String date,String alarmStatus){
		String endDate = newDateUtils.getNextDay(date);
		List<SubjectInformation> resultList = subjectInformationDao.findInfoBytRangTimeAndAlarmStatus(date,endDate,alarmStatus);
		return resultList;
	}

	/**
	 * 按心理状态在一定周期内查找身份证，再查找对应性别
	 */
	@RequestMapping(value = "findGenderByPidcard")
	@ResponseBody
	public List<SubjectInformation> findGenderByPidcard(Integer pStatus, String startTime, String endTime, String pGender) {
		List<SubjectInformation> result = subjectInformationService.findGenderByPidcard(pStatus, startTime, endTime, pGender);
		return result;
	}

	/**
	 * 按心理状态在一定周期内查找身份证，再查找对应年龄
	 */
	@RequestMapping(value = "findPageByPidCard")
	@ResponseBody
	public List<SubjectInformation> findPageByPidCard(Integer pStatus, String startTime, String endTime, Integer page){
		List<SubjectInformation> result = subjectInformationService.findPageByPidCard(pStatus, startTime, endTime, page);
		return result;
	}

	/**
	* @Description: 根据身份信息请求个体建模
	* @param pidcard java.lang.String: 身份信息
	* @return: java.lang.Integer
	* @Author: ztf
	* @Date: 2024/4/12 11:40
	*/
	@RequestMapping(value = "requestIndividualModeling")
	@ResponseBody
	public Integer requestIndividualModeling(String pidcard) {
		Integer flag =  subjectInformationService.requestIndividualModeling(pidcard);
		return flag;
	}

	/**
	* @Description: 根据部门进行全体建模
	* @param company java.lang.String: 部职别
	* @return: java.lang.Integer
	* @Author: ztf
	* @Update:
	* @Date: 2024/5/30 10:34
	*/
	@RequestMapping(value = "requestAllModeling")
	@ResponseBody
	public void requestAllModeling(Company company){
		if (company.getCompanyCode().equals("")){
			company.setCompanyCode("null");
		}
		List<String> departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
		if (!departments.isEmpty()){
			List<String> modelingList = subjectInformationDao.findModelingListByDepartments(departments);
			for (String pidCard:modelingList) {
				String result = subjectInformationService.selectModelingStatus(pidCard);
				if ("1".equals(result)){
					return;
				}
				subjectInformationService.requestIndividualModeling(pidCard);


			}
		}
	}

	/**
	 * @Description:查找数据库是否有对应人员
	 * @param pidCard java.lang.String:
	 * @return: java.lang.String
	 * @Author: 鄢文杰
	 * @Date: 2024/8/17 9:43
	 **/
	@RequestMapping(value = "judgePerson")
	@ResponseBody
	public String judgePerson(String pidCard){
		int number = subjectInformationDao.judgePerson(pidCard);
		String result = null;
		if (number==0){
			result ="false";
		}else {
			result = "true";
		}
		return result;
	}
	/**
	* @Description: 个人界面，更新回访记录（标注内容）
	* @param pidCard java.lang.String:
	 * @param annotation java.lang.String:
	 * @param annotationType java.lang.Integer:
	* @return: void
	* @Author: ztf
	* @Date: 2024/4/12 10:37
	*/
	@RequestMapping(value = "updateAnnotationInfo")
	@ResponseBody
	public void updateAnnotationInfo(String pidCard, String annotation, Integer annotationType){
		subjectInformationService.updateAnnotationInfo(pidCard, annotation, annotationType);
	}

	/**
	 * 展示人员详细名单
	 * @return
	 */
	@RequestMapping(value = "showSubjectInfoList")
	@ResponseBody
	public List<SubjectInformation> showSubjectInfoList(){
		List<SubjectInformation> result = subjectInformationDao.showSubjectInfoList();
		return result;
	}

	/**
	 * 人员管理界面
	 *
	 * @return
	 */
	@RequestMapping(value = "findPersonInformation")
	@ResponseBody
	public List<PersonnelManagement> findPersonInformation(String pidcard) {
		List<PersonnelManagement> result = subjectInformationService.findPersonInformation(pidcard);
		return result;
	}

	/**
	 * 人员管理界面，个人信息
	 */
	@RequestMapping(value = "findPerson")
	@ResponseBody
	public List<SubjectInformation> findPerson(String pidcard) {
		List<SubjectInformation> result = subjectInformationService.findPerson(pidcard);
		return result;
	}

	/**
	 * @Description: 按类型返回测试人员名单，检测人数
	 * @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
	 * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
	 * @Author: ztf
	 * @Date: 2024/4/12 11:38
	 */
	@RequestMapping(value = "findInfomByType")
	@ResponseBody
	public List<EmotionSubject> findInfomByType(@RequestParam("type") Integer type,
												@RequestParam("gender") String gender,
												@RequestParam("startTime") String startTime,
												@RequestParam("endTime") String endTime,
												@RequestParam("startAge") String startAge,
												@RequestParam("endAge") String endAge,
												Company company,
												@RequestParam("testNumbers") List<String> testNumbers){
		List<EmotionSubject> result = subjectInformationService.findInfomByType(type,gender, startTime, endTime, startAge, endAge, company, testNumbers);
		return result;
	}

	/**
	 * @Description: 按类型返回测试人员名单，检测人数个数
	 * @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
	 * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
	 * @Author: ztf
	 * @Date: 2024/4/12 11:38
	 */
	@RequestMapping(value = "findInfoNumberByType")
	@ResponseBody
	public Integer findInfoNumberByType(@RequestParam("type") Integer type,
										@RequestParam("gender") String gender,
										@RequestParam("startTime") String startTime,
										@RequestParam("endTime") String endTime,
										@RequestParam("startAge") String startAge,
										@RequestParam("endAge") String endAge,
										Company company,
										@RequestParam("testNumbers") List<String> testNumbers){
		Integer num = subjectInformationService.findInfoNumberByType(type,gender, startTime, endTime, startAge, endAge, company, testNumbers);
		return num;
	}


	/**
	 * @Description: 按类型返回测试人员名单，检测次数
	 * @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
	 * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
	 * @Author: ztf
	 * @Date: 2024/4/12 11:38
	 */
	@RequestMapping(value = "findDetailedListOfDetectionTimesByType")
	@ResponseBody
	public List<EmotionSubject> findDetailedListOfDetectionTimesByType(@RequestParam("type") Integer type,
																	   @RequestParam("gender") String gender,
																	   @RequestParam("startTime") String startTime,
																	   @RequestParam("endTime") String endTime,
																	   @RequestParam("startAge") String startAge,
																	   @RequestParam("endAge") String endAge,
																	   Company company,
																	   @RequestParam("testNumbers") List<String> testNumbers){
		List<EmotionSubject> result = subjectInformationService.findDetailedListOfDetectionTimesByType(type,gender,startAge,endAge,company,testNumbers,startTime,endTime);
		return result;
	}



	/**
	 * @Description: 按类型返回测试人员数量，回访人数
	 * @param type java.lang.Integer:
	 * @return: java.lang.Integer0:返回一天，1:返回一周，2：返回所有
	 * @Author: 鄢文杰
	 * @Update: ztf
	 * @Date: 2024/4/27 22:20
	 */
	@RequestMapping(value = "findAnnotationByType")
	@ResponseBody
	public Integer findAnnotationByType(Integer type,Integer time) {
		Integer num = subjectInformationService.findAnnotationByType(type,time);
		return num;
	}

	/**
	* @Description: 按类型返回测试人员详细信息，回访人数
	* @param type java.lang.Integer:
	* @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
	* @Author: ztf
	* @Update:
	* @Date: 2024/4/28 9:28
	*/
	@RequestMapping(value = "findDetailedPersonnelListByType")
	@ResponseBody
	public List<SubjectInformation> findDetailedPersonnelListByType(Integer type){
		List<SubjectInformation> result = subjectInformationService.findDetailedPersonnelListByType(type);
		return result;
	}

	/**
	* @Description: 按类型返回测试人员数量，建模人数
	* @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
	* @return: java.lang.Integer
	* @Author: 鄢文杰
	* @Date: 2024/4/13 20:56
	*/
	@RequestMapping(value = "findModelingByType")
	@ResponseBody
	public Integer findModelingByType(Integer type,Integer time) {
		Integer num = subjectInformationService.findModelingByType(type,time);
		return num;
	}

	/**
	 * @Description: 按类型返回测试人员详细信息，建模人数
	 * @param type java.lang.Integer:
	 * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
	 * @Author: ztf
	 * @Update:
	 * @Date: 2024/4/28 9:28
	 */
	@RequestMapping(value = "findDetailedPersonnelListByTypeAboutModeling")
	@ResponseBody
	public List<SubjectInformation> findDetailedPersonnelListByTypeAboutModeling(Integer type){
		List<SubjectInformation> result = subjectInformationService.findDetailedPersonnelListByTypeAboutModeling(type);
		return result;
	}
	/**
	 * @Description:删除任务管理树结构任务批次
	 * @param
	 * @return: java.lang.String
	 * @Author: 鄢文杰
	 * @Date: 2024/8/17 9:43
	 **/
	@RequestMapping(value = "deleteByTestNumber")
	@ResponseBody
	public void deleteByTestNumber(String testNumber) {
		subjectInformationDao.deleteByTestNumber(testNumber);
	}

	/**
	 * @Description: 查询部门下是否有人员信息
	 * @param company com.jeesite.modules.sys.entity.Company:
	 * @return: java.lang.String
	 * @Author: 鄢文杰
	 * @Date: 2024/8/17 10:19
	 **/
	@RequestMapping(value = "findPersonOfPosition")
	@ResponseBody
	public String findPersonOfPosition(Company company){
		List<String> positions = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
		String number = subjectInformationDao.findPersonOfPosition(positions);
		return number;
	}
	/**
	 * @Description: 判断登录账号是不是大屏显示
	 * @param
	 * @return: java.lang.String
	 * @Author: 鄢文杰
	 * @Date: 2024/8/17 10:19
	 **/
	@RequestMapping(value = "daping")
	@ResponseBody
	 public String daping() {
		 Employee employee = new Employee();
		 employee = EmpUtils.getEmployee();
		 return employee.getEmpName();
	 }
}