package com.jeesite.test.test.dao;

import com.jeesite.modules.test.dao.TestNumberDao;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;
import com.jeesite.test.ApplicationTest;
import jline.internal.TestAccessible;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

/**
 * @program: PsychologyHealthy
 * @description: 测试编码
 * @author: ztf
 * @create: 2024-04-25 11:42
 **/
@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationTest.class)
public class TestNumberDaoTest {
    @Autowired
    private TestNumberDao testNumberDao;
    @Autowired
    private UserLimitOfAuthorityDao userLimitOfAuthorityDao;
    @Test
    public void findTestNumberByLimit(){
        List<String> tests = userLimitOfAuthorityDao.findLimitsByLoginCode("部门一账号_fexx");
        List<TestNumber> result = testNumberDao.findTestNumberByLimit(tests.size(),tests);
        System.out.println(result);
    }
}
