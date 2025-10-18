package com.jeesite.modules.emotion.web;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jeesite.modules.emotion.dao.EmotionResultDao;
import com.jeesite.modules.emotion.entity.*;
import com.jeesite.modules.enumpackage.UserIdentity;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.entity.User;
import com.jeesite.modules.sys.utils.EmpUtils;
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
import com.jeesite.modules.emotion.service.EmotionResultService;

/**
 * emotion_resultController
 *
 * @author ztf
 * @version 2024-02-28
 */
@Controller
@RequestMapping(value = "${adminPath}/emotion/emotionResult")
public class EmotionResultController extends BaseController {

    @Autowired
    private EmotionResultService emotionResultService;
    @Autowired
    private EmotionResultDao emotionResultDao;
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;

    /**
     * 获取数据
     */
    @ModelAttribute
    public EmotionResult get(Long mid, boolean isNewRecord) {
        return emotionResultService.get(mid, isNewRecord);
    }

    /**
     * 查询列表
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = {"list", ""})
    public String list(EmotionResult emotionResult, Model model) {
        model.addAttribute("emotionResult", emotionResult);
        return "modules/emotion/emotionResultList";
    }

    /**
     * 查询列表数据
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "listData")
    @ResponseBody
    public Page<EmotionResult> listData(EmotionResult emotionResult, HttpServletRequest request, HttpServletResponse response) {
        emotionResult.setPage(new Page<>(request, response));
        Page<EmotionResult> page = emotionResultService.findPage(emotionResult);
        return page;
    }

    /**
     * 查看编辑表单
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "form")
    public String form(EmotionResult emotionResult, Model model) {
        model.addAttribute("emotionResult", emotionResult);
        return "modules/emotion/emotionResultForm";
    }

    /**
     * 保存数据
     */
    @RequiresPermissions("emotion:emotionResult:edit")
    @PostMapping(value = "save")
    @ResponseBody
    public String save(@Validated EmotionResult emotionResult) {
        emotionResultService.save(emotionResult);
        return renderResult(Global.TRUE, text("保存emotion_result成功！"));
    }

    /**
     * 删除数据
     */
    @RequiresPermissions("emotion:emotionResult:edit")
    @RequestMapping(value = "delete")
    @ResponseBody
    public String delete(EmotionResult emotionResult) {
        emotionResultService.delete(emotionResult);
        return renderResult(Global.TRUE, text("删除emotion_result成功！"));
    }

