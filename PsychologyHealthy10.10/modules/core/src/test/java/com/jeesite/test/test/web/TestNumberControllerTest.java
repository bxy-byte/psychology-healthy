//package com.jeesite.test.test.web;
//
//import com.jeesite.modules.test.entity.TestNumber;
//import com.jeesite.modules.test.service.TestNumberExportService;
//import com.jeesite.modules.test.service.TestNumberService;
//import com.jeesite.modules.test.web.TestNumberController;
//import com.jeesite.test.ApplicationTest;
//import org.apache.tomcat.util.http.fileupload.FileItem;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.mock.web.MockMultipartFile;
//import org.springframework.test.context.junit4.SpringRunner;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.multipart.commons.CommonsMultipartFile;
//
//import javax.print.attribute.standard.Fidelity;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.sql.*;
//import java.util.List;
//
///**
// * @program: PsychologyHealthy
// * @description:
// * @author: ztf
// * @create: 2024-04-25 16:23
// **/
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = ApplicationTest.class)
//public class TestNumberControllerTest {
//    @Autowired
//    private TestNumberController testNumberController;
//    @Autowired
//    private TestNumberService testNumberService;
//    @Autowired
//    private TestNumberExportService testNumberExportService;
//
//    @Test
//    public void insertTestNumberInfomation(){
//        String name = "第shi次";
//        testNumberController.insertTestNumberInformation(name,"depart1;depart2","部门一；部门二");
//    }
//
//    @Test
//    public void export(){
//        String path = "F:\\";
//        testNumberExportService.export(path);
//    }
//
//    @Test
//    public void importCSVFile() throws IOException {
//        String path = "F:\\任务列表_test_number.csv";
//        MultipartFile multipartFile = convert(path);
//        testNumberExportService.importCSVFile(multipartFile);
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
//
//    @Test
//    public void test1(){
//        // 数据库连接信息
//        String url = "jdbc:mysql://47.94.244.77:3306/mental";
//        String user = "root";
//        String password = "5tgb6yhn@.";
//
//        // 要查询的表名
//        String tableName = "test_number";
//
//        try {
//            // 加载数据库驱动程序
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            // 建立数据库连接
//            Connection conn = DriverManager.getConnection(url, user, password);
//
//            // 获取数据库元数据
//            DatabaseMetaData metaData = conn.getMetaData();
//
//            // 查询表的列信息
//            ResultSet resultSet = metaData.getColumns(null, null, tableName, null);
//
//            // 统计列数
//            int columnCount = 0;
//            while (resultSet.next()) {
//                columnCount++;
//            }
//
//            // 输出列数
//            System.out.println("表 " + tableName + " 共有 " + columnCount + " 个字段。");
//
//            // 关闭连接
//            conn.close();
//        } catch (ClassNotFoundException | SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Test
//    public void findTestNumbersByPidCard(){
//        String pidcard = "2023032003";
//        List<TestNumber> result = testNumberController.findTestNumbersByPidCard(pidcard);
//        System.out.println(result);
//    }
//
//}
