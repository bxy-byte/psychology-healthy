package com.jeesite.modules.emotion.service;

import java.util.List;

import com.jeesite.modules.emotion.dao.EmotionResultDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.emotion.entity.EmotionParam;
import com.jeesite.modules.emotion.dao.EmotionParamDao;

/**
 * emotion_paramService
 * @author ztf
 * @version 2024-03-04
 */
@Service
public class EmotionParamService extends CrudService<EmotionParamDao, EmotionParam> {
	@Autowired
	private EmotionParamDao emotionParamDao;
	/**
	 * 获取单条数据
	 * @param emotionParam
	 * @return
	 */
	@Override
	public EmotionParam get(EmotionParam emotionParam) {
		return super.get(emotionParam);
	}
	
	/**
	 * 查询分页数据
	 * @param emotionParam 查询条件
	 * @param emotionParam page 分页对象
	 * @return
	 */
	@Override
	public Page<EmotionParam> findPage(EmotionParam emotionParam) {
		return super.findPage(emotionParam);
	}
	
	/**
	 * 查询列表数据
	 * @param emotionParam
	 * @return
	 */
	@Override
	public List<EmotionParam> findList(EmotionParam emotionParam) {
		return super.findList(emotionParam);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param emotionParam
	 */
	@Override
	@Transactional
	public void save(EmotionParam emotionParam) {
		super.save(emotionParam);
	}
	
	/**
	 * 更新状态
	 * @param emotionParam
	 */
	@Override
	@Transactional
	public void updateStatus(EmotionParam emotionParam) {
		super.updateStatus(emotionParam);
	}
	
	/**
	 * 删除数据
	 * @param emotionParam
	 */
	@Override
	@Transactional
	public void delete(EmotionParam emotionParam) {
		super.delete(emotionParam);
	}

	public List<EmotionParam> findIndicators() {
		List<EmotionParam> result = emotionParamDao.findIndicators();
		return result;
	}
	
}