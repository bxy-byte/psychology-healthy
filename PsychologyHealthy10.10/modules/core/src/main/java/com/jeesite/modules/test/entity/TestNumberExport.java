package com.jeesite.modules.test.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;
import com.univocity.parsers.annotations.Parsed;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @program: PsychologyHealthy
 * @description: 任务列表导出
 * @author: ztf
 * @create: 2024-05-11 20:39
 **/
@Table(name="test_number", alias="a", label="测试编码信息", columns={
        @Column(name="test_number", attrName="testNumber", label="测试编码", isPK=true),
        @Column(name="test_number_name", attrName="testNumberName", label="测试名字", queryType= QueryType.LIKE),
        @Column(name="created_at", attrName="createdAt", label="创建时间"),
        @Column(name="departments", attrName="departments", label="任务所选部别编码"),
        @Column(name="departments_name", attrName="departmentsName", label="任务所选部别名称"),
}, orderBy="a.test_number DESC"
)
public class TestNumberExport extends DataEntity<TestNumberExport> {
    private static final long serialVersionUID = 1L;
    @Parsed(field = "testNumber")
    private String testNumber;		// 测试编码
    @Parsed(field = "testNumberName")
    private String testNumberName;		// 测试名字
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Parsed(field = "createdAt")
    private String createdAt;		// 创建时间
    @Parsed(field = "departments")
    private String departments;
    @Parsed(field = "departmentsName")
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

    public String getTestNumber() {
        return testNumber;
    }

    public void setTestNumber(String testNumber) {
        this.testNumber = testNumber;
    }

    public String getTestNumberName() {
        return testNumberName;
    }

    public void setTestNumberName(String testNumberName) {
        this.testNumberName = testNumberName;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
