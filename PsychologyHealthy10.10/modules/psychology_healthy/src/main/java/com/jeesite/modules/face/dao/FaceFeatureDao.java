package com.jeesite.modules.face.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.face.entity.FaceFeature;

/**
 * face_featureDAO接口
 * @author ZTF
 * @version 2024-03-29
 */
@MyBatisDao
public interface FaceFeatureDao extends CrudDao<FaceFeature> {
	
}