    /**
     * 数据分析
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "dataAnalysis")
    public String dataAnalysis(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/dataAnalysis";
    }

    /**
     * 数据分析data_box1
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "data_box1_headcount")
    public String data_box1_headcount(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/data_box1_headcount";
    }

    /**
     * 数据分析data_box2
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "data_box2_totalTimes")
    public String data_box2_totalTimes(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/data_box2_totalTimes";
    }

    /**
     * 数据分析data_box3 yzz
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "data_box3_headcount_today")
    public String data_box3_headcount_today(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/data_box3_headcount_today";
    }

    /**
     * 数据分析data_box4 yzz
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "data_box4_totalTimes_today")
    public String data_box4_totalTimes_today(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/data_box4_totalTimes_today";
    }

    /**
     * 数据分析data_box5 yzz
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "data_box5_ineffectiveVideo")
    public String data_box5_ineffectiveVideo(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/data_box5_ineffectiveVideo";
    }

    /**
     * 数据分析 myChart1_1
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart1_1")
    public String myChart1_1(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart1_1";
    }

    /**
     * 数据分析 myChart1_2
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart1_2")
    public String myChart1_2(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart1_2";
    }

    /**
     * 数据分析 myChart1_3 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart1_3")
    public String myChart1_3(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart1_3";
    }

    /**
     * 数据分析 myChart1_4 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart1_4")
    public String myChart1_4(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart1_4";
    }

    /**
     * 数据分析 myChart1_5 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart1_5")
    public String myChart1_5(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart1_5";
    }

    /**
     * 数据分析 myChart2_1 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart2_1")
    public String myChart2_1(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart2_1";
    }

    /**
     * 数据分析 myChart2_2 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart2_2")
    public String myChart2_2(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart2_2";
    }

    /**
     * 数据分析 myChart2_3 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart2_3")
    public String myChart2_3(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart2_3";
    }

    /**
     * 数据分析 myChart2_4 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart2_4")
    public String myChart2_4(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart2_4";
    }

    /**
     * 数据分析 myChart2_5 yzz
     */

    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "myChart2_5")
    public String myChart2_5(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/myChart2_5";
    }

    /**
     * 信息采集
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "informationCapture")
    public String informationCapture(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/informationCapture";
    }

    /**
     * 视频采集
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "videoStorage")
    public String videoStorage(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/videoStorage";
    }

    /**
     * test
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "test")
    public String test(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/test";
    }

    /**
     * 返回关注人员列表
     *
     * @return
     */
    @RequestMapping(value = "findFollowedInformation")
    @ResponseBody
    public List<EmotionSubject> findFollowedInformation() {
        List<EmotionSubject> concern = emotionResultService.findFollowedInformation(2);
        return concern;

    }


    /**
     * 返回十二个月的数据
     *
     * @return
     */
    @RequestMapping(value = "findTwelveTestingInformation")
    @ResponseBody
    public List<StatisticalData> findTwelveTestingInformation(Integer time) {
        List<StatisticalData> result = emotionResultService.findTwelveTestingInformation(time);
        return result;
    }

    @RequestMapping(value = "deleteSubjectInformation")
    public String deleteSubjectInformation(@RequestParam("pidcards") List<String> pidcards) {
        for (String pidcard:pidcards) {
            emotionResultService.deleteByPidcardAndSid(pidcard);
        }
        return renderResult(Global.TRUE, text("删除人员信息成功！"));
    }

    /**
     * 查看视频页面checkVideoForm.html  ljh
     */
    @RequiresPermissions("emotion:emotionResult:view")
    @RequestMapping(value = "checkVideoForm")
    public String checkVideoForm(HttpServletRequest request, HttpServletResponse response, Model model) {
        return "modules/emotion/checkVideoForm";
    }

    /**
     * 返回总次数
     *
     * @return
     */
    @RequestMapping(value = "findAllMidCount")
    @ResponseBody
    public Integer findAllMidCount(Integer time) {
        Integer num = emotionResultService.findAllMidCount(time);
        return num;
    }

    /**
     * 返回一周次数
     *
     * @return
     */
    @RequestMapping(value = "findWeekMidCount")
    @ResponseBody
    public Integer findWeekMidCount() {
        Integer num = emotionResultService.findWeekMidCount();
        return num;
    }

    /**
     * 返回一日检测次数
     *
     * @return
     */
    @RequestMapping(value = "findDayMidCount")
    @ResponseBody
    public Integer findDayMidCount() {
        Integer num = emotionResultService.findDayMidCount();
        return num;
    }

    /**
     * 返回总人数
     *
     * @return
     */
    @RequestMapping(value = "findAllPeopleCount")
    @ResponseBody
    public Integer findAllPeopleCount(Integer time) {
        Integer num = emotionResultService.findAllPeopleCount(time);
        return num;
    }

    /**
     * 返回一周人数
     *
     * @return
     */
    @RequestMapping(value = "findWeekPeopleCount")
    @ResponseBody
    public Integer findWeekPeopleCount() {
        Integer num = emotionResultService.findWeekPeopleCount();
        return num;
    }

    /**
     * 返回一日检测人数
     *
     * @return
     */
    @RequestMapping(value = "findDayPeopleCount")
    @ResponseBody
    public Integer findDayPeopleCount() {
        Integer num = emotionResultService.findDayPeopleCount();
        return num;
    }

    /**
     * @param gender      java.lang.String:性别
     * @param startTime   java.lang.String:开始时间
     * @param endTime     java.lang.String:结束时间
     * @param startAge    java.lang.String:开始年龄
     * @param endAge      java.lang.String:结束年龄
     * @param company     com.jeesite.modules.sys.entity.Company:部职别
     * @param testNumbers java.util.List<java.lang.String>: 测试任务
     * @Description: 根据心理指数等级返回测试人员数量
     * @return: java.util.List<java.lang.Integer>
     * @Author: ztf
     * @Update: ztf
     * @Date: 2024/4/27 19:50
     */
    @RequestMapping(value = "findEmotionResultNumberByLevel")
    @ResponseBody
    public List<Integer> findEmotionResultNumberByLevel(@RequestParam("gender") String gender,
                                                        @RequestParam("startTime") String startTime,
                                                        @RequestParam("endTime") String endTime,
                                                        @RequestParam("startAge") String startAge,
                                                        @RequestParam("endAge") String endAge,
                                                        Company company,
                                                        @RequestParam("testNumbers") List<String> testNumbers) {
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i < 6; i++) {
            String level = String.valueOf(i);
            Integer num = emotionResultService.findEmotionResultNumberByLevel(level, gender, startTime, endTime, startAge, endAge, company, testNumbers);
            result.add(num);
        }
        return result;
    }

    /**
     * @param gender      java.lang.String: 性别
     * @param startTime   java.lang.String: 开始时间
     * @param endTime     java.lang.String: 结束时间
     * @param startAge    java.lang.String: 开始年龄
     * @param endAge      java.lang.String: 截止年龄
     * @param company     com.jeesite.modules.sys.entity.Company: 部职别
     * @param testNumbers java.util.List<java.lang.String>: 任务批次
     * @Description: 数据分析：返回跟踪预警指数等级人数
     * @return: java.util.List<java.lang.Integer>
     * @Author: 鄢文杰
     * @Update: 杜浩翔
     * @Date: 2024/4/29 22:29
     */
    @RequestMapping(value = "findNumberOfPeopleByTracking")
    @ResponseBody
    public List<Integer> findNumberOfPeopleByTracking(@RequestParam("gender") String gender,
                                                      @RequestParam("startTime") String startTime,
                                                      @RequestParam("endTime") String endTime,
                                                      @RequestParam("startAge") String startAge,
                                                      @RequestParam("endAge") String endAge,
                                                      Company company,
                                                      @RequestParam("testNumbers") List<String> testNumbers) {
        List<Integer> resultList = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            String scoreLevel = String.valueOf(i);
            Integer result = emotionResultService.findNumberOfPeopleByTracking(scoreLevel, gender, startTime, endTime, startAge, endAge, company, testNumbers);
            resultList.add(result);
        }
        return resultList;
    }

    /**
     * @param scoreLevel  java.lang.String:心理状态等级
     * @param gender      java.lang.String:性别
     * @param startTime   java.lang.String:开始时间
     * @param endTime     java.lang.String:结束时间
     * @param startAge    java.lang.String:开始年龄
     * @param endAge      java.lang.String:结束年龄
     * @param company     com.jeesite.modules.sys.entity.Company:部职别
     * @param testNumbers java.util.List<java.lang.String>:任务批次
     * @Description: 根据心理状态等级返回详细信息
     * @return: java.util.List<com.jeesite.modules.subject.entity.EmotionSubject>
     * @Author: 鄢文杰
     * @Update: 杜浩翔
     * @Date: 2024/4/29 22:51
     */
    @RequestMapping(value = "findDataByPsychology")
    @ResponseBody
    public List<EmotionSubject> findDataByPsychology(@RequestParam("scoreLevel") String scoreLevel,
                                                     @RequestParam("gender") String gender,
                                                     @RequestParam("startTime") String startTime,
                                                     @RequestParam("endTime") String endTime,
                                                     @RequestParam("startAge") String startAge,
                                                     @RequestParam("endAge") String endAge,
                                                     Company company,
                                                     @RequestParam("testNumbers") List<String> testNumbers) {
        List<EmotionSubject> result = emotionResultService.findDataByPsychology(scoreLevel, gender, startTime, endTime, startAge, endAge, company, testNumbers);
        return result;
    }

    /**
     * 人员管理界面个人信息详细信息
     *
     * @return
     */
    @RequestMapping(value = "findPerson")
    @ResponseBody
    public List<EmotionResult> findPerson(String startDate, String endDate, String pidcard, String testNumber) {
        List<EmotionResult> result = emotionResultService.findPerson(startDate, endDate, pidcard, testNumber);
        return result;
    }

    /**
     * 人员管理界面详细:统计信息，计算跟踪预警指数对应数量并返回
     *
     * @param pidcard
     * @return
     */
    @RequestMapping(value = "findTrackingByPidcard")
    @ResponseBody
    public List<Double> findTrackingByPidcard(String pidcard) {
        List<Double> result = emotionResultService.findTrackingByPidcard(pidcard);
        return result;
    }

    /**
     * 人员管理界面详细:根据身份证对心理测评值按时间排序,返回最近测评值,根据身份证判定心理状态是否正常
     *
     * @param pidcard
     * @return
     */
    @RequestMapping(value = "findMentalStateByPidcard")
    @ResponseBody
    public List<EmotionResult> findMentalStateByPidcard(String pidcard) {
        List<EmotionResult> result = emotionResultService.findMentalStateByPidcard(pidcard);
        if(result.size()==0){
            EmotionResult emotionResult = new EmotionResult();
            result.add(emotionResult);
        }
        return result;
    }

    /**
     * 人员管理界面详细:根据身份证返回个体建模范围
     *
     * @return
     */
    @RequestMapping(value = "findIndividualRangeByPidcard")
    @ResponseBody
    public List<SubjectInformation> findIndividualRangeByPidcard(String pidcard) {
        List<SubjectInformation> result = emotionResultService.findIndividualRangeByPidcard(pidcard);
        return result;
    }

    /**
     * 大屏显示：15天跟踪预警统计
     *
     * @return
     */
    @RequestMapping(value = "countFifteenDaysTracking")
    @ResponseBody
    public List<CountTracking> countFifteenDaysTracking() {
        List<CountTracking> result = emotionResultService.countFifteenDaysTracking();
        return result;
    }

    /**
     * 大屏显示：测试次数统计
     *
     * @return
     */
    @RequestMapping(value = "countTestNumber")
    @ResponseBody
    public Map<Integer, Integer> countTestNumber(Integer time) {
        return emotionResultService.countTestNumber(time);
    }

    /**
     * 按照八个状态指标返回各状态的正常关注一般个数
     */
    @RequestMapping(value = "findEmotionResultByEightIndicators")
    @ResponseBody
    public EightIndicators findEmotionResultByEightIndicators(Integer time) {
        EightIndicators result = emotionResultService.findEmotionResultByEightIndicators(time);
        return result;
    }


    /**
     * 大屏显示：部门统计
     */
    @RequestMapping(value = "countPosition")
    @ResponseBody
    public List<PositionCount> countPosition(Integer time) {
        List<PositionCount> result = emotionResultService.countPosition(time);
        return result;
    }

    /**
     * @Description: 个人详情界面，获取指标说明
     * @return:
     * @Author: ztf
     * @Date: 2024/4/13 15:23
     */
    @RequestMapping(value = "obtainIndicatorDescription")
    @ResponseBody
    public String obtainIndicatorDescription() {
        String indicator = "综合心理指标正常\n" + "跟踪指数稍高，近期心理状态较常规状态波动较大，建议关注";
        return indicator;
    }

    /**
     * @Description: 大屏显示：年龄预警柱状统计图
     * @return: java.util.List<com.jeesite.modules.emotion.entity.PsychologyStatus>
     * @Author: 史芷境
     * @Update: 史芷境
     * @Date: 2024-04-28 16:43
     **/
    @ResponseBody
    @RequestMapping("getPsychologyGroupByAge")
    public List<PsychologyStatus> getPsychologyGroupByAge(Integer time) {
        return emotionResultService.getPsychologyGroupByAge(time);
    }
    /**
     * @Description: 大屏显示：任务统计
     * @return: java.util.List<com.jeesite.modules.emotion.entity.PsychologyStatus>
     * @Author:
     * @Update:
     * @Date: 2024-04-28 16:43
     **/
    @ResponseBody
    @RequestMapping("countTest")
    public List<TestCount> countTest(Integer time) {
        return emotionResultService.countTest(time);
    }
    /**
     * 大屏显示：综合指数统计图
     *
     * @author szj
     * @oversion 2024-4-1
     */
    @ResponseBody
    @GetMapping("countTracking")
    public ZHTracking countTracking() {
        ZHTracking result = emotionResultService.getCountTracking();
        return result;
    }

    /**
     * 大屏显示：心理状态指数统计图
     *
     * @author szj
     * @oversion 2024-4-1
     */
    @ResponseBody
    @GetMapping("countNumberByPsychology")
    public List<PsychologyStatus> countNumberByPsychology() {
        List<PsychologyStatus> result = emotionResultService.countNumberByPsychology();
        return result;
    }


    /**
     * @Description: 性别预警
     * @return:
     * @Author: 鄢文杰
     * @Update: 史芷境
     * @Date: 2024-04-28 16:45
     **/
    @RequestMapping(value = "countNumberByGenderAndPsychology")
    @ResponseBody
    public List<GenderWarning> countNumberByGenderAndPsychology() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<GenderWarning> result = new ArrayList<>();
        List<String> departments = new ArrayList<>();
        // 根据条件确定 type 和其他参数的值
        if (level == null) {
            level = 0;
        }
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            departments = EmpUtils.getChildernCompanyCodes();
            result = emotionResultDao.countNumberByGenderAndPsychology(UserIdentity.part.getName(), testNumbers.size(), testNumbers, departments);
        } else {
            result = emotionResultDao.countNumberByGenderAndPsychology(UserIdentity.all.getName(), testNumbers.size(), testNumbers, departments);
        }
        // 调用 DAO 层的方法，并根据 level 和其他参数传递参数
        return result;
    }

    /**
	 * @Description: 数据分析页面：根据建模跟踪等级返回相应人员详细名单
     * @param scoreLevel java.lang.String:
     * @param gender     java.lang.String:
     * @param startTime  java.lang.String:
     * @param endTime    java.lang.String:
     * @param startAge   java.lang.String:
     * @param endAge     java.lang.String:
     * @return: java.util.List<com.jeesite.modules.subject.entity.EmotionSubject>
     * @Author: 杜浩翔
     * @Date: 2024/4/15 16:55
     */
    @RequestMapping(value = "getInformationBasedOnTrackingLevel")
    @ResponseBody
    public List<EmotionSubject> getInformationBasedOnTrackingLevel(@RequestParam("scoreLevel") String scoreLevel,
                                                                   @RequestParam("gender") String gender,
                                                                   @RequestParam("startTime") String startTime,
                                                                   @RequestParam("endTime") String endTime,
                                                                   @RequestParam("startAge") String startAge,
                                                                   @RequestParam("endAge") String endAge,
                                                                   Company company,
                                                                   @RequestParam("testNumbers") List<String> testNumbers) {
        List<EmotionSubject> result = emotionResultService.getInformationBasedOnTrackingLevel(scoreLevel, gender, startTime, endTime, startAge, endAge, company, testNumbers);
        return result;
    }

    @RequestMapping(value = "findCompanyList")
    @ResponseBody
    public List<String> findCompanyList() {
        List<String> departments = EmpUtils.getChildrenAndItselfCompanyCodes();
        return departments;
    }



    /**
     * @Description: 数据分析页面总次数
     * @param
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/25 17:11
     **/
    @RequestMapping(value = "findAllCount")
    @ResponseBody
        public Integer findAllCount(@RequestParam("type") Integer type,
                                @RequestParam("gender") String gender,
                                @RequestParam("startTime") String startTime,
                                @RequestParam("endTime") String endTime,
                                @RequestParam("startAge") String startAge,
                                @RequestParam("endAge") String endAge,
                                Company company,
                                @RequestParam("testNumbers") List<String> testNumbers) {
        Integer result = emotionResultService.findAllCount(type,gender, startTime, endTime, startAge, endAge, company, testNumbers);
        return result;
    }


    /**
     * @Description:人员管理删除树结构
     * @param company com.jeesite.modules.sys.entity.Company:
     * @return: void
     * @Author: 鄢文杰
     * @Date: 2024/8/9 9:15
     **/
    @RequestMapping(value = "deleteByCompanyCode")
    @ResponseBody
    public void deleteByCompanyCode(Company company) {
        List<String> positions = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
//        获取需要删除的部门父级
        String parentCode = emotionResultDao.findParentDepartmentCode(company.getCompanyCode());
// 遍历公司代码列表，逐一删除对应的记录
        for (String companyCode : positions) {
// 调用删除方法
            emotionResultDao.deleteByCompanyCode(companyCode);

        }

//        获取表里有几条数据，如果一条则把level1设置为最末级
          Integer flag = emotionResultDao.findCompanyNmber();

        if (flag == 1) {
            emotionResultDao.upLeaf();
        }
//        获取当前部门父级所管理的下级部门数量
        Integer num = emotionResultDao.findChildDepartmentNumber(parentCode);
//        如果删除之后父级部门管理的下级部门数量为0则把上级部门设置为最末级
        if (num ==0) {
            emotionResultDao.upLeaf2(parentCode);
        }
    }


}