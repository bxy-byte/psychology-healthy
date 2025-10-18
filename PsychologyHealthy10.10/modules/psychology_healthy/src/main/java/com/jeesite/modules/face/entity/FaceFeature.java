package com.jeesite.modules.face.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * face_featureEntity
 * @author ZTF
 * @version 2024-03-29
 */
@Table(name="face_feature", alias="a", label="face_feature信息", columns={
		@Column(name="name", attrName="name", label="name", queryType=QueryType.LIKE),
		@Column(name="pidcard", attrName="pidcard", label="pidcard", isPK=true),
		@Column(name="feature", attrName="feature", label="feature"),
	}, orderBy="a.pidcard DESC"
)
public class FaceFeature extends DataEntity<FaceFeature> {
	
	private static final long serialVersionUID = 1L;
	private String name;		// name
	private String pidcard;		// pidcard
	private Long feature;		// feature

	public FaceFeature() {
		this(null);
	}
	
	public FaceFeature(String id){
		super(id);
	}
	
	@NotBlank(message="name不能为空")
	@Size(min=0, max=18, message="name长度不能超过 18 个字符")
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
	
	@NotNull(message="feature不能为空")
	public Long getFeature() {
		return feature;
	}

	public void setFeature(Long feature) {
		this.feature = feature;
	}
	
}