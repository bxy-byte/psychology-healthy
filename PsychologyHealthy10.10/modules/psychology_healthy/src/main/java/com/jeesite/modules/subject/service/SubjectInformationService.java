package com.jeesite.modules.subject.service;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;

import com.jeesite.modules.emotion.dao.EmotionResultDao;
import com.jeesite.modules.emotion.entity.EmotionResult;
import com.jeesite.modules.enumpackage.UserIdentity;
//import com.jeesite.modules.face.service.FaceEngineService;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.PersonnelManagement;
import com.jeesite.modules.sys.dao.CompanyDao;
import com.jeesite.modules.sys.dao.EmpUserDao;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.sys.entity.User;
import com.jeesite.modules.sys.utils.EmpUtils;
import com.jeesite.modules.sys.utils.NewDateUtils;
import com.jeesite.modules.sys.utils.UserUtils;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

/**
 * subject_informationService
 *
 * @author ztf
 * @version 2024-03-04
 */
@Service
public class SubjectInformationService extends CrudService<SubjectInformationDao, SubjectInformation> {

    @Autowired
    private SubjectInformationDao subjectInformationDao;
    @Autowired
    private EmotionResultDao emotionResultDao;
    @Autowired
    private NewDateUtils newDateUtils;
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
    @Autowired
    private EmpUserDao empUserDao;
    @Autowired
    private CompanyDao companyDao;

    /**
     * 获取单条数据
     *
     * @param subjectInformation
     * @return
     */
    @Override
    public SubjectInformation get(SubjectInformation subjectInformation) {
        return super.get(subjectInformation);
    }

    /**
     * 查询分页数据
     *
     * @param subjectInformation 查询条件
     * @param subjectInformation page 分页对象
     * @return
     */
    @Override
    public Page<SubjectInformation> findPage(SubjectInformation subjectInformation) {
        return super.findPage(subjectInformation);
    }

    /**
     * 查询列表数据
     *
     * @param subjectInformation
     * @return
     */
    @Override
    public List<SubjectInformation> findList(SubjectInformation subjectInformation) {
        List<SubjectInformation> re = super.findList(subjectInformation);
        System.out.println(re);
        return super.findList(subjectInformation);
    }

    /**
     * 保存数据（插入或更新）
     *
     * @param subjectInformation
     */
    @Override
    @Transactional
    public void save(SubjectInformation subjectInformation) {
        super.save(subjectInformation);
    }

    /**
     * 更新状态
     *
     * @param subjectInformation
     */
    @Override
    @Transactional
    public void updateStatus(SubjectInformation subjectInformation) {
        super.updateStatus(subjectInformation);
    }

    /**
     * 删除数据
     *
     * @param subjectInformation
     */
    @Override
    @Transactional
    public void delete(SubjectInformation subjectInformation) {
        super.delete(subjectInformation);
    }

