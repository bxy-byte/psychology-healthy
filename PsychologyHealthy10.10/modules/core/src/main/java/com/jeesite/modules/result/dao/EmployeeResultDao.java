package com.jeesite.modules.result.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.result.entity.EmployeeResult;

import java.util.List;

/**
 * employ表DAO接口
 * @author dhx
 * @version 2024-05-11
 */
@MyBatisDao
public interface EmployeeResultDao extends CrudDao<EmployeeResult> {
    public List<EmployeeResult> findEmployeeForm();
    public void batchEmployeeSave(EmployeeResult employeeResult);
    public void batchEmployeeUpdate(EmployeeResult employeeResult);
    public List<EmployeeResult> findResultByEmployeeCode(String empCode);
}