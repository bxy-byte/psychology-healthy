package com.jeesite.modules.result.entity;

import com.jeesite.common.entity.Extend;

import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;
import com.univocity.parsers.annotations.Parsed;

/**
 * 公司表Entity
 * @author dhx
 * @version 2024-05-11
 */
@Table(name="${_prefix}sys_company", alias="a", label="公司表信息", columns={
		@Column(name="company_code", attrName="companyCode", label="公司编码", isPK=true),
		@Column(name="parent_code", attrName="parent.companyCode", label="父级编号", isQuery=false),
		@Column(name="parent_codes", attrName="parentCodes", label="所有父级编号", isQuery=false),
		@Column(name="tree_sort", attrName="treeSort", label="排序号", comment="排序号（升序）", isQuery=false),
		@Column(name="tree_sorts", attrName="treeSorts", label="所有排序号", isQuery=false),
		@Column(name="tree_leaf", attrName="treeLeaf", label="是否最末级", isQuery=false),
		@Column(name="tree_level", attrName="treeLevel", label="层次级别", isQuery=false),
		@Column(name="tree_names", attrName="treeNames", label="全节点名", queryType=QueryType.LIKE),
		@Column(name="view_code", attrName="viewCode", label="公司代码"),
		@Column(name="company_name", attrName="companyName", label="公司名称", queryType=QueryType.LIKE),
		@Column(name="full_name", attrName="fullName", label="公司全称", queryType=QueryType.LIKE),
		@Column(name="area_code", attrName="areaCode", label="区域编码"),
		@Column(name="create_date", attrName="createDates", label="创建时间"),
		@Column(name="update_date", attrName="updateDates", label="更新时间"),
		@Column(includeEntity=Extend.class, attrName="extend"),
}, orderBy="a.update_date DESC"
)
public class CompanyResult {

	private static final long serialVersionUID = 1L;
	@Parsed(field = "companyCode")
	private String companyCode;		// 公司编码
	@Parsed(field = "parentCode")
	private String parentCode;		// 父级编号
	@Parsed(field = "parentCodes")
	private String parentCodes;		// 所有父级编号
	@Parsed(field = "treeSorts")
	private String treeSorts;		// 所有排序号
	@Parsed(field = "treeSort")
	private String treeSort;		// 排序号升降
	@Parsed(field = "treeLeaf")
	private String treeLeaf;		// 是否最末级
	@Parsed(field = "treeLevel")
	private String treeLevel;		// 层次级别
	@Parsed(field = "treeNames")
	private String treeNames;		// 全节点名
	@Parsed(field = "viewCode")
	private String viewCode;		// 公司代码
	@Parsed(field = "companyName")
	private String companyName;		// 公司名称
	@Parsed(field = "fullName")
	private String fullName;		// 公司全称
	@Parsed(field = "areaCode")
	private String areaCode;		// 区域编码
	@Parsed(field = "status")
	private String status;		// 状态
	@Parsed(field = "createBy")
	private String createBy;          // 创建人
	@Parsed(field = "createDates")
	private String createDates;          // 创建时间
	@Parsed(field = "updateBy")
	private String updateBy;          // 更新者
	@Parsed(field = "updateDates")
	private String updateDates;          // 更新时间
	@Parsed(field = "remarks")
	private String remarks;    //备注信息
	@Parsed(field = "corpCode")
	private String corpCode;    //租户代码
	@Parsed(field = "corpName")
	private String corpName;    //租户名称

	public CompanyResult() {
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
}