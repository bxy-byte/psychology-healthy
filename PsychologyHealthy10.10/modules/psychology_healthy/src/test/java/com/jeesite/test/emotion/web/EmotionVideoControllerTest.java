//package com.jeesite.test.emotion.web;
//
//import com.jeesite.modules.emotion.web.EmotionVideoController;
//import com.jeesite.modules.subject.entity.VideoSubject;
//import com.jeesite.modules.test.entity.TestNumber;
//import com.jeesite.test.ApplicationTest;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.mock.web.MockMultipartFile;
//import org.springframework.test.context.junit4.SpringRunner;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.List;
//
///**
// * @program: PsychologyHealthy
// * @description: 情绪视频测试类
// * @author: ztf
// * @create: 2024-05-20 17:11
// **/
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = ApplicationTest.class)
//public class EmotionVideoControllerTest {
//    @Autowired
//    private EmotionVideoController emotionVideoController;
//
//    @Test
//    public void findVideoStatusByDate(){
//        List<VideoSubject> re = emotionVideoController.findVideoStatusByDate("1103");
//        System.out.println(re);
//    }
//
//    @Test
//    public void findListOfUntestedPersonnel(){
//        List<VideoSubject> unTestedPerson = emotionVideoController.findListOfUntestedPersonnel("1103");
//        System.out.println(unTestedPerson);
//    }
//
//    @Test
//    public void insertVideoInformation() throws IOException {
//        MultipartFile videoFile = convert("E:\\test\\正常视频.mp4");
//        MultipartFile nirVideoFile = convert("E:\\test\\红外视频.mp4");
//        TestNumber testNumber = new TestNumber();
//        testNumber.setTestNumber("1103");
//        testNumber.setTestNumberName("第三次");
//        emotionVideoController.insertVideoInformation(videoFile,nirVideoFile,"610203","张腾飞",testNumber);
//    }
//
//    @Test
//    public void updateOrInsertVideoByPidCard() throws IOException {
//        MultipartFile videoFile = convert("E:\\test\\正常视频.mp4");
//        MultipartFile nirVideoFile = convert("E:\\test\\红外视频.mp4");
//        TestNumber testNumber = new TestNumber();
//        testNumber.setTestNumber("1103");
//        testNumber.setTestNumberName("第三次");
//        emotionVideoController.updateOrInsertVideoByPidCard("张腾飞_1716452467328",nirVideoFile,videoFile,"610203","张腾飞",testNumber);
//    }
//
//    public static MultipartFile convert(String filePath) throws IOException {
//        File file = new File(filePath);
//        FileInputStream input = new FileInputStream(file);
//        byte[] bytes = new byte[(int) file.length()];
//        input.read(bytes);
//        input.close();
//        return new MockMultipartFile(file.getName(), file.getName(), null, bytes);
//    }
//}
