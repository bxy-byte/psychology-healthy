package com.jeesite.modules.test.dao;

import com.jeesite.common.dao.CrudDao;
import com.jeesite.common.mybatis.annotation.MyBatisDao;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.test.entity.TestNumberExport;
import org.apache.ibatis.executor.BatchResult;

import java.util.List;

/**
 * @program: PsychologyHealthy
 * @description:
 * @author: ztf
 * @create: 2024-05-11 20:47
 **/
@MyBatisDao
public interface TestNumberExportDao extends CrudDao<TestNumberExport> {

}
