package com.jeesite.modules.result.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.result.entity.UsersResult;

import java.util.List;

/**
 * 用户表DAO接口
 * @author dhx
 * @version 2024-05-11
 */
@MyBatisDao
public interface UsersResultDao extends CrudDao<UsersResult> {
    public List<UsersResult> findUserForm();
    public void batchUserSave(UsersResult usersResult);
    public void batchUserUpdate(UsersResult usersResult);
    public List<UsersResult> findResultByUserCode(String userCode);
}