package com.jeesite.modules.emotion.service;

import java.text.SimpleDateFormat;
import java.util.*;

import com.jeesite.modules.emotion.entity.*;
import com.jeesite.modules.enumpackage.UserIdentity;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.sys.dao.CompanyDao;
import com.jeesite.modules.sys.dao.EmpUserDao;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.entity.User;
import com.jeesite.modules.sys.service.CompanyService;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.sys.utils.NewDateUtils;
import com.jeesite.modules.sys.utils.UserUtils;
import com.jeesite.modules.test.dao.TestNumberDao;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.emotion.dao.EmotionResultDao;

/**
 * emotion_resultService
 *
 * @author ztf
 * @version 2024-02-28
 */
@Service
public class EmotionResultService extends CrudService<EmotionResultDao, EmotionResult> {
    @Autowired
    private EmotionResultDao emotionResultDao;
    @Autowired
    private NewDateUtils newDateUtils;
    @Autowired
    private CompanyService companyService;
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
    @Autowired
    private EmpUserDao empUserDao;
    @Autowired
    private CompanyDao companyDao;
    @Autowired
    private TestNumberDao testNumberDao;

    /**
     * 获取单条数据
     *
     * @param emotionResult
     * @return
     */
    @Override
    public EmotionResult get(EmotionResult emotionResult) {
        return super.get(emotionResult);
    }

    /**
     * 查询分页数据
     *
     * @param emotionResult 查询条件
     * @param emotionResult page 分页对象
     * @return
     */
    @Override
    public Page<EmotionResult> findPage(EmotionResult emotionResult) {
        return super.findPage(emotionResult);
    }

    /**
     * 查询列表数据
     *
     * @param emotionResult
     * @return
     */
    @Override
    public List<EmotionResult> findList(EmotionResult emotionResult) {
        return super.findList(emotionResult);
    }

    /**
     * 保存数据（插入或更新）
     *
     * @param emotionResult
     */
    @Override
    @Transactional
    public void save(EmotionResult emotionResult) {
        super.save(emotionResult);
    }

    /**
     * 更新状态
     *
     * @param emotionResult
     */
    @Override
    @Transactional
    public void updateStatus(EmotionResult emotionResult) {
        super.updateStatus(emotionResult);
    }

    /**
     * 删除数据
     *
     * @param emotionResult
     */
    @Override
    @Transactional
    public void delete(EmotionResult emotionResult) {
        super.delete(emotionResult);
    }


    public void deleteByPidcardAndSid(String pidcard) {
        // 删除pidcard对应的行
        emotionResultDao.deleteSubjectByPidcard(pidcard);
        emotionResultDao.deleteEmotionResultByPidcard(pidcard);
        emotionResultDao.deleteEmotionVideoByPidcard(pidcard);
    }

