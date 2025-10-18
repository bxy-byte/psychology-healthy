package com.jeesite.modules.result.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import com.jeesite.common.entity.BaseEntity;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;
import com.univocity.parsers.annotations.Parsed;

/**
 * employ表Entity
 * @author dhx
 * @version 2024-05-11
 */
@Table(name="${_prefix}sys_employee", alias="a", label="表信息", columns={
		@Column(name="emp_code", attrName="empCode", label="员工编码", isPK=true),
		@Column(name="emp_name", attrName="empName", label="员工姓名", queryType=QueryType.LIKE),
		@Column(name="emp_name_en", attrName="empNameEn", label="员工英文名", queryType=QueryType.LIKE),
		@Column(name="emp_no", attrName="empNo", label="员工工号"),
		@Column(name="office_code", attrName="officeCode", label="机构编码"),
		@Column(name="office_name", attrName="officeName", label="机构名称", queryType=QueryType.LIKE),
		@Column(name="company_code", attrName="companyCode", label="公司编码"),
		@Column(name="company_name", attrName="companyName", label="公司名称", queryType=QueryType.LIKE),
		@Column(includeEntity=DataEntity.class),
		@Column(includeEntity=BaseEntity.class),
	}, orderBy="a.update_date DESC"
)
public class EmployeeResult extends DataEntity<EmployeeResult> {
	
	private static final long serialVersionUID = 1L;
	@Parsed(field = "empCode")
	private String empCode;		// 员工编码
	@Parsed(field = "empName")
	private String empName;		// 员工姓名
	@Parsed(field = "empNameEn")
	private String empNameEn;		// 员工英文名
	@Parsed(field = "empNo")
	private String empNo;		// 员工工号
	@Parsed(field = "officeCode")
	private String officeCode;		// 机构编码
	@Parsed(field = "officeName")
	private String officeName;		// 机构名称
	@Parsed(field = "companyCode")
	private String companyCode;		// 公司编码
	@Parsed(field = "companyName")
	private String companyName;		// 公司名称
	@Parsed(field = "status")
	private String status;        // 状态
	@Parsed(field = "createBy")
	private String createBy;          // 创建人
	//	@Parsed(field = "createDate")
//	private String createDate;          // 创建时间
	@Parsed(field = "updateBy")
	private String updateBy;          // 更新者
	//	@Parsed(field = "updateDate")
//	private String updateDate;          // 更新时间
	@Parsed(field = "remarks")
	private String remarks;    //备注信息
	@Parsed(field = "corpCode")
	private String corpCode;    //租户代码
	@Parsed(field = "corpName")
	private String corpName;    //租户名称

	@Override
	public String getStatus() {
		return status;
	}

	@Override
	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String getCreateBy() {
		return createBy;
	}

	@Override
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	@Override
	public String getUpdateBy() {
		return updateBy;
	}

	@Override
	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	@Override
	public String getRemarks() {
		return remarks;
	}

	@Override
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String getCorpCode() {
		return corpCode;
	}

	@Override
	public void setCorpCode(String corpCode) {
		this.corpCode = corpCode;
	}

	@Override
	public String getCorpName() {
		return corpName;
	}

	@Override
	public void setCorpName(String corpName) {
		this.corpName = corpName;
	}

	public EmployeeResult() {
		this(null);
	}
	
	public EmployeeResult(String id){
		super(id);
	}
	
	public String getEmpCode() {
		return empCode;
	}

	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}
	
	@NotBlank(message="员工姓名不能为空")
	@Size(min=0, max=100, message="员工姓名长度不能超过 100 个字符")
	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}
	
	@Size(min=0, max=100, message="员工英文名长度不能超过 100 个字符")
	public String getEmpNameEn() {
		return empNameEn;
	}

	public void setEmpNameEn(String empNameEn) {
		this.empNameEn = empNameEn;
	}
	
	@Size(min=0, max=100, message="员工工号长度不能超过 100 个字符")
	public String getEmpNo() {
		return empNo;
	}

	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}
	
	@NotBlank(message="机构编码不能为空")
	@Size(min=0, max=64, message="机构编码长度不能超过 64 个字符")
	public String getOfficeCode() {
		return officeCode;
	}

	public void setOfficeCode(String officeCode) {
		this.officeCode = officeCode;
	}
	
	@NotBlank(message="机构名称不能为空")
	@Size(min=0, max=100, message="机构名称长度不能超过 100 个字符")
	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}
	
	@Size(min=0, max=64, message="公司编码长度不能超过 64 个字符")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	@Size(min=0, max=200, message="公司名称长度不能超过 200 个字符")
	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	
}