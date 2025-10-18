//package com.jeesite.test;
//
//import com.jeesite.modules.sys.dao.EmpUserDao;
//import com.jeesite.modules.sys.service.UserService;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.context.junit4.SpringRunner;
//
///**
// * @program: PsychologyHealthy
// * @description:
// * @author: ztf
// * @create: 2024-04-23 17:08
// **/
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = ApplicationTest.class)
//public class EmpUserTest {
//
//    @Autowired
//    private EmpUserDao empUserDao;
//    @Autowired
//    private UserService userService;
//    @Test
//    public void test(){
//        String user = "Ztf";
//        String code = "111";
//        empUserDao.insertRoleInfo(user,code);
//        System.out.println("success");
//    }
//
//    @Test
//    public void test2(){
//        userService.updatePassword("test_ghyc","12345678");
//        System.out.println("success");
//    }
//}
