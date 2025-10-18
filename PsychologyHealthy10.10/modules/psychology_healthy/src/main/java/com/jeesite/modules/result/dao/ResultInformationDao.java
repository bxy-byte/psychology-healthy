package com.jeesite.modules.result.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.result.entity.ResultInformation;

import java.util.List;

/**
 * emotion_subjectDAO接口
 * @author ztf
 * @version 2024-05-13
 */
@MyBatisDao
public interface ResultInformationDao extends CrudDao<ResultInformation> {
	public List<ResultInformation> findResultInformationByLevel(Integer pageNo, List<String> positions, Integer size, List<String> testNumbers,String gender,String pname,String pidcard,String age,Long alarmStatus,Long psychologyStatus);
}