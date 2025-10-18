package com.jeesite.modules.user.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.user.entity.UserLimitOfAuthority;

import java.util.List;

/**
 * 账号数据权限DAO接口
 *
 * @author YWJ
 * @version 2024-04-25
 */
@MyBatisDao
public interface UserLimitOfAuthorityDao extends CrudDao<UserLimitOfAuthority> {
    public List<String> findLimitsByLoginCode(String loginCode);

    public void insertUserLimit(String loginCode, String limitOfAuthority, String limitOfAuthorityName);

	public void deleteLimitByUpdate(String loginCode);

    public String findTestNameByTestNumber(String testNumber,String loginCode);
}