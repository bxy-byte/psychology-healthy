package com.jeesite.test;

import com.jeesite.modules.sys.entity.EmpUser;
import com.jeesite.modules.sys.entity.Employee;
import com.jeesite.modules.sys.service.support.EmpUserServiceSupport;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * @program: PsychologyHealthy
 * @description:
 * @author: ztf
 * @create: 2024-04-24 20:15
 **/
@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTest.class)
public class EmpUserServiceSupportTest {
    @Autowired
    private EmpUserServiceSupport empUserServiceSupport;

    @Test
    public void save(){
        EmpUser empUser = new EmpUser();
        empUser.setUserCode("部门四6_slu7");
        Employee employee = new Employee();
        empUser.setEmployee(employee);
        empUserServiceSupport.save(empUser);
    }
}
