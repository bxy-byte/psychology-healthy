package com.jeesite.modules.result.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.result.entity.ResultInformation;
import com.jeesite.modules.result.dao.ResultInformationDao;

/**
 * emotion_subjectService
 * @author ztf
 * @version 2024-05-13
 */
@Service
public class ResultInformationService extends CrudService<ResultInformationDao, ResultInformation> {
	
	/**
	 * 获取单条数据
	 * @param resultInformation
	 * @return
	 */
	@Override
	public ResultInformation get(ResultInformation resultInformation) {
		return super.get(resultInformation);
	}
	
	/**
	 * 查询分页数据
	 * @param resultInformation 查询条件
	 * @param resultInformation page 分页对象
	 * @return
	 */
	@Override
	public Page<ResultInformation> findPage(ResultInformation resultInformation) {
		return super.findPage(resultInformation);
	}
	
	/**
	 * 查询列表数据
	 * @param resultInformation
	 * @return
	 */
	@Override
	public List<ResultInformation> findList(ResultInformation resultInformation) {
		return super.findList(resultInformation);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param resultInformation
	 */
	@Override
	@Transactional
	public void save(ResultInformation resultInformation) {
		super.save(resultInformation);
	}
	
	/**
	 * 更新状态
	 * @param resultInformation
	 */
	@Override
	@Transactional
	public void updateStatus(ResultInformation resultInformation) {
		super.updateStatus(resultInformation);
	}
	
	/**
	 * 删除数据
	 * @param resultInformation
	 */
	@Override
	@Transactional
	public void delete(ResultInformation resultInformation) {
		super.delete(resultInformation);
	}
	
}