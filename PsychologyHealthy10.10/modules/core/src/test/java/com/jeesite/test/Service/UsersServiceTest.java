//package com.jeesite.test.Service;
//
//import com.jeesite.modules.result.service.UsersResultService;
//import com.jeesite.test.ApplicationTest;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.mock.web.MockMultipartFile;
//import org.springframework.test.context.junit4.SpringRunner;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.BufferedReader;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.io.File;
//
//import java.io.FileReader;
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = ApplicationTest.class)
//public class UsersServiceTest {
//
//    @Autowired
//    private UsersResultService usersResultService;
//    @Test
//    public void export(){
//        String path = "C:\\Lizike\\481\\导出文件";
//        usersResultService.exportUser(path);
//    }
//    @Test
//    public void importEmpUsers() throws IOException {
//        String path = "C:\\Lizike\\481\\导出文件\\用户信息_js_sys_user.csv";
//        MultipartFile multipartFile = convert(path);
//        usersResultService.importEmpUsers(multipartFile);
//    }
//    public static MultipartFile convert(String filePath) throws IOException {
//        File file = new File(filePath);
//        FileInputStream input = new FileInputStream(file);
//        byte[] bytes = new byte[(int) file.length()];
//        input.read(bytes);
//        input.close();
//        return new MockMultipartFile(file.getName(), file.getName(), null, bytes);
//    }
////    public static String read1(String filePath) throws IOException {
////        StringBuilder content = new StringBuilder();
////
////        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
////            String line;
////            while ((line = reader.readLine()) != null) {
////                content.append(line).append("\n");
////            }
////        }
////
////        return content.toString();
////    }
//}
