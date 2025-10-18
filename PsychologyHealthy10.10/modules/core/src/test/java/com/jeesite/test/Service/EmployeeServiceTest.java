//package com.jeesite.test.Service;
//
//import com.jeesite.modules.result.service.EmployeeResultService;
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
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = ApplicationTest.class)
//public class EmployeeServiceTest {
//
//    @Autowired
//    private EmployeeResultService employeeResultService;
//    @Test
//    public void export(){
//        String path = "C:\\Lizike\\481\\导出文件";
//        employeeResultService.exportEmployee(path);
//    }
//    @Test
//    public void importEmpUsers() throws IOException {
//        String path = "C:\\Lizike\\481\\导出文件\\Employee信息_js_sys_user.csv";
//        MultipartFile multipartFile = convert(path);
//        employeeResultService.importEmployee(multipartFile);
//    }
//    public static MultipartFile convert(String filePath) throws IOException {
//        File file = new File(filePath);
//        FileInputStream input = new FileInputStream(file);
//        byte[] bytes = new byte[(int) file.length()];
//        input.read(bytes);
//        input.close();
//        return new MockMultipartFile(file.getName(), file.getName(), null, bytes);
//    }
//}
