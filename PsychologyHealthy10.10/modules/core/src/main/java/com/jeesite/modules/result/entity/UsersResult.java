package com.jeesite.modules.result.entity;

import com.jeesite.common.entity.DataEntity;
import com.univocity.parsers.annotations.Parsed;

/**
 * 用户表Entity
 * @author 杜浩翔
 * @version 2024-05-10
 */
public class UsersResult extends DataEntity<UsersResult> {

	private static final long serialVersionUID = 1L;
	@Parsed(field = "userCode")
	private String userCode;        // 用户编码
	@Parsed(field = "loginCode")
	private String loginCode;        // 登录账号
	@Parsed(field = "userName")
	private String userName;        // 用户昵称
	@Parsed(field = "password")
	private String password;        // 登录密码
	@Parsed(field = "email")
	private String email;        // 电子邮箱
	@Parsed(field = "mobile")
	private String mobile;        // 手机号码
	@Parsed(field = "phone")
	private String phone;        // 办公电话
	@Parsed(field = "sex")
	private String sex;        // 用户性别
	@Parsed(field = "avatar")
	private String avatar;        // 头像路径
	@Parsed(field = "sign")
	private String sign;        // 个性签名

	@Parsed(field = "wxOpenid")
	private String wxOpenid;        // 绑定的微信号
	@Parsed(field = "mobileImei")
	private String mobileImei;        // 绑定的手机串号
	@Parsed(field = "userType")
	private String userType;        // 用户类型
	@Parsed(field = "refCode")
	private String refCode;        // 用户类型引用编号
	@Parsed(field = "refName")
	private String refName;        // 用户类型引用姓名
	@Parsed(field = "mgrType")
	private String mgrType;        // 管理员类型（0非管理员 1系统管理员  2二级管理员）
	@Parsed(field = "pwdSecurityLevel")
	private Integer pwdSecurityLevel;        // 密码安全级别（0初始 1很弱 2弱 3安全 4很安全）
	@Parsed(field = "pwdUpdateDate")
	private String pwdUpdateDate;        // 密码最后更新时间
	@Parsed(field = "pwdUpdateRecord")
	private String pwdUpdateRecord;        // 密码修改记录
	@Parsed(field = "pwdQuestion")
	private String pwdQuestion;        // 密保问题
	@Parsed(field = "pwdQuestionAnswer")
	private String pwdQuestionAnswer;        // 密保问题答案
	@Parsed(field = "pwdQuestion2")
	private String pwdQuestion2;        // 密保问题2
	@Parsed(field = "pwdQuestionAnswer2")
	private String pwdQuestionAnswer2;        // 密保问题答案2
	@Parsed(field = "pwdQuestion3")
	private String pwdQuestion3;        // 密保问题3
	@Parsed(field = "pwdQuestionAnswer3")
	private String pwdQuestionAnswer3;        // 密保问题答案3

	@Parsed(field = "pwdQuestUpdateDate")
	private String pwdQuestUpdateDate;        // 密码问题修改时间
	@Parsed(field = "lastLoginIp")
	private String lastLoginIp;        // 最后登陆IP
	@Parsed(field = "lastLoginDate")
	private String lastLoginDate;        // 最后登陆时间
	@Parsed(field = "freezeDate")
	private String freezeDate;        // 冻结时间
	@Parsed(field = "freezeCause")
	private String freezeCause;        // 冻结原因
	@Parsed(field = "userWeight")
	private Integer userWeight;        // 用户权重（降序）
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

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

}