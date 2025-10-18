package com.jeesite.modules.subject.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.subject.entity.*;

import java.util.List;

/**
 * subject_informationDAO接口
 *
 * @author ztf
 * @version 2024-03-04
 */
@MyBatisDao
public interface SubjectInformationDao extends CrudDao<SubjectInformation> {
    public List<SubjectInformation> findMonthCount(String startTime, String endTime);

    public Integer findNowPidcardCount();

    public Integer findWeekPidcardCount();

    public Integer countAllDistinctPidcard();

    public Integer countDistinctPidcard();


    public void updateInfo(String pname, Integer page, String pgender, String pidcard, String pposition, String ppositionName, String picPath, String idPicPath, byte[] feature);

    public void insertInfo(String pname, Integer page, String pgender, String pidcard, String pposition, String ppositionName, String picPath, String idPicPath, byte[] feature);


    public void deleteByPidcardInSubjectInformation(String pidcard);

    public void deleteBySidInEmotionParam(String sid);

    public void deleteByPidcardInEmotionVideo(String pidcard);

    public void deleteByVideoIdInEmotionResult(String videoId);


    public String findSidByPidcard(String pidcard);

    public String findVideoIdByPidcard(String pidcard);

    public List<SubjectInformation> isEmpty(String pidcard);

    public List<SubjectInformation> findInfoBytRangTimeAndStatus(String startDate, String endDate, String psychologyStatus);

    public List<SubjectInformation> findInfoBytRangTimeAndAlarmStatus(String startDate, String endDate, String alarmStatus);

    public List<EmotionSubject> findInfoBytRangTime(String startDate, String endDate, String type, List<String> positions, Integer size, List<String> testNumbers,String gender,String startAge,String endAge);

    public Integer findInfoNumberByType(String startDate, String endDate, String type, List<String> positions, Integer size, List<String> testNumbers,String gender,String startAge,String endAge);

    public List<EmotionSubject> findDetailedListOfDetectionTimesByType(String type, String gender, String startDate, String endDate, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public Integer findEmotionResultNumberByPidcard(String pidcard);

    public List<SubjectInformation> findGenderByPidcard(String pGender, List<String> pidCardlist);

    public List<SubjectInformation> findPageByPidCard(Integer page, List<String> pidCardlist);

    public void updateIndividualModelingData(SubjectInformation subjectInformation);

    public void updateAnnotation(String pidCard, String annotation, Integer annotationType);

    public List<SubjectInformation> showSubjectInfoList();

    public List<EmotionSubject> find();

    public void updateFeature(byte[] feature, String pidcard);

    public List<PersonnelManagement> findPersonInformation(String pidcard, String type, List<String> positions,Integer size,List<String> testNumbers);

    public List<SubjectInformation> findPerson(String pidcard);

    public Integer findAnnotationByType(String startDate, String endDate, String levelType, List<String> positions, Integer size, List<String> testNumbers);

    public List<SubjectInformation> findDetailedPersonnelListByType(String startDate, String endDate, String levelType, List<String> positions, Integer size, List<String> testNumbers);

    public List<SubjectInformation> findDetailedPersonnelListByTypeAboutModeling(String startDate, String endDate, String levelType, List<String> positions, Integer size, List<String> testNumbers);

    public Integer findModelingByType(String startDate, String endDate, String levelType, List<String> positions, Integer size, List<String> testNumbers);

    public void importPeopleInformation(String pname, String pgender, String pidcard, double age, String pposition, byte[] feature);

    public void updatePeopleInformation(String pname, String pgender, String pidcard, double age, String pposition, byte[] feature);

    public List<EmotionSubject> exportExcel(String pidcard);

    public Integer findSubjectInformationNoByLevel(List<String> positions,String pname,String pidcard,String gender);

    public List<SubjectInformation> findSubjectInformationByLevel(Integer pageNo, List<String> positions,String pname,String pidcard,String gender);

    public Integer findAllNumByTestNumber(String type,List<String> positions, Integer size,List<String> testNumbers,String gender,String pname,String pidcard,String age,Long alarmStatus,Long psychologyStatus);

    public List<EmotionSubject> pidcardExportExcel(String pidcard);

    public List<EmotionSubject> taskExportExcel(String testNumber);

    public List<EmotionSubject> videoIdExportExcel(String videoId);

    public String findAnnotation(Long status,String videoId);
     public String findAnnotationByPIdCard(Long status,String videoId);
    public List<String> findModelingListByDepartments(List<String> positions);
    public void deleteByTestNumber(String testNumber);
    public String findPersonOfPosition(List<String> positions);

    public String selectModelingStatus(String pidCard);

    public List<String>upAge();
    void updateAge(String pidCard,Integer age);
    public Integer judgePerson(String pidCard);

    public String findImage(String pidCard);

    public Min findMinData(String pidCard);
    public Max findMaxData(String pidCard);
    public Avg findAvgData(String pidCard);

    public Double findTrackingMin(String pidCard);
    public Double findTrackingMax(String pidCard);


}