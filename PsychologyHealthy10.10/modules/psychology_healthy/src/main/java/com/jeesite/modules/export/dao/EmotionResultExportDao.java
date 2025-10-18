package com.jeesite.modules.export.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.export.entity.EmotionResultExport;

import java.util.List;

/**
 * emotion_resultDAO接口
 * @author szj
 * @version 2024-05-16
 */
@MyBatisDao
public interface EmotionResultExportDao extends CrudDao<EmotionResultExport> {
    public List<EmotionResultExport> findEmotionResult();
    public void insertIntoEmotionResult(EmotionResultExport emotionResultExport);
    public void updateEmotionResult(EmotionResultExport emotionResultExport);
    public List<EmotionResultExport> findEmotionResultByVideoId(String videoId);
}