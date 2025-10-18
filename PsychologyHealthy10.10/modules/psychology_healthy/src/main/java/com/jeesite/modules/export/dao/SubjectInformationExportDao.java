package com.jeesite.modules.export.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.export.entity.SubjectInformationExport;

import java.util.List;

/**
 * subject_informationDAO接口
 * @author ztf
 * @version 2024-05-16
 */
@MyBatisDao
public interface SubjectInformationExportDao extends CrudDao<SubjectInformationExport> {
    public List<SubjectInformationExport> findSubjectInformation();
    public void insertSubjectInformation(SubjectInformationExport subjectInformationExport);
    public void updateSubjectInformation(SubjectInformationExport subjectInformationExport);
    public List<SubjectInformationExport> findSubjectInformationByPidCard(String pidCard);
}