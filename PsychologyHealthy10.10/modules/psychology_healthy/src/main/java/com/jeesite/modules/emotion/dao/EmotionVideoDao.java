package com.jeesite.modules.emotion.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.emotion.entity.EmotionVideo;
import com.jeesite.modules.subject.entity.EmotionSubject;
import com.jeesite.modules.subject.entity.SubjectInformation;
import com.jeesite.modules.subject.entity.VideoSubject;

import java.util.List;

/**
 * emotion_videoDAO接口
 *
 * @author ztf
 * @version 2024-03-04
 */
@MyBatisDao
public interface EmotionVideoDao extends CrudDao<EmotionVideo> {

    public Integer getTheNumberOfInvalidVideos(String type, String gender, String startDate, String endDate, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public void updateEmotionVideoByPidCard(String videoName, String videoPath, String nirVideoFilePath, int videoSize, String oldVideoId,String newVideoId);

    public void insertIntoEmotionVideo(String videoName, String videoPath, String videoSize, String pidCard, String nir_video_path, String testNumber, String testNumberName);

    public String findInvalidVideoByPidCard(String pidCard);

    public List<VideoSubject> findInformationByInvalidVideo(String type, String gender, String startDate, String endDate, String startAge, String endAge, List<String> positions, Integer size, List<String> testNumbers);

    public EmotionVideo findVideoPathByPidCard(String videoId);

    public void deleteVideoIdFromEmotionVideo(String videoId);

    public List<VideoSubject> findVideoStatusByDate(String startDate,String endDate,List<String> positions,String testnumber);

    public List<String> findListOfTestingPersonnelPidCard(String testNumber);

    public List<VideoSubject> findListOfAllPerson(List<String> departments);

    public List<VideoSubject> findListOfTestingPersonnel(String testnumber);

    public EmotionVideo findEmotionVideoByVideoId(String videoId);
}