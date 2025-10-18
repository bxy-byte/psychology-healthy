package com.jeesite.modules.user.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import javax.validation.constraints.Size;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * 账号数据权限Entity
 * @author YWJ
 * @version 2024-04-25
 */
@Table(name="user_limit_of_authority", alias="a", label="账号数据权限信息", columns={
		@Column(name="sid", attrName="sid", label="sid", isPK=true),
		@Column(name="login_code", attrName="loginCode", label="登陆账号"),
		@Column(name="limit_of_authority", attrName="limitOfAuthority", label="权限编号"),
		@Column(name="limit_of_authority_name", attrName="limitOfAuthorityName", label="权限名称", queryType=QueryType.LIKE),
	}, orderBy="a.sid DESC"
)
public class UserLimitOfAuthority extends DataEntity<UserLimitOfAuthority> {
	
	private static final long serialVersionUID = 1L;
	private Long sid;		// sid
	private String loginCode;		// 登陆账号
	private String limitOfAuthority;		// 权限编号
	private String limitOfAuthorityName;		// 权限名称

	public UserLimitOfAuthority() {
		this(null);
	}
	
	public UserLimitOfAuthority(String id){
		super(id);
	}
	
	@JsonSerialize(using = ToStringSerializer.class)
	public Long getSid() {
		return sid;
	}

	public void setSid(Long sid) {
		this.sid = sid;
	}
	
	@Size(min=0, max=100, message="登陆账号长度不能超过 100 个字符")
	public String getLoginCode() {
		return loginCode;
	}

	public void setLoginCode(String loginCode) {
		this.loginCode = loginCode;
	}
	
	@Size(min=0, max=40, message="权限编号长度不能超过 40 个字符")
	public String getLimitOfAuthority() {
		return limitOfAuthority;
	}

	public void setLimitOfAuthority(String limitOfAuthority) {
		this.limitOfAuthority = limitOfAuthority;
	}
	
	@Size(min=0, max=50, message="权限名称长度不能超过 50 个字符")
	public String getLimitOfAuthorityName() {
		return limitOfAuthorityName;
	}

	public void setLimitOfAuthorityName(String limitOfAuthorityName) {
		this.limitOfAuthorityName = limitOfAuthorityName;
	}
	
}