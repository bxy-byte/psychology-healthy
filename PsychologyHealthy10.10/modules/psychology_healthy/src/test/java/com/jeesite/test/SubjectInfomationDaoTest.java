//package com.jeesite.test;
//
//import com.jeesite.modules.subject.dao.SubjectInformationDao;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringRunner;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = ApplicationTest.class)
//public class SubjectInfomationDaoTest {
//    @Autowired
//    private SubjectInformationDao subjectInformationDao;
//
//    @Test
//    public void test(){
//        List<String> departments = new ArrayList<>();
//        List<String> testNumbers = new ArrayList<>();
//        departments.add("department1001");
//        testNumbers.add("1102");
////        subjectInformationDao.findSubjectInformationNoByLevel(departments, testNumbers.size(), testNumbers);
//        System.out.println("succ");
//    }
//
//    @Test
//    public void updateInfo(){
//        byte[] fe = null;
//        subjectInformationDao.updateInfo("xiaotf",15,"男","4563574","department1001","部门一小组一","paths.get(0)","paths.get(0)",fe);
//        System.out.println("success!");
//    }
//}
