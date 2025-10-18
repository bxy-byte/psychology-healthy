package com.jeesite.modules.user.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.user.entity.UserLimitOfAuthority;
import com.jeesite.modules.user.dao.UserLimitOfAuthorityDao;

/**
 * 账号数据权限Service
 * @author YWJ
 * @version 2024-04-25
 */
@Service
public class UserLimitOfAuthorityService extends CrudService<UserLimitOfAuthorityDao, UserLimitOfAuthority> {
	
	/**
	 * 获取单条数据
	 * @param userLimitOfAuthority
	 * @return
	 */
	@Override
	public UserLimitOfAuthority get(UserLimitOfAuthority userLimitOfAuthority) {
		return super.get(userLimitOfAuthority);
	}
	
	/**
	 * 查询分页数据
	 * @param userLimitOfAuthority 查询条件
	 * @param userLimitOfAuthority page 分页对象
	 * @return
	 */
	@Override
	public Page<UserLimitOfAuthority> findPage(UserLimitOfAuthority userLimitOfAuthority) {
		return super.findPage(userLimitOfAuthority);
	}
	
	/**
	 * 查询列表数据
	 * @param userLimitOfAuthority
	 * @return
	 */
	@Override
	public List<UserLimitOfAuthority> findList(UserLimitOfAuthority userLimitOfAuthority) {
		return super.findList(userLimitOfAuthority);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param userLimitOfAuthority
	 */
	@Override
	@Transactional
	public void save(UserLimitOfAuthority userLimitOfAuthority) {
		super.save(userLimitOfAuthority);
	}
	
	/**
	 * 更新状态
	 * @param userLimitOfAuthority
	 */
	@Override
	@Transactional
	public void updateStatus(UserLimitOfAuthority userLimitOfAuthority) {
		super.updateStatus(userLimitOfAuthority);
	}
	
	/**
	 * 删除数据
	 * @param userLimitOfAuthority
	 */
	@Override
	@Transactional
	public void delete(UserLimitOfAuthority userLimitOfAuthority) {
		super.delete(userLimitOfAuthority);
	}
	
}