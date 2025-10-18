package com.jeesite.modules.emotion.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.emotion.entity.EmotionParam;

import java.util.List;
import java.util.Map;

/**
 * emotion_paramDAO接口
 * @author ztf
 * @version 2024-03-04
 */
@MyBatisDao
public interface EmotionParamDao extends CrudDao<EmotionParam> {
    public List<EmotionParam> findIndicators();
}