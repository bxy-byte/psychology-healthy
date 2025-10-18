package com.jeesite.test;

import com.jeesite.modules.emotion.dao.EmotionResultDao;
import com.jeesite.modules.emotion.entity.*;
import com.jeesite.modules.emotion.web.EmotionResultController;
import com.jeesite.modules.export.dao.EmotionVideoExportDao;
import com.jeesite.modules.export.entity.EmotionResultExport;
import com.jeesite.modules.export.service.EmotionResultExportService;
import com.jeesite.modules.export.service.EmotionVideoExportService;
import com.jeesite.modules.export.service.SubjectInformationExportService;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.sys.entity.Company;
import com.jeesite.modules.test.service.TestNumberExportService;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTest.class)
public class EmotionResultDaoTest {
    @Autowired
    private EmotionResultDao emotionResultDao;
    @Autowired
    private EmotionResultController emotionResultController;
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
    @Autowired
    private EmotionResultExportService emotionResultExportService;
    @Autowired
    private EmotionVideoExportService emotionVideoExportService;
    @Autowired
    private SubjectInformationExportService subjectInformationExportService;

    @Autowired
    private TestNumberExportService testNumberExportService;
    @Test
    public void countTest() {
//        List<TestCount> result = emotionResultController.countTest();
//        System.out.println(result);
    }
    @Test
    public void findAllMidCount(){
        Integer time = 12;
        Integer num = emotionResultController.findAllMidCount(time);
        System.out.println(num);
    }

    @Test
    public void findEmotionResultNumberByLevel1(){
        List<String> test = new ArrayList<>();
        Company company = null;
        List<Integer> result = emotionResultController.findEmotionResultNumberByLevel("null","null","null","null","null",company,test);
        System.out.println(result);
    }

    @Test
    public void test(){
        String videoName = "李四";
        long currentTimeStamp = System.currentTimeMillis();
        videoName = videoName+String.valueOf(currentTimeStamp);
        System.out.println(videoName);
    }

    @Test
    public void getPsychologyGroupByAgeTest(){
        Integer time = 6;
        List<PsychologyStatus> result = emotionResultController.getPsychologyGroupByAge(time);
        System.out.println(result);
    }


    @Test
    public void findEmotionResultByEightIndicators() {
        Integer time = 1;
        EightIndicators result = emotionResultController.findEmotionResultByEightIndicators(time);
        System.out.println(result);
    }

    @Test
    public void countNumberByPsychology() {
        List<PsychologyStatus>  result= emotionResultController.countNumberByPsychology();
        System.out.println(result);
    }

    @Test
    public void CountTracking() {
        ZHTracking result= emotionResultController.countTracking();
        System.out.println(result);
    }

    @Test
    public void findFollowedPersonnelInformation(){
        List<EmotionSubject> concern = emotionResultController.findFollowedInformation();
        System.out.println(concern);
    }

//    @Test
//    public void findNumberOfPeopleByTracking(){
//        List<Integer> result = emotionResultController.findNumberOfPeopleByTracking("null","null","null","null","null","null");
//        System.out.println(result);
//    }

    @Test
    public void findEmotionResultNumberByLevel(){
        String level = "1";
        String type = "all";
        List<String> departments = new ArrayList<>();
        String gender = "null";
        List<String> testNumber = userLimitOfAuthorityDao.findLimitsByLoginCode("部门一账号_fexx");
//        Integer num = emotionResultDao.findDataByPsychology(level,type,departments,gender,"null","null","null","null",testNumber.size(),testNumber);
//        System.out.println(num);
    }

//    @Test
//    public void test1(){
//        Company company= new Company();
//        List<String> testNumber= new ArrayList<>();
//        List<Integer> result = emotionResultController.findEmotionResultNumberByLevel("null","null","null","null","null",company,testNumber);
//        System.out.println(result);
//    }

    @Test
    public void findDataByPsychology(){
        String level = "1";
        String type = "all";
        List<String> departments = new ArrayList<>();
        String gender = "null";
        List<String> testNumber = userLimitOfAuthorityDao.findLimitsByLoginCode("部门一账号_fexx");
        List<EmotionSubject> result = emotionResultDao.findDataByPsychology("1","all","null","null","null","null","null",departments,testNumber.size(),testNumber);
        System.out.println(result);
    }

    @Test
    public void deleteSubjectInformation(){
        List<String> list = new ArrayList<>();
        list.add("35");
        String result = emotionResultController.deleteSubjectInformation(list);
        System.out.println(result);
    }

    @Test
    public void exportEmotionResult(){
        String path = "E:\\";
        emotionResultExportService.exportEmotionResult(path);
    }

    @Test
    public void importEmotionResult() throws IOException {
        String path = "D:\\project123\\MySQL文件\\情绪结果_emotion_result.csv";
        MultipartFile multipartFile = convert(path);
        emotionResultExportService.importEmotionResultFile(multipartFile);
    }
    public static MultipartFile convert(String filePath) throws IOException {
        File file = new File(filePath);
        FileInputStream input = new FileInputStream(file);
        byte[] bytes = new byte[(int) file.length()];
        input.read(bytes);
        input.close();
        return new MockMultipartFile(file.getName(), file.getName(), null, bytes);
    }

    @Test
    public void exportEmotionVideo(){
        String path = "E:\\";
        emotionVideoExportService.exportEmotionVideo(path);
    }

    @Test
    public void importEmotionVideo() throws IOException {
        String path = "D:\\project123\\MySQL文件\\情绪视频_emotion_video.csv";
        MultipartFile multipartFile = convert(path);
        emotionVideoExportService.importEmotionVideoFile(multipartFile);
    }

    @Test
    public void importCSVFile() throws IOException{
            String path = "D:\\project123\\MySQL文件\\任务列表_test_number.csv";
            MultipartFile multipartFile = convert(path);
        testNumberExportService.importCSVFile(multipartFile);
        }

    @Test
    public void importSubjectInformation() throws IOException {
        String path = "D:\\project123\\MySQL文件\\人员列表_subject_information.csv";
        MultipartFile multipartFile = convert(path);
        subjectInformationExportService.importSubjectInformationFile(multipartFile);
    }
}