    public List<List<SubjectInformation>> findOneYearInformation(String nowTime) {
        List<List<SubjectInformation>> oneYear = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            List<SubjectInformation> currentInformations = subjectInformationDao.findMonthCount(nowTime + "-1", nowTime);
            oneYear.add(currentInformations);
            nowTime = nowTime + "-1";
        }
        return oneYear;
    }

    public Integer countDistinctPidcard() {
        return subjectInformationDao.countDistinctPidcard();
    }

    public void deleteAllInformation(String pidcard) {
        // 首先，根据pidcard找到sid
        String sid = subjectInformationDao.findSidByPidcard(pidcard);
        String VideoId = subjectInformationDao.findVideoIdByPidcard(pidcard);
        if (!sid.isEmpty() || !VideoId.isEmpty()) {
            // 删除sid对应的行
            subjectInformationDao.deleteBySidInEmotionParam(sid);
            subjectInformationDao.deleteByVideoIdInEmotionResult(VideoId);
        }
        // 删除pidcard对应的行
        subjectInformationDao.deleteByPidcardInSubjectInformation(pidcard);
        subjectInformationDao.deleteByPidcardInEmotionVideo(pidcard);
    }

    public void deletInfoByPidcardList(List<String> pids){
        Integer number = pids.size();
        for (int i=0;i<number;i++){
            String pid = pids.get(i);
            deleteAllInformation(pid);
        }
    }

    /**
     * @Description: 按类型返回测试人员名单，检测人数
     * @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
     * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
     * @Author: ztf
     * @Date: 2024/4/12 11:38
     */
    public List<EmotionSubject> findInfomByType(Integer type,String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers){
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
        List<EmotionSubject> result = new ArrayList<>();
        if (type==0){
            // 获取当天测试人员名单
            result = subjectInformationDao.findInfoBytRangTime(currentDate, endDate, levelType, departments, testNumbers.size(), testNumbers,gender,startAge,endAge);
        }else if (type==1){
            // 获取一周内测试人员详细名单
            String startDate = newDateUtils.getPreviousWeek(endDate);
            result = subjectInformationDao.findInfoBytRangTime(startDate, endDate, levelType, departments,testNumbers.size(), testNumbers,gender,startAge,endAge);
        } else {
            // 获取所有测试人员详细名单
            if (startTime.equals("null")){
                startTime = "2020-03-01";
            }
            if (endTime.equals("null")){
                endTime = endDate;
            }
            result = subjectInformationDao.findInfoBytRangTime(startTime, endTime, levelType, departments,testNumbers.size(), testNumbers,gender,startAge,endAge);
        }
        return result;
    }

    /**
    * @Description: 根据类型以及筛选条件返回人数数量
    * @param type java.lang.Integer:
     * @param gender java.lang.String:
     * @param startTime java.lang.String:
     * @param endTime java.lang.String:
     * @param startAge java.lang.String:
     * @param endAge java.lang.String:
     * @param company com.jeesite.modules.sys.entity.Company:
     * @param testNumbers java.util.List<java.lang.String>:
    * @return: java.lang.Integer
    * @Author: ztf
    * @Update:
    * @Date: 2024/5/23 21:16
    */
    public Integer findInfoNumberByType(Integer type,String gender, String startTime, String endTime, String startAge, String endAge, Company company, List<String> testNumbers){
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
        if (type==0){
            // 获取当天测试人员名单
            num = subjectInformationDao.findInfoNumberByType(currentDate, endDate, levelType, departments, testNumbers.size(), testNumbers,gender,startAge,endAge);
        }else if (type==1){
            // 获取一周内测试人员详细名单
            String startDate = newDateUtils.getPreviousWeek(endDate);
            num = subjectInformationDao.findInfoNumberByType(startDate, endDate, levelType, departments,testNumbers.size(), testNumbers,gender,startAge,endAge);
        } else {
            // 获取所有测试人员详细名单
            if (startTime.equals("null")){
                startTime = "2020-03-01";
            }
            if (endTime.equals("null")){
                endTime = endDate;
            }
            num = subjectInformationDao.findInfoNumberByType(startTime, endTime, levelType, departments,testNumbers.size(), testNumbers,gender,startAge,endAge);
        }
        return num;
    }

    /**
     * @Description: 按类型返回测试人员名单，检测次数
     * @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
     * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
     * @Author: ztf
     * @Date: 2024/4/12 11:38
     */
    public List<EmotionSubject> findDetailedListOfDetectionTimesByType(Integer type,String gender, String startAge, String endAge,Company company, List<String> testNumbers, String startTime,String endTime){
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
        List<EmotionSubject> result = new ArrayList<>();
        if (type == 0) {
            // 获取当天测试人员名单
            result = subjectInformationDao.findDetailedListOfDetectionTimesByType(levelType, gender, currentDate, endDate, startAge, endAge, departments, testNumbers.size(), testNumbers);
        } else if (type == 1) {
            // 获取一周内测试人员详细名单
            String startDate = newDateUtils.getPreviousWeek(endDate);
            result = subjectInformationDao.findDetailedListOfDetectionTimesByType(levelType, gender, startDate, endDate, startAge, endAge, departments, testNumbers.size(), testNumbers);
        } else {
            // 获取所有测试人员详细名单
            if (startTime.equals("null")){
                startTime = "2020-03-01";
            }
            if (endTime.equals("null")){
                endTime = endDate;
            }
            result = subjectInformationDao.findDetailedListOfDetectionTimesByType(levelType, gender, startTime, endTime, startAge, endAge, departments, testNumbers.size(), testNumbers);
        }
        return result;
    }



    /**
     * @Description: 按类型返回测试人员详细信息，回访人数
     * @param type java.lang.Integer:
     * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
     * @Author: ztf
     * @Update:
     * @Date: 2024/4/28 9:28
     */
    public List<SubjectInformation> findDetailedPersonnelListByType(Integer type){
        Integer level = EmpUtils.getCompany().getTreeLevel();
        String levelType = UserIdentity.all.getName();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(date);
        String currentDate = formattedDate.toString();
        String endDate = newDateUtils.getNextDay(currentDate);
        List<String> departments = new ArrayList<>();
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if(level==null){
            level=0;
        }
        if (level!=0){
            levelType = UserIdentity.part.getName();
            departments = EmpUtils.getChildernCompanyCodes();
        }
        List<SubjectInformation> result = new ArrayList<>();
        if (type==0){
            // 获取当天测试人员名单
            result = subjectInformationDao.findDetailedPersonnelListByType(currentDate, endDate,  levelType, departments,testNumbers.size(), testNumbers);
        }else if (type==1){
            // 获取一周内测试人员详细名单
            String startDate = newDateUtils.getPreviousWeek(currentDate);
            result = subjectInformationDao.findDetailedPersonnelListByType(startDate, endDate,  levelType, departments,testNumbers.size(), testNumbers);
        } else {
            // 获取所有测试人员详细名单
            String startDate = "2020-03-01";
            result = subjectInformationDao.findDetailedPersonnelListByType(startDate, endDate,  levelType, departments,testNumbers.size(), testNumbers);
        }
        return result;
    }

    /**
     * @Description: 按类型返回测试人员详细信息，回访人数
     * @param type java.lang.Integer:
     * @return: java.util.List<com.jeesite.modules.subject.entity.SubjectInformation>
     * @Author: ztf
     * @Update:
     * @Date: 2024/4/28 9:28
     */
    public List<SubjectInformation> findDetailedPersonnelListByTypeAboutModeling(Integer type){
        Integer level = EmpUtils.getCompany().getTreeLevel();
        String levelType = UserIdentity.all.getName();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(date);
        String currentDate = formattedDate.toString();
        String endDate = newDateUtils.getNextDay(currentDate);
        List<String> departments = new ArrayList<>();
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if(level==null){
            level=0;
        }
        if (level!=0){
            levelType = UserIdentity.part.getName();
            departments = EmpUtils.getChildernCompanyCodes();
        }
        List<SubjectInformation> result = new ArrayList<>();
        if (type==0){
            // 获取当天测试人员名单
            result = subjectInformationDao.findDetailedPersonnelListByTypeAboutModeling(currentDate, endDate,  levelType, departments,testNumbers.size(), testNumbers);
        }else if (type==1){
            // 获取一周内测试人员详细名单
            String startDate = newDateUtils.getPreviousWeek(currentDate);
            result = subjectInformationDao.findDetailedPersonnelListByTypeAboutModeling(startDate, endDate,  levelType, departments,testNumbers.size(), testNumbers);
        } else {
            // 获取所有测试人员详细名单
            String startDate = "2020-03-01";
            result = subjectInformationDao.findDetailedPersonnelListByTypeAboutModeling(startDate, endDate,  levelType, departments,testNumbers.size(), testNumbers);
        }
        return result;
    }



    /** 
    * @Description: 
    * @param pname java.lang.String:
 * @param page java.lang.Integer:
 * @param pgender java.lang.String:
 * @param encryptedPidcard java.lang.String:
 * @param company com.jeesite.modules.sys.entity.Company:
 * @param idFilePath java.lang.String:
 * @param shotFilePath java.lang.String:
 * @param feature byte:
    * @return: void
    * @Author: ztf
    * @Update: 
    * @Date: 2024/4/27 16:16
    */
    
    public void insertOrModifyInformation(String pname, Integer page, String pgender, String encryptedPidcard, Company company, String idFilePath, String shotFilePath, byte[] feature) throws Exception {
        List<String> paths = new ArrayList<>();
        String pposition = company.getCompanyCode();
        String ppositionName = company.getCompanyName();

        List<SubjectInformation> subjectInformation = subjectInformationDao.isEmpty(encryptedPidcard);
        if (subjectInformation.size() == 0) {
            subjectInformationDao.insertInfo(pname, page, pgender, encryptedPidcard, pposition, ppositionName, shotFilePath, idFilePath, feature);
        } else {
            subjectInformationDao.updateInfo(pname, page, pgender, encryptedPidcard, pposition, ppositionName, shotFilePath, idFilePath, feature);
        }
    }
    
    public Integer requestIndividualModeling(String pidcard){
        Integer num = subjectInformationDao.findEmotionResultNumberByPidcard(pidcard);
        if (num < 7){
            return 0;
        }else {
            SubjectInformation subjectInformation = new SubjectInformation();
            subjectInformation.setPidcard(pidcard);
            subjectInformationDao.updateIndividualModelingData(subjectInformation);
            return 1;
        }
    }


    public List<SubjectInformation> findGenderByPidcard(Integer pStatus, String startTime, String endTime, String pGender) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<String> pidCard = new ArrayList<>();
        List<String> departments = new ArrayList<>();
        if (level==1){
            departments = EmpUtils.getChildernCompanyCodes();
            pidCard = emotionResultDao.findPidcardByPsychologyStatus(pStatus, startTime, endTime, UserIdentity.part.getName(), departments);
        }else {
            pidCard = emotionResultDao.findPidcardByPsychologyStatus(pStatus, startTime, endTime, UserIdentity.all.getName(), departments);
        }
        List<SubjectInformation> result = subjectInformationDao.findGenderByPidcard(pGender, pidCard);
        return result;
    }

    public List<SubjectInformation> findPageByPidCard(Integer pStatus, String startTime, String endTime, Integer page) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<String> pidCard = new ArrayList<>();
        List<String> departments = new ArrayList<>();
        if (level==1){
            departments = EmpUtils.getChildernCompanyCodes();
            pidCard = emotionResultDao.findPidcardByPsychologyStatus(pStatus, startTime, endTime, UserIdentity.part.getName(), departments);
        }else {
            pidCard = emotionResultDao.findPidcardByPsychologyStatus(pStatus, startTime, endTime, UserIdentity.all.getName(), departments);
        }
        List<SubjectInformation> result = subjectInformationDao.findPageByPidCard(page, pidCard);
        return result;
    }

    public void updateAnnotationInfo(String pidCard, String annotation, Integer annotationType) {
        // 调用DAO层的方法来更新数据库
        subjectInformationDao.updateAnnotation(pidCard, annotation, annotationType);
    }

    public List<PersonnelManagement> findPersonInformation(String pidcard){
        User currentUser = UserUtils.getUser();
        String userCode = currentUser.getUserCode();
        String userIdentity = empUserDao.findRoleCodeByUserCodes(userCode);
        List<String> testNumbers = new ArrayList<>();
        boolean flag = userIdentity.equals(UserIdentity.superAdministrator.getName());
        if (!flag){
            String loginCode = EmpUtils.getEmployee().getEmpCode();
            // 根据账号判断是否具有任务权限，若有，则size不为0
            testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        }
        Integer level = EmpUtils.getCompany().getTreeLevel();
        List<PersonnelManagement> result = new ArrayList<>();
        List<String> departments = new ArrayList<>();
        // 根据条件确定 type 和其他参数的值
        if (!flag) {
            departments = EmpUtils.getChildernCompanyCodes();
            result = subjectInformationDao.findPersonInformation(pidcard, UserIdentity.part.getName(), departments,testNumbers.size(),testNumbers);
        } else {
            result = subjectInformationDao.findPersonInformation(pidcard, UserIdentity.all.getName(), departments,testNumbers.size(),testNumbers);
        }
        return result;
    }

    public List<SubjectInformation> findPerson(String pidcard) {
        List<SubjectInformation> result = subjectInformationDao.findPerson(pidcard);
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

    //2024-12-04
    public Integer findAnnotationByType(Integer type,Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
//        Integer level = null;
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(date);
        String currentDate = formattedDate.toString();
        currentDate = newDateUtils.getNextDay(currentDate);
        String endDate = newDateUtils.getPreviousMonth(currentDate,time);


        List<String> departments = new ArrayList<>();
        Integer num = null;
        String levelType = UserIdentity.all.getName();
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level == null) {
            level = 0;
        }
        if (level != 0) {
            levelType = UserIdentity.part.getName();
            departments = EmpUtils.getChildernCompanyCodes();
        }
        String startDate = null;
        if (type == 0) {
            startDate = newDateUtils.getPreviousDay(currentDate);
            num = subjectInformationDao.findAnnotationByType(startDate, currentDate, levelType, departments, testNumbers.size(),testNumbers);
        } else if (type == 1) {
            startDate = newDateUtils.getPreviousWeek(currentDate);
            num = subjectInformationDao.findAnnotationByType(startDate, currentDate, levelType, departments, testNumbers.size(),testNumbers);
        } else {
//            String startDate = "2020-03-01";
            num = subjectInformationDao.findAnnotationByType(endDate,currentDate, levelType, departments, testNumbers.size(),testNumbers);
        }
        return num;
    }


    /**
    * @Description: 按类型返回测试人员数量，建模人数
    * @param type java.lang.Integer: 0:返回一天，1:返回一周，2：返回所有
    * @return: java.lang.Integer: 测试人员数量
    * @Author: ztf
    * @Date: 2024/4/15 9:28
    */
    //2024-12-04
    @RequestMapping(value = "findModelingByType")
    @ResponseBody
    public Integer findModelingByType(Integer type,Integer time) {
        Integer level = EmpUtils.getCompany().getTreeLevel();
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = dateFormat.format(date);
        String currentDate = formattedDate.toString();
        currentDate = newDateUtils.getNextDay(currentDate);
        String endDate = newDateUtils.getPreviousMonth(currentDate,time);

        List<String> departments = new ArrayList<>();
        Integer num = null;
        String levelType = UserIdentity.all.getName();
        String loginCode = EmpUtils.getEmployee().getEmpCode();
        List<String> testNumbers = userLimitOfAuthorityDao.findLimitsByLoginCode(loginCode);
        if (level == null) {
            level = 0;
        }
        if (level!=0){
            levelType = UserIdentity.part.getName();
            departments = EmpUtils.getChildernCompanyCodes();
        }
        String startDate = null;
        if (type == 0) {
            startDate = newDateUtils.getPreviousDay(currentDate);
            num = subjectInformationDao.findModelingByType(startDate, currentDate, levelType, departments, testNumbers.size(),testNumbers);
        } else if (type == 1) {
            startDate = newDateUtils.getPreviousWeek(currentDate);
            num = subjectInformationDao.findModelingByType(startDate, currentDate, levelType, departments, testNumbers.size(),testNumbers);
        } else {
//            String startDate = "2020-03-01";
            num = subjectInformationDao.findModelingByType(endDate,currentDate, levelType, departments, testNumbers.size(),testNumbers);
        }
        return num;
    }

    public String findAnnotation(EmotionSubject emotionSubject){
        String result = subjectInformationDao.findAnnotation(emotionSubject.getAnnotationType(),emotionSubject.getVideoId());
        return result;
    }
    @RequestMapping(value = "selectModelingStatus")
    @ResponseBody
    public String selectModelingStatus(String pidCard){
        String result = subjectInformationDao.selectModelingStatus(pidCard);
        return result;
    }
    @Scheduled(cron = "0 0 0 * * ?") // 每天0点执行
    public void upAge( ) {
        List<String> pidCard = subjectInformationDao.upAge();
        for (String pidCardList : pidCard) {
            StringBuilder decryptedId = new StringBuilder();

            for (int i = 0; i < pidCardList.length(); i++) {
                int originalDigit = (Character.getNumericValue(pidCardList.charAt(i)) - 5 + 10) % 10;
                decryptedId.append(originalDigit);
            }

            String decryptedIdStr = decryptedId.toString();
            String birthDateStr = decryptedIdStr.substring(6, 14);
            LocalDate birthDate = LocalDate.parse(birthDateStr, java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
            int age = LocalDate.now().getYear() - birthDate.getYear();

            // 检查是否已过生日
            if (LocalDate.now().isBefore(birthDate.withYear(LocalDate.now().getYear()))) {
                age--;
                System.out.println(age);
            }

            // 更新年龄到数据库
            subjectInformationDao.updateAge(pidCardList, age);
        }
    }
    }


