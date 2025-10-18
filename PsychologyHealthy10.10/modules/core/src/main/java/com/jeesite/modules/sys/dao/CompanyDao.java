/**
 * Copyright (c) 2013-Now http://jeesite.com All rights reserved.
 * No deletion without permission, or be held responsible to law.
 */
package com.jeesite.modules.sys.dao;

import com.jeesite.common.dao.TreeDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.sys.entity.Company;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import java.util.List;

/**
 * 公司管理DAO接口
 * @author ThinkGem
 * @version 2017-03-12
 */
@MyBatisDao
@ConditionalOnProperty(name="user.enabled", havingValue="true", matchIfMissing=true)
public interface CompanyDao extends TreeDao<Company> {
    public List<Company> findCompanyByUserLevel(List<String> companyCodes);
    public Integer findMinLevel();
    public Company findCompanyByCompanyCode(String companyCode);
    public List<String> findAllCompanyCode();

    public List<String>findTwoLevel();
     public List<String>findThreeLevel(String parentCode);

    public String findCompanyName(String companyName);
}