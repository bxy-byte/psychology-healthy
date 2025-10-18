package com.jeesite.modules.emotion.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.emotion.entity.*;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.SubjectInformation;

import java.util.List;

/**
 * emotion_resultDAO接口
 *
 * @author ztf
 * @version 2024-02-28
 */
@MyBatisDao
public interface EmotionResultDao extends CrudDao<EmotionResult> {
    public Integer findAllMidCount(Integer size, List<String> testNumbers,String startTime, String endTime);

    public Integer findAllMidCountByDepartment(List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public Integer findWeekMidCount(Integer size, List<String> testNumbers);

    public Integer findWeekMidCountByDepartment(List<String> positions, Integer size, List<String> testNumbers);

    public Integer findDayMidCount(Integer size, List<String> testNumbers);

    public Integer findDayMidCountByDepartment(List<String> positions, Integer size, List<String> testNumbers);

    public Integer findAllPeopleCount(Integer size, List<String> testNumbers,String startTime, String endTime);

    public Integer findAllPeopleCountByDepartment(String type,List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public Integer findWeekPeopleCount(Integer size, List<String> testNumbers);

    public Integer findWeekPeopleCountByDepartment(List<String> positions, Integer size, List<String> testNumbers);

    public Integer findDayPeopleCount(Integer size, List<String> testNumbers);

    public Integer findDayPeopleCountByDepartment(List<String> positions, Integer size, List<String> testNumbers);

    public List<EmotionSubject> findFollowedPersonnelInformation(Integer status, String type, List<String> positions, Integer size, List<String> testNumbers);

    public List<StatisticalData> findRangeTimeTestingInformation(String startDate, String endDate);

    public StatisticalData findTwelveTestingInformation(String startDate, String endDate, String type, List<String> positions);

    public void deleteSubjectByPidcard(String pidcard);

    public void deleteEmotionResultByPidcard(String pidcard);

    public void deleteEmotionVideoByPidcard(String pidcard);

    public String findSidByPidcard(String pidcard);

    public List<String> findPidcardByPsychologyStatus(Integer pStatus, String startTime, String endTime, String type, List<String> positions);

    public Integer findEmotionResultNumberByLevel(String level, String type, List<String> positions, String gender, String startTime, String endTime, String startAge, String endAge, Integer size, List<String> testNumbers);

    public Integer findNumberOfPeopleByTracking(String level, String type, String gender, String startTime, String endTime, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public List<EmotionSubject> findDataByPsychology(String level, String type, String gender, String startTime, String endTime, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public List<EmotionSubject> findDataByAge(String level, String type, String gender, String age, String startTime, String endTime, String startAge, String endAge, String pPosition, List<String> positions);

    public List<EmotionResult> findPerson(String startDate, String endDate, String pidcard, String testNumber);

    public List<Double> findTrackingByPidcard(String pidcard);

    public List<EmotionResult> findMentalStateByPidcard(String pidcard);

    public List<SubjectInformation> findIndividualRangeByPidcard(String pidcard);

    public CountTracking countFifteenDaysTracking(String startDate, String endDate, String type, List<String> positions, Integer size, List<String> testNumbers);

    public List<Integer> countTestNumber(String type, List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public EightIndicators findEmotionResultByEightIndicators(String type, List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public PositionCount countPosition1(List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public PositionCount countPosition2(String ppositions, Integer size, List<String> testNumbers,String startTime, String endTime);
    public List<TestCount> countTest(String type,List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public PsychologyStatus getPsychologyGroupByAge(String startAge, String endAge, String type, List<String> positions, Integer size, List<String> testNumbers,String startTime, String endTime);

    public ZHTracking countTracking(String type, List<String> positions);

    public PsychologyStatus countNumberByPsychology(String type, List<String> positions);
    public List<PsychologyStatus> countNumberByPsychology2(String type, List<String> positions, Integer size, List<String> testNumbers);
    public List<GenderWarning> countNumberByGenderAndPsychology(String type, Integer size, List<String> testNumbers, List<String> positions);

    /*
     * @Description: 数据分析页面：根据建模跟踪等级返回相应人员详细名单
     * @param positions java.util.List<java.lang.String>:
     * @return: java.lang.Integer
     * @Author: 杜浩翔
     * @Date:  15:10
     **/
    public List<EmotionSubject> getInformationBasedOnTrackingLevel(String level, String type, String gender, String startTime, String endTime, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public void deleteVideoIdFromEmotionResult(String videoId);

    public EmotionSubject findDataOfPDF(String videoId);

    public EmotionSubject findDataOfPDFByPidCard(String pidCard);
    public Integer findAllCount(String type, String gender, String startTime, String endTime, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public Integer findEPersonByDepartment(List<String> positions);
    public Integer findSPersonByDepartment(List<String> positions);
    public Integer selectLatestEmotionResultByLevel(String level,List<String> positions);
    public List<EmotionSubject> findDataByPsychology2(String level,List<String> positions);
    public void deleteByCompanyCode(String companyCode);
    public String findParentDepartmentCode(String companyCode);
    public Integer findChildDepartmentNumber(String parentCode);
    public EmotionSubject findDataOfPdfByPidCard(String pidCard);

    public List<String> findVideoIdByPidCard(String pidCard);
    public List<EmotionResult> findTrackingByTime(String pidCard);
    public Integer findCompanyNmber();
    public void upLeaf2(String companyCode);
    public void upLeaf();
}