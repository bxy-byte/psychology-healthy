/**
 * Copyright (c) 2013-Now http://jeesite.com All rights reserved.
 * No deletion without permission, or be held responsible to law.
 */
package com.jeesite.modules.sys.dao;

import java.util.List;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.sys.entity.EmpUser;
import com.jeesite.modules.sys.entity.Employee;
import com.jeesite.modules.sys.entity.Role;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

/**
 * 员工管理DAO接口
 * @author ThinkGem
 * @version 2017-03-25
 */
@MyBatisDao
@ConditionalOnProperty(name="user.enabled", havingValue="true", matchIfMissing=true)
public interface EmpUserDao extends CrudDao<EmpUser> {

	/**
	 * 查询全部用户，仅返回基本信息
	 */
	List<EmpUser> findUserList(EmpUser empUser);
	
	/**
	 * 根据部门编码查询用户，仅返回基本信息
	 */
	List<EmpUser> findUserListByOfficeCodes(EmpUser empUser);
	
	/**
	 * 根据角色编码查询用户，仅返回基本信息
	 */
	List<EmpUser> findUserListByRoleCodes(EmpUser empUser);
	
	/**
	 * 根据岗位编码查询用户，仅返回基本信息
	 */
	List<EmpUser> findUserListByPostCodes(EmpUser empUser);

	public String findRoleCodeByUserCodes(String userCode);

	List<EmpUser> findEmpUserByLevel(Integer pageNo, List<String> companyCodes,String refName,String loginCode);

	Integer findEmpUserNoByLevel(List<String> companyCodes,String refName,String loginCode);

	public void insertRoleInfo(String userCode,String roleCode);

	/**
	* @Description: 返回角色列表
	* @param  :
	* @return: java.util.List<com.jeesite.modules.sys.entity.Role>
	* @Author: ztf
	* @Date: 2024/4/26 11:42
	*/
	List<Role> findUserRole();

	public List<String> findLoginCode();

	public Employee findEmployeeByEmpUser(String empCode);

	public void updateUserRoleByUserCode(String userCode,String roleCode);
	public void deleteByEmpCode(String empCode);
	public void deleteByUserCode(String userCode);
	public void deleteByUserCode2(String userCode);

}