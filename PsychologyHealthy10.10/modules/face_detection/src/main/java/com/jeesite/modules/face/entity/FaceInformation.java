package com.jeesite.modules.face.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * face_informationEntity
 * @author ztf
 * @version 2024-03-29
 */
@Table(name="face_information", alias="a", label="face_information信息", columns={
		@Column(name="name", attrName="name", label="name", queryType=QueryType.LIKE),
		@Column(name="pidcard", attrName="pidcard", label="pidcard", isPK=true),
		@Column(name="age", attrName="age", label="age"),
	}, orderBy="a.pidcard DESC"
)
public class FaceInformation extends DataEntity<FaceInformation> {
	
	private static final long serialVersionUID = 1L;
	private String name;		// name
	private String pidcard;		// pidcard
	private Long age;		// age

	public FaceInformation() {
		this(null);
	}
	
	public FaceInformation(String id){
		super(id);
	}
	
	@NotBlank(message="name不能为空")
	@Size(min=0, max=10, message="name长度不能超过 10 个字符")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getPidcard() {
		return pidcard;
	}

	public void setPidcard(String pidcard) {
		this.pidcard = pidcard;
	}
	
	@NotNull(message="age不能为空")
	public Long getAge() {
		return age;
	}

	public void setAge(Long age) {
		this.age = age;
	}
	
}