    public List<EmotionSubject> findFollowedInformation(Integer status) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<String> departments = new ArrayList<>();
        List<EmotionSubject> results = new ArrayList<>();
        List<String> testNumbers = new ArrayList<>();
        if (level == null) {
            level = 0;
        }
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            departments = EmpUtils.getChildernCompanyCodes();
            results = emotionResultDao.findFollowedPersonnelInformation(status, UserIdentity.part.getName(), departments, testNumbers.size(), testNumbers);
        } else {
            results = emotionResultDao.findFollowedPersonnelInformation(status, UserIdentity.all.getName(), departments, testNumbers.size(), testNumbers);
        }
        return results;
    }



    //2024-12-04
    public Integer findAllMidCount(Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
//        Integer level = null;
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        if (level == null) {
            level = 0;
        }
        Integer num = 0;
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        // 根据账号判断是否具有任务权限，若有，则size不为0
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            num = emotionResultDao.findAllMidCountByDepartment(departments, testNumbers.size(), testNumbers, endDate, currentDate);
        } else {
            num = emotionResultDao.findAllMidCount(testNumbers.size(), testNumbers, endDate, currentDate);
        }
        return num;
    }

    public Integer findWeekMidCount() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        Integer num = 0;
        if (level == null) {
            level = 0;
        }
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        // 根据账号判断是否具有任务权限，若有，则size不为0
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            num = emotionResultDao.findWeekMidCountByDepartment(departments, testNumbers.size(), testNumbers);
        } else {
            num = emotionResultDao.findWeekMidCount(testNumbers.size(), testNumbers);
        }
        return num;
    }

    public Integer findDayMidCount() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        if (level == null) {
            level = 0;
        }
        Integer num = 0;
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        // 根据账号判断是否具有任务权限，若有，则size不为0
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            num = emotionResultDao.findDayMidCountByDepartment(departments, testNumbers.size(), testNumbers);
        } else {
            num = emotionResultDao.findDayMidCount(testNumbers.size(), testNumbers);
        }
        return num;
    }


    //大屏总人数
    //2024-12-04
    public Integer findAllPeopleCount(Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<String> departments = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        if (level == null) {
            level = 0;
        }
        Integer num = 0;
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        // 根据账号判断是否具有任务权限，若有，则size不为0
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            departments = EmpUtils.getChildernCompanyCodes();
            num = emotionResultDao.findAllPeopleCountByDepartment(UserIdentity.part.getName(), departments, testNumbers.size(), testNumbers, endDate, currentDate);
        } else {
//            num = emotionResultDao.findAllPeopleCount(testNumbers.size(), testNumbers, endDate, currentDate);
            num = emotionResultDao.findAllPeopleCountByDepartment(UserIdentity.all.getName(), departments, testNumbers.size(), testNumbers, endDate, currentDate);

        }
        return num;
    }



    public Integer findWeekPeopleCount() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        if (level == null) {
            level = 0;
        }
        Integer num = 0;
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        // 根据账号判断是否具有任务权限，若有，则size不为0
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            num = emotionResultDao.findWeekPeopleCountByDepartment(departments, testNumbers.size(), testNumbers);
        } else {
            num = emotionResultDao.findWeekPeopleCount(testNumbers.size(), testNumbers);
        }
        return num;
    }

    public Integer findDayPeopleCount() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        if (level == null) {
            level = 0;
        }
        Integer num = 0;
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        // 根据账号判断是否具有任务权限，若有，则size不为0
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            num = emotionResultDao.findDayPeopleCountByDepartment(departments, testNumbers.size(), testNumbers);
        } else {
            num = emotionResultDao.findDayPeopleCount(testNumbers.size(), testNumbers);
        }
        return num;
    }

    public Integer findEmotionResultNumberByLevel(String scoreLevel, String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers) {
        User currentUser = UserUtils.getUser();
        String userCode = currentUser.getUserCode();
        String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
        String levelType = UserIdentity.part.getName();
        List<String> departments = new ArrayList<>();
        if (testNumbers.isEmpty()) {
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        boolean flag = company.getCompanyCode().equals("null");
        if (!flag) {
            departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
        } else {
            if (userIdentity.equals(UserIdentity.superAdministrator.getName())) {
                departments = companyDao.findAllCompanyCode();
            } else {
                departments = EmpUtils.getChildrenAndItselfCompanyCodes();
            }
        }
        Integer num = 0;
        num = emotionResultDao.findEmotionResultNumberByLevel(scoreLevel, levelType, departments, gender, startTime, endTime, startAge, endAge, testNumbers.size(), testNumbers);
        return num;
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
    public Integer findNumberOfPeopleByTracking(String scorelevel, String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers) {
        User currentUser = UserUtils.getUser();
        String userCode = currentUser.getUserCode();
        String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
        String levelType = UserIdentity.part.getName();
        List<String> departments = new ArrayList<>();
        if (testNumbers.isEmpty()) {
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        boolean flag = company.getCompanyCode().equals("null");
        if (!flag) {
            departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
        } else {
            if (userIdentity.equals(UserIdentity.superAdministrator.getName())) {
                departments = companyDao.findAllCompanyCode();
            } else {
                departments = EmpUtils.getChildrenAndItselfCompanyCodes();
            }
        }
        Integer num = 0;
        num = emotionResultDao.findNumberOfPeopleByTracking(scorelevel, levelType, gender, startTime, endTime, startAge, endAge, departments, testNumbers.size(), testNumbers);
        return num;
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
     * @Author: ztf
     * @Update: 杜浩翔
     * @Date: 2024/4/29 22:51
     */
    public List<EmotionSubject> findDataByPsychology(String scoreLevel, String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers) {
        User currentUser = UserUtils.getUser();
        String userCode = currentUser.getUserCode();
        String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
        String levelType = UserIdentity.part.getName();
        List<String> departments = new ArrayList<>();
        if (testNumbers.size() == 0) {
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        boolean flag = company.getCompanyCode().equals("null");
        if (!flag) {
            departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
        } else {
            if (userIdentity.equals(UserIdentity.superAdministrator.getName())) {
                departments = companyDao.findAllCompanyCode();
            } else {
                departments = EmpUtils.getChildrenAndItselfCompanyCodes();
            }
        }
        List<EmotionSubject> eRresult = new ArrayList<>();
        eRresult = emotionResultDao.findDataByPsychology(scoreLevel, UserIdentity.part.getName(), gender, startTime, endTime, startAge, endAge, departments, testNumbers.size(), testNumbers);
        return eRresult;
    }

    public List<EmotionResult> findPerson(String startDate, String endDate, String pidcard, String testNumber) {
        List<EmotionResult> result = emotionResultDao.findPerson(startDate, endDate, pidcard, testNumber);
        return result;
    }

    public List<Double> findTrackingByPidcard(String pidcard) {
        List<Double> result = emotionResultDao.findTrackingByPidcard(pidcard);
        return result;
    }

    public List<EmotionResult> findMentalStateByPidcard(String pidcard) {
        List<EmotionResult> result = emotionResultDao.findMentalStateByPidcard(pidcard);
        return result;
    }

    public List<SubjectInformation> findIndividualRangeByPidcard(String pidcard) {
        List<SubjectInformation> result = emotionResultDao.findIndividualRangeByPidcard(pidcard);
        return result;
    }

    //2024-12-04
    public List<StatisticalData> findTwelveTestingInformation(Integer time) {
        // 获取当前帐号等级
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<StatisticalData> result = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String endDate = nextFormattedDate.toString();
        String startDate = newDateUtils.getFirstDayOfMonth(endDate);
        String month = null;
        String type = UserIdentity.all.getName();
        List<String> departments = new ArrayList<>();
        // 若获取不到账号等级，则默认账号等级为最高
        if (level == null) {
            level = 0;
        }
        if (level == 1) {
            // 获取部门所包含小组名单
            departments = EmpUtils.getChildernCompanyCodes();
            // 将查询条件设置为部分查询
            type = UserIdentity.part.getName();
        }
        // 循环十二次，按月份将数据返回
        for (int i = 0; i < time; i++) {
            month = newDateUtils.getMonthByDate(startDate) + "月";
            // 查找所给区间范围内的数据
            StatisticalData statisticalData = emotionResultDao.findTwelveTestingInformation(startDate, endDate, type, departments);
            // 若所给区间范围内没有数据，则创建对象进行占位
            if (statisticalData == null) {
                statisticalData = new StatisticalData();
            }
            // 将当前月份存入对象中
            statisticalData.setMonth(month);
            result.add(statisticalData);
            endDate = newDateUtils.getPreviousDay(startDate);
            startDate = newDateUtils.getFirstDayOfMonth(endDate);
            endDate = newDateUtils.getNextDay(endDate);
        }
        return result;
    }

    /**
     * @Description: 15天综合指数
     * @return:
     * @Author: 鄢文杰
     * @Update: 史芷境
     * @Date: 2024-04-28 16:38
     **/
    public List<CountTracking> countFifteenDaysTracking() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<CountTracking> result = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String startDate = dateFormat.format(date); // 当前日期作为结束日期
        String endDate = newDateUtils.getNextDay(startDate);
        String currentTime = null;
        String type = UserIdentity.all.getName();
        List<String> departments = new ArrayList<>();
        if (level == null) {
            level = 0;
        }
        if (level == 1) {
            departments = EmpUtils.getChildernCompanyCodes();
            type = UserIdentity.part.getName();
        }
        // 获取账号权限
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        for (int i = 0; i < 15; i++) {
            currentTime = newDateUtils.getMonthAndDayByDate(startDate);
            CountTracking countTracking = emotionResultDao.countFifteenDaysTracking(startDate, endDate, type, departments, testNumbers.size(), testNumbers);
            if (countTracking == null) {
                countTracking = new CountTracking();
            }
            countTracking.setCurrentTime(currentTime);
            result.add(countTracking);
            endDate = startDate; // 将结束日期设置为前一天，以便下一次循环获取前一天的数据
            startDate = newDateUtils.getPreviousDay(startDate);
        }
        return result;
    }


    /**
     * @Description:
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/4/27 17:07
     **/
    //2024-12-04
    public Map<Integer, Integer> countTestNumber(Integer time) {
        Map<Integer, Integer> result = new HashMap<>();
        List<String> testNumbers = new ArrayList<>();
        List<String> departments = new ArrayList<>();
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<Integer> countTestNumber = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        if (level == null) {
            level = 0;
        }
        if (testNumbers.size() == 0) {
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        if (level != 0) {
            departments = EmpUtils.getChildernCompanyCodes();
            countTestNumber = emotionResultDao.countTestNumber(UserIdentity.part.getName(), departments, testNumbers.size(), testNumbers, endDate, currentDate);
        } else {
            countTestNumber = emotionResultDao.countTestNumber(UserIdentity.all.getName(), departments, testNumbers.size(), testNumbers, endDate, currentDate);
        }
        for (Integer num : countTestNumber) {
            result.put(num, result.getOrDefault(num, 0) + 1);
        }
        return result;
    }

    /**
     * @Description:各类状态分布
     * @return:
     * @Author: ztf
     * @Update:史芷境
     * @Date: 2024-04-28 16:40
     **/

//2024-12-04
    public EightIndicators findEmotionResultByEightIndicators(Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
//        Integer level = null;
        String type = UserIdentity.all.getName();
        List<String> departments = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        if (level == null) {
            level = 0;
        }
        //获取帐号任务权限
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level == 1) {
            departments = EmpUtils.getChildernCompanyCodes();
            type = UserIdentity.part.getName();
        }
        EightIndicators result = emotionResultDao.findEmotionResultByEightIndicators(type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        return result;
    }


    //大屏显示：部门统计
    public List<PositionCount> countPosition(Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<String> departments = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        List<PositionCount> result = new ArrayList<>();
        List<String> position = null;
        String parentPosition = null;
        if (level == null) {
            level = 0;
        }
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            if (departments.size() == 0) {
                PositionCount positionCount = new PositionCount();
                departments = EmpUtils.getChildernCompanyCodes2();
                for (int i = 0; i < departments.size(); i++) {
                    parentPosition = departments.get(i);
                    positionCount = emotionResultDao.countPosition2(parentPosition, testNumbers.size(), testNumbers, endDate, currentDate);
                    Company currentCompany = new Company();
                    currentCompany.setCompanyCode(parentPosition);
                    List<Company> companyList = companyService.findList(currentCompany);
                    System.out.println(companyList);
                    currentCompany = companyService.findList(currentCompany).get(0);
                    String positionName = currentCompany.getCompanyName();
                    if (positionCount == null) {
                        positionCount = new PositionCount();
                    }
                    positionCount.setPosition(positionName);
                    result.add(positionCount);
                }
            }
        } else {
            List<String> companyList1 = companyDao.findTwoLevel();
            for (String currentcompany : companyList1) {
                departments.add(currentcompany);}
            for (int i = 0; i < departments.size(); i++) {
                PositionCount positionCount = new PositionCount();
                parentPosition = departments.get(i);
                position = companyDao.findThreeLevel(parentPosition);
                if (position.isEmpty()) {
                    positionCount.setFollowCount(0);
                    positionCount.setMediumCount(0);
                    positionCount.setTestNumber(0);
                    positionCount.setNormalCount(0);
                    System.out.println(positionCount);
                }else {
                positionCount = emotionResultDao.countPosition1(position, testNumbers.size(), testNumbers, endDate, currentDate);
                }
                Company currentCompany = new Company();
                currentCompany.setCompanyCode(parentPosition);
                List<Company> companyList = companyService.findList(currentCompany);
                System.out.println(companyList);
                currentCompany = companyService.findList(currentCompany).get(0);
                String positionName = currentCompany.getCompanyName();
                if (positionCount == null) {
                    positionCount = new PositionCount();
                }
                positionCount.setPosition(positionName);
                result.add(positionCount);
            }
        }

        return result;
    }



    //2024-12-04
    public List<TestCount> countTest(Integer time) {
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        Integer level = EmpUtils.getCompany().getTreeLevel();
//        Integer level = 1;
        List<String> departments = new ArrayList<>();
        List<TestCount> result = new ArrayList<>();
        String type = UserIdentity.all.getName();
        if (level == null) {
            level = 0;
        }
        String loginCode = EmpUtils.getEmployee().getEmpCode();
//        String loginCode ="部门一账号_r5gl";
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            departments = EmpUtils.getChildernCompanyCodes();
//            departments.add("department1001");
//            departments.add("department1002");
            type = UserIdentity.part.getName();
        }
        result = emotionResultDao.countTest(type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        return result;
    }





    /**
     * @Description: 年龄预警
     * @return:
     * @Author: 史芷境
     * @Update: 史芷境
     * @Date: 2024-04-28 16:43
     **/
    //2024-12-04
    public List<PsychologyStatus> getPsychologyGroupByAge(Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
//        Integer level = null;
        List<PsychologyStatus> result = new ArrayList<>();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");


        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        // 加一天
        calendar.add(Calendar.DAY_OF_MONTH, 1);

        // 获取加一天后的日期
        Date nextDate = calendar.getTime();
        String nextFormattedDate = dateFormat.format(nextDate);
        String currentDate = nextFormattedDate.toString();
        String endDate = newDateUtils.getPreviousMonth(currentDate, time);
        List<String> departments = new ArrayList<>();
        String type = UserIdentity.all.getName();
        if (level == null) {
            level = 0;
        }
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level != 0) {
            departments = EmpUtils.getChildernCompanyCodes();
            type = UserIdentity.part.getName();
        }
        PsychologyStatus psychologyStatus = emotionResultDao.getPsychologyGroupByAge("0", "20", type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        result.add(psychologyStatus);
        psychologyStatus = emotionResultDao.getPsychologyGroupByAge("21", "25", type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        result.add(psychologyStatus);
        psychologyStatus = emotionResultDao.getPsychologyGroupByAge("26", "30", type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        result.add(psychologyStatus);
        psychologyStatus = emotionResultDao.getPsychologyGroupByAge("31", "40", type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        result.add(psychologyStatus);
        psychologyStatus = emotionResultDao.getPsychologyGroupByAge("41", "100", type, departments, testNumbers.size(), testNumbers, endDate, currentDate);
        result.add(psychologyStatus);
        return result;
    }
    /**
     * 大屏综合指数统计图
     * * @author szj
     *
     * @oversion 2024-4-8
     */
    public List<PsychologyStatus> countNumberByPsychology() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
//        Integer level = 1;
//        String loginCode = EmpUtils.getEmployee().getEmpCode();
        String loginCode = "最高级账号_pzex";
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
//       testNumbers.add("1102");
//        testNumbers.add("1103");
        List<String> departments = new ArrayList<>();
        if (level == null) {
            level = 0;
        }
       List<PsychologyStatus> result = null;
        String type = null;
        if (level == 1) {
           departments = EmpUtils.getChildernCompanyCodes();
//            departments.add("department1001");
//            departments.add("department1002");
            type = "part";
            result = emotionResultDao.countNumberByPsychology2(type,departments, testNumbers.size(), testNumbers);
        } else {
            type = "all";
            result = emotionResultDao.countNumberByPsychology2(type,departments, testNumbers.size(),  testNumbers);
        }
        return result;
    }


    public ZHTracking getCountTracking() {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        if (level == null) {
            level = 0;
        }
        ZHTracking result = new ZHTracking();
        String type = null;
        if (level == 1) {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            type = "part";
            result = emotionResultDao.countTracking(type, departments);
        } else {
            List<String> departments = EmpUtils.getChildernCompanyCodes();
            type = "all";
            result = emotionResultDao.countTracking(type, departments);
        }
        return result;
    }

    /**
     * @param scoreLevel java.lang.String:
     * @param gender     java.lang.String:
     * @param startTime  java.lang.String:
     * @param endTime    java.lang.String:
     * @param startAge   java.lang.String:
     * @param endAge     java.lang.String:
     * @Description: 数据分析页面：根据建模跟踪等级返回相应人员详细名单
     * @return: java.util.List<com.jeesite.modules.subject.entity.EmotionSubject>
     * @Author: 杜浩翔
     * @Date: 2024/4/15 16:06
     */
    public List<EmotionSubject> getInformationBasedOnTrackingLevel(String scoreLevel, String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers) {
        User currentUser = UserUtils.getUser();
        String userCode = currentUser.getUserCode();
        String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
        String levelType = UserIdentity.part.getName();
        List<String> departments = new ArrayList<>();
        if (testNumbers.size() == 0) {
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        boolean flag = company.getCompanyCode().equals("null");
        if (!flag) {
            departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
        } else {
            if (userIdentity.equals(UserIdentity.superAdministrator.getName())) {
                departments = companyDao.findAllCompanyCode();
            } else {
                departments = EmpUtils.getChildrenAndItselfCompanyCodes();
            }
        }
        List<EmotionSubject> eRresult = new ArrayList<>();
        eRresult = emotionResultDao.getInformationBasedOnTrackingLevel(scoreLevel, UserIdentity.part.getName(), gender, startTime, endTime, startAge, endAge, departments, testNumbers.size(), testNumbers);
        return eRresult;
    }

    public void deleteVideoIdFromEmotionResult(String videoId) {
        emotionResultDao.deleteVideoIdFromEmotionResult(videoId);
    }

    /**
     * @param videoId java.lang.String:
     * @Description: pdf导出数据
     * @return: com.jeesite.modules.subject.entity.EmotionSubject
     * @Author: 鄢文杰
     * @Update:
     * @Date: 2024/5/25 18:42
     */
    public EmotionSubject findDataOfPDF(String videoId) {
        EmotionSubject emotionSubject = emotionResultDao.findDataOfPDF(videoId);
        return emotionSubject;
    }

	/**
	 * @Description: 人员管理pdf导出数据
//	 * @param videoId java.lang.String:
	 * @return: com.jeesite.modules.subject.entity.EmotionSubject
	 * @Author: 鄢文杰
	 * @Update:
	 * @Date: 2024/5/25 18:42
	 */
	public EmotionSubject findDataOfPdfByPidCard(String pidCard) {
		EmotionSubject emotionSubject = emotionResultDao.findDataOfPdfByPidCard(pidCard);
		return emotionSubject;
	}
    public Integer findAllCount(Integer type, String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers) {
        User currentUser = UserUtils.getUser();
        String userCode = currentUser.getUserCode();
        String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
        String levelType = UserIdentity.part.getName();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(date);
        String currentDate = formattedDate.toString();
        String endDate = newDateUtils.getNextDay(currentDate);
        List<String> departments = new ArrayList<>();
        if (testNumbers.size() == 0) {
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        boolean flag = company.getCompanyCode().equals("null");
        if (!flag) {
            departments = EmpUtils.getChildrenAndItselfCompanyCodesPro(company);
        } else {
            if (userIdentity.equals(UserIdentity.superAdministrator.getName())) {
                departments = companyDao.findAllCompanyCode();
            } else {
                departments = EmpUtils.getChildrenAndItselfCompanyCodes();
            }
        }
        Integer num = 0;
        if (type == 0) {
            // 获取当天测试人员名单
            num = emotionResultDao.findAllCount(UserIdentity.part.getName(), gender, currentDate, endDate, startAge, endAge, departments, testNumbers.size(), testNumbers);
        } else if (type == 1) {
            // 获取一周内测试人员详细名单
            String startDate = newDateUtils.getPreviousWeek(endDate);
            num = emotionResultDao.findAllCount(UserIdentity.part.getName(), gender, startDate, endDate, startAge, endAge, departments, testNumbers.size(), testNumbers);
        } else {
            // 获取所有测试人员详细名单
            if (startTime.equals("null")) {
                startTime = "2020-03-01";
            }
            if (endTime.equals("null")) {
                endTime = endDate;
            }
            num = emotionResultDao.findAllCount(UserIdentity.part.getName(), gender, startTime, endTime, startAge, endAge, departments, testNumbers.size(), testNumbers);
        }
        return num;
    }

    /**
     * @param
     * @Description: 通过任务批次查找对应部门，然后查询所有对应批次部门内测试人数与次数
     * @return:
     * @Author: 鄢文杰
     * @Date: 2024/5/23 11:04
     **/
    public Integer findEPersonByDepartment(String testNumber) {
        String departments = testNumberDao.findDepartmentsByTestNumber(testNumber);
        String[] parts = departments.split(";");
        List<String> positions = Arrays.asList(parts);
        Integer result = emotionResultDao.findEPersonByDepartment(positions);
        return result;
    }

    //人数
    public Integer findSPersonByDepartment(String testNumber) {
        String departments = testNumberDao.findDepartmentsByTestNumber(testNumber);
        String[] parts = departments.split(";");
        List<String> positions = Arrays.asList(parts);
        Integer result = emotionResultDao.findSPersonByDepartment(positions);
        return result;
    }

    public List<String> findDepartmentByTestNumber(String testNumber) {
        String departments = testNumberDao.findDepartmentsByTestNumber(testNumber);
        String[] parts = departments.split(";");
        List<String> positions = Arrays.asList(parts);
        return positions;
    }



}