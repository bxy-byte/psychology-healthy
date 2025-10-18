package com.jeesite.modules.face.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.face.entity.FaceFeature;
import com.jeesite.modules.face.dao.FaceFeatureDao;

/**
 * face_featureService
 * @author ZTF
 * @version 2024-03-29
 */
@Service
public class FaceFeatureService extends CrudService<FaceFeatureDao, FaceFeature> {
	
	/**
	 * 获取单条数据
	 * @param faceFeature
	 * @return
	 */
	@Override
	public FaceFeature get(FaceFeature faceFeature) {
		return super.get(faceFeature);
	}
	
	/**
	 * 查询分页数据
	 * @param faceFeature 查询条件
	 * @param faceFeature page 分页对象
	 * @return
	 */
	@Override
	public Page<FaceFeature> findPage(FaceFeature faceFeature) {
		return super.findPage(faceFeature);
	}
	
	/**
	 * 查询列表数据
	 * @param faceFeature
	 * @return
	 */
	@Override
	public List<FaceFeature> findList(FaceFeature faceFeature) {
		return super.findList(faceFeature);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param faceFeature
	 */
	@Override
	@Transactional
	public void save(FaceFeature faceFeature) {
		super.save(faceFeature);
	}
	
	/**
	 * 更新状态
	 * @param faceFeature
	 */
	@Override
	@Transactional
	public void updateStatus(FaceFeature faceFeature) {
		super.updateStatus(faceFeature);
	}
	
	/**
	 * 删除数据
	 * @param faceFeature
	 */
	@Override
	@Transactional
	public void delete(FaceFeature faceFeature) {
		super.delete(faceFeature);
	}
	
}