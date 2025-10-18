package com.jeesite.modules.test.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.test.entity.TestNumberExport;

import java.util.List;

/**
 * 测试编码DAO接口
 *
 * @author YWJ
 * @version 2024-04-25
 */
@MyBatisDao
public interface TestNumberDao extends CrudDao<TestNumber> {
    public List<TestNumber> findTestNumberByLimit(Integer size, List<String> testNumbers);

    public void insertTestNumberInfomation(String testNumber, String testNumberName, String department, String departmentsName);

    public List<TestNumberExport> findResult();

    public List<TestNumber> findTestNumbersByPidCard(String pidCard);

    public String findDepartmentsByTestNumber(String testNumber);


}