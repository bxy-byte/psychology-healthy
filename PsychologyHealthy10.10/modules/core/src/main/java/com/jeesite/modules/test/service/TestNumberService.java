package com.jeesite.modules.test.service;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.jeesite.modules.sys.utils.CsvOperationUtils;
import com.jeesite.modules.sys.utils.FileUploadUtils;
import com.jeesite.modules.test.entity.TestNumberExport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jeesite.common.entity.Page;
import com.jeesite.common.service.CrudService;
import com.jeesite.modules.test.entity.TestNumber;
import com.jeesite.modules.test.dao.TestNumberDao;
import org.springframework.web.multipart.MultipartFile;

/**
 * 测试编码Service
 * @author YWJ
 * @version 2024-04-25
 */
@Service
public class TestNumberService extends CrudService<TestNumberDao, TestNumber> {
	@Autowired
	private TestNumberDao testNumberDao;
	/**
	 * 获取单条数据
	 * @param testNumber
	 * @return
	 */
	@Override
	public TestNumber get(TestNumber testNumber) {
		return super.get(testNumber);
	}
	
	/**
	 * 查询分页数据
	 * @param testNumber 查询条件
	 * @param testNumber page 分页对象
	 * @return
	 */
	@Override
	public Page<TestNumber> findPage(TestNumber testNumber) {
		return super.findPage(testNumber);
	}
	
	/**
	 * 查询列表数据
	 * @param testNumber
	 * @return
	 */
	@Override
	public List<TestNumber> findList(TestNumber testNumber) {
		return super.findList(testNumber);
	}
	
	/**
	 * 保存数据（插入或更新）
	 * @param testNumber
	 */
	@Override
	@Transactional
	public void save(TestNumber testNumber) {
		super.save(testNumber);
	}
	
	/**
	 * 更新状态
	 * @param testNumber
	 */
	@Override
	@Transactional
	public void updateStatus(TestNumber testNumber) {
		super.updateStatus(testNumber);
	}
	
	/**
	 * 删除数据
	 * @param testNumber
	 */
	@Override
	@Transactional
	public void delete(TestNumber testNumber) {
		super.delete(testNumber);
	}

	public long insertBatch(List<TestNumber> testNumbers, Integer batchSize){
		return testNumberDao.insertBatch(testNumbers, batchSize);
	}

}