package com.jeesite.test;

import com.jeesite.modules.emotion.dao.EmotionResultDao;
import com.jeesite.modules.emotion.entity.EightIndicators;
import com.jeesite.modules.emotion.entity.StatisticalData;
import com.jeesite.modules.emotion.service.EmotionResultService;
import com.jeesite.modules.emotion.web.EmotionResultController;
import com.jeesite.modules.result.dao.ResultInformationDao;
import com.jeesite.modules.result.entity.ResultInformation;
import com.jeesite.modules.subject.dao.SubjectInformationDao;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.PersonnelManagement;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.subject.web.PdfExporter;
import com.jeesite.modules.subject.web.ResultExportController;
import com.jeesite.modules.subject.web.SubjectInformationController;
import com.jeesite.modules.sys.entity.Company;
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
public class SubjectInformationTest {

    @Autowired
    private SubjectInformationController subjectInformationController;
    @Autowired
    private SubjectInformationDao subjectInformationDao;
    @Autowired
    private PdfExporter pdfExporter;
    @Autowired
    private EmotionResultController emotionResultController;
    @Autowired
    private EmotionResultService emotionResultService;
    @Autowired
    private EmotionResultDao emotionResultDao;
    @Autowired
    private ResultInformationDao resultInformationDao;
    @Autowired
    private ResultExportController resultExportController;

    @Test
    public void getSuggestionText() {
        Integer type = 2;
        Integer time =5;
        String num = pdfExporter.getSuggestionText2(3);
        System.out.println(num);

    }

//    public void upAge() {
//        subjectInformationController.upAge();
//        System.out.println(1);
//    }   @Test


    @Test
    public void findT() {
        Integer time = 12;
        List<StatisticalData> result = emotionResultController.findTwelveTestingInformation(time);
        System.out.println(result);
    }

//    @Test
//    public void findTT() {
//        List<StatisticalData> result = emotionResultService.findTwelveTestingInformation();
//        System.out.println(result);
//    }

//    @Test
//    public void findPersonInformation() {
//        List<PersonnelManagement> result = subjectInformationController.findPersonInformation("19991102");
//        System.out.println(result);
//    }

    @Test
    public void findAllNumByTestNumber(){
        List<String> po = new ArrayList<>();
        po.add("department1001");
        po.add("department2001");
        List<ResultInformation> num = resultInformationDao.findResultInformationByLevel(0,po,0,po,"","美羊羊","","null", 0L, 0L);
        System.out.println(num);
    }

    @Test
    public void importCSVfile() throws IOException {
        List<MultipartFile> list = new ArrayList<>();
        String path = "D:\\project123\\mysql\\情绪视频_emotion_video.csv";
        MultipartFile multipartFile = convert(path);
        list.add(multipartFile);
        resultExportController.importDatabaseData(list);
        System.out.println("success!");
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
    public void findInfoBytRangTime(){
        List<String> tests = new ArrayList<>();
        List<String> departments = new ArrayList<>();
        departments.add("department1001");
        Integer e =  subjectInformationDao.findInfoNumberByType("2020-03-01","2024-06-26","part",departments,tests.size(),tests,"null","null","null");
        System.out.println("1");
    }

    @Test
    public void requestAllModeling(){
        Company company = new Company();
        company.setCompanyCode("department1");
        company.setCompanyName("department1001");
        subjectInformationController.requestAllModeling(company);
        System.out.println("success");
    }



}
