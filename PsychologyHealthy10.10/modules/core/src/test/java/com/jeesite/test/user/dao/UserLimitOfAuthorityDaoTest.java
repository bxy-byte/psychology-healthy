package com.jeesite.test.user.dao;

import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import com.jeesite.modules.user.entity.UserLimitOfAuthority;
import com.jeesite.test.ApplicationTest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

/**
 * @program: PsychologyHealthy
 * @description: 用户权限测试类
 * @author: ztf
 * @create: 2024-04-25 10:26
 **/
@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTest.class)
public class UserLimitOfAuthorityDaoTest {
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;

    @Test
    public void findLimitsByLoginCode(){
        List<String> result = userLimitOfAuthorityDao.findLimitsByLoginCode("部门123");
        Integer size = result.size();
        System.out.println(size);
    }
}
