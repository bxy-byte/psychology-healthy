package com.jeesite.modules.face.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.face.entity.FaceInformation;

/**
 * face_informationDAO接口
 *
 * @author ztf
 * @version 2024-03-29
 */
@MyBatisDao
public interface FaceInformationDao extends CrudDao<FaceInformation> {
    void insertInfo(String id, float faceX, float faceY, float roll);

    void updateInfo(String id, float faceX, float faceY, float roll);
    String findInfo (String id);
    Float findRoll (String id);
    Float  findX(String id);
    Float  findY(String id);
}