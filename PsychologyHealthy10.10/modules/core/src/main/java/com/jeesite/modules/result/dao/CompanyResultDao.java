package com.jeesite.modules.result.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.result.entity.CompanyResult;
import com.jeesite.modules.sys.entity.Company;

import java.util.List;

/**
 * 公司表DAO接口
 *
 * @author dhx
 * @version 2024-05-11
 */
@MyBatisDao
public interface CompanyResultDao extends CrudDao<CompanyResult> {
    public List<CompanyResult> findCompanyForm();

    public void batchSave(CompanyResult companyResult);

    public void batchUpdate(CompanyResult companyResult);

    public List<Company> findResultByCompanyCode(String companyCode);

}