package com.jeesite.modules.export.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.export.entity.EmotionVideoExport;

import java.util.List;

/**
 * emotion_videoDAO接口
 * @author szj
 * @version 2024-05-16
 */
@MyBatisDao
public interface EmotionVideoExportDao extends CrudDao<EmotionVideoExport> {
    public List<EmotionVideoExport> findEmotionVideo();

    public void insertIntoEmotionVideo(EmotionVideoExport emotionVideoExport);

    public void updateEmotionVideo(EmotionVideoExport emotionVideoExport);

    public List<EmotionVideoExport> findEmotionVideoIdByVideoId(String videoId);
}