package com.jeesite.modules.test.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;
import com.univocity.parsers.annotations.Parsed;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 测试编码Entity
 * @author YWJ
 * @version 2024-04-25
 */
@Table(name="test_number", alias="a", label="测试编码信息", columns={
		@Column(name="test_number", attrName="testNumber", label="测试编码", isPK=true),
		@Column(name="test_number_name", attrName="testNumberName", label="测试名字", queryType=QueryType.LIKE),
		@Column(name="created_at", attrName="createdAt", label="创建时间"),
		@Column(name="departments", attrName="departments", label="任务所选部别编码"),
		@Column(name="departments_name", attrName="departmentsName", label="任务所选部别名称"),
	}, orderBy="a.test_number DESC"
)
public class TestNumber extends DataEntity<TestNumber> {

	private static final long serialVersionUID = 1L;
	@Parsed(field = "testNumber")
	private String testNumber;		// 测试编码
	@Parsed(field = "testNumberName")
	private String testNumberName;		// 测试名字
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Parsed(field = "createdAt")
	private Date createdAt;		// 创建时间

	private String departments;

	private String departmentsName;

	public String getDepartments() {
		return departments;
	}

	public void setDepartments(String departments) {
		this.departments = departments;
	}

	public String getDepartmentsName() {
		return departmentsName;
	}

	public void setDepartmentsName(String departmentsName) {
		this.departmentsName = departmentsName;
	}

	public TestNumber() {
		this(null);
	}
	
	public TestNumber(String id){
		super(id);
	}
	
	public String getTestNumber() {
		return testNumber;
	}

	public void setTestNumber(String testNumber) {
		this.testNumber = testNumber;
	}
	
	@NotBlank(message="测试名字不能为空")
	@Size(min=0, max=25, message="测试名字长度不能超过 25 个字符")
	public String getTestNumberName() {
		return testNumberName;
	}

	public void setTestNumberName(String testNumberName) {
		this.testNumberName = testNumberName;
	}
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@NotNull(message="创建时间不能为空")
	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
}