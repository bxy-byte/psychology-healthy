//package com.jeesite.test.Service;
//
//import com.jeesite.modules.result.service.CompanyResultService;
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
//public class CompanyServiceTest {
//    @Autowired
//    private CompanyResultService companyResultService;
//    @Autowired
//    private EmployeeResultService employeeResultService;
//    @Autowired
//    private UsersResultService usersResultService;
//
//
//    @Test
//    public void export(){
//        String path = "E:\\";
//        companyResultService.exportCompany(path);
//    }
//    @Test
//    public void importEmpUsers() throws IOException {
//        String path = "E:\\公司信息_js_sys_user.csv";
//        MultipartFile multipartFile = convert(path);
//        companyResultService.importCompany(multipartFile);
//    }
//    public static MultipartFile convert(String filePath) throws IOException {
//        File file = new File(filePath);
//        FileInputStream input = new FileInputStream(file);
//        byte[] bytes = new byte[(int) file.length()];
//        input.read(bytes);
//        input.close();
//        return new MockMultipartFile(file.getName(), file.getName(), null, bytes);
//    }
//
//    @Test
//    public void exportEmployee(){
//        String path = "E:\\";
//        employeeResultService.exportEmployee(path);
//    }
//
//    @Test
//    public void importEmployee() throws IOException {
//        String path = "E:\\Employee信息_js_sys_user.csv";
//        MultipartFile multipartFile = convert(path);
//        employeeResultService.importEmployee(multipartFile);
//    }
//
//    @Test
//    public void exportUser(){
//        String path = "E:\\";
//        usersResultService.exportUser(path);
//    }
//
//    @Test
//    public void importUser() throws IOException {
//        String path = "E:\\刘.jpg";
//        MultipartFile multipartFile = convert(path);
//        String filePath = "E:\\文件名123.jpg"; // 指定路径和文件名
//        try {
//            multipartFile.transferTo(new File(filePath)); // 存储文件到指定路径
//        } catch (IOException e) {
//            e.printStackTrace();
//            // 处理存储文件时的异常
//        }
//    }
//}
