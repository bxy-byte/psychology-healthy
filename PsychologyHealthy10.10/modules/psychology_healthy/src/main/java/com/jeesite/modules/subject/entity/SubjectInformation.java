package com.jeesite.modules.subject.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.univocity.parsers.annotations.Parsed;

/**
 * subject_informationEntity
 * @author ztf
 * @version 2024-03-04
 */
@Table(name="subject_information", alias="a", label="subject_information信息", columns={
		@Column(name="sid", attrName="sid", label="sid", isPK=true),
		@Column(name="pidcard", attrName="pidcard", label="身份证号"),
		@Column(name="pic_path", attrName="picPath", label="当前照片存储路径"),
		@Column(name="id_pic_path", attrName="idPicPath", label="身份证照片存储路径"),
		@Column(name="nir_pic_path", attrName="nirPicPath", label="红外照片存储路径"),
		@Column(name="face_feature", attrName="faceFeature", label="人脸特征信息"),
		@Column(name="pname", attrName="pname", label="姓名"),
		@Column(name="age", attrName="age", label="年龄", isUpdateForce=true),
		@Column(name="pgender", attrName="pgender", label="性别"),
		@Column(name="pposition", attrName="pposition", label="部值别"),
		@Column(name="pposition_name", attrName="ppositionName", label="部值别名称"),
		@Column(name="created_at", attrName="createdAt", label="created_at"),
		@Column(name="psychology_bmin", attrName="psychologyBmin", label="psychology_bmin"),
		@Column(name="psychology_bmax", attrName="psychologyBmax", label="psychology_bmax"),
		@Column(name="tracking_bmin", attrName="trackingBmin", label="tracking_bmin"),
		@Column(name="tracking_bmax", attrName="trackingBmax", label="tracking_bmax"),
		@Column(name="aggression_bmin", attrName="aggressionBmin", label="攻击性正常范围下限"),
		@Column(name="aggression_bmax", attrName="aggressionBmax", label="攻击性正常范围上限"),
		@Column(name="stress_bmin", attrName="stressBmin", label="压力正常范围下限"),
		@Column(name="stress_bmax", attrName="stressBmax", label="压力正常范围上限"),
		@Column(name="tension_bmin", attrName="tensionBmin", label="焦虑正常范围下限"),
		@Column(name="tension_bmax", attrName="tensionBmax", label="焦虑正常范围上限"),
		@Column(name="fatigue_bmin", attrName="fatigueBmin", label="疲劳度正常范围下限"),
		@Column(name="fatigue_bmax", attrName="fatigueBmax", label="疲劳度正常范围上限"),
		@Column(name="charm_bmin", attrName="charmBmin", label="自信正常范围下限"),
		@Column(name="charm_bmax", attrName="charmBmax", label="自信正常范围上限"),
		@Column(name="energy_bmin", attrName="energyBmin", label="活力正常范围下限"),
		@Column(name="energy_bmax", attrName="energyBmax", label="活力正常范围上限"),
		@Column(name="regulation_bmin", attrName="regulationBmin", label="自控正常范围下限"),
		@Column(name="regulation_bmax", attrName="regulationBmax", label="自控正常范围上限"),
		@Column(name="depression_bmin", attrName="depressionBmin", label="压抑正常范围下限"),
		@Column(name="depression_bmax", attrName="depressionBmax", label="压抑正常范围上限"),
		@Column(name="annotation", attrName="annotation", label="标注内容"),
		@Column(name="annotation_type", attrName="annotationType", label="标注类型", comment="标注类型：0/未标注；1/心理评价；2/压力评价；3/其他"),
		@Column(name="annotation_at", attrName="annotationAt", label="标注时间"),
		@Column(name="modeling_status", attrName="modelingStatus", label="个体建模状态", comment="个体建模状态：0/未建模; 1/建模完成"),
		@Column(name="modeling_at", attrName="modelingAt", label="建模时间"),
	}, orderBy="a.sid DESC"
)
public class SubjectInformation extends DataEntity<SubjectInformation> {

	private static final long serialVersionUID = 1L;
	private Long sid;		// sid
	private String pidcard;		// 身份证号
	private String picPath;		// 当前照片存储路径
	private String idPicPath;		// 身份证照片存储路径
	private String nirPicPath;		// 红外照片存储路径
	private byte[] faceFeature;		// 人脸特征信息
	private String pname;		// 姓名
	private Long age;		// 年龄
	private String pgender;		// 性别
	private String pposition;		// 部值别
	private String ppositionName;   // 部值别名称
	private Date createdAt;		// created_at
	private Double psychologyBmin;		// psychology_bmin
	private Double psychologyBmax;		// psychology_bmax
	private Double trackingBmin;		// tracking_bmin
	private Double trackingBmax;		// tracking_bmax
	private Double aggressionBmin;		// 攻击性正常范围下限
	private Double aggressionBmax;		// 攻击性正常范围上限
	private Double stressBmin;		// 压力正常范围下限
	private Double stressBmax;		// 压力正常范围上限
	private Double tensionBmin;		// 焦虑正常范围下限
	private Double tensionBmax;		// 焦虑正常范围上限
	private Double fatigueBmin;		// 疲劳度正常范围下限
	private Double fatigueBmax;		// 疲劳度正常范围上限
	private Double charmBmin;		// 自信正常范围下限
	private Double charmBmax;		// 自信正常范围上限
	private Double energyBmin;		// 活力正常范围下限
	private Double energyBmax;		// 活力正常范围上限
	private Double regulationBmin;		// 自控正常范围下限
	private Double regulationBmax;		// 自控正常范围上限
	private Double depressionBmin;		// 压抑正常范围下限
	private Double depressionBmax;		// 压抑正常范围上限
	private String annotation;		// 标注内容
	private Long annotationType;		// 标注类型：0/未标注；1/心理评价；2/压力评价；3/其他
	private Date annotationAt;		// 标注时间
	private Integer modelingStatus;		// 个体建模状态：0/未建模; 1/建模完成
	private Date modelingAt;		// 建模时间

	public String getPpositionName() {
		return ppositionName;
	}

	public void setPpositionName(String ppositionName) {
		this.ppositionName = ppositionName;
	}

	public SubjectInformation() {
		this(null);
	}

	public SubjectInformation(String id){
		super(id);
	}

	@JsonSerialize(using = ToStringSerializer.class)
	public Long getSid() {
		return sid;
	}

	public void setSid(Long sid) {
		this.sid = sid;
	}

	@NotBlank(message="身份证号不能为空")
	@Size(min=0, max=18, message="身份证号长度不能超过 18 个字符")
	public String getPidcard() {
		return pidcard;
	}

	public void setPidcard(String pidcard) {
		this.pidcard = pidcard;
	}

	@Size(min=0, max=255, message="当前照片存储路径长度不能超过 255 个字符")
	public String getPicPath() {
		return picPath;
	}

	public void setPicPath(String picPath) {
		this.picPath = picPath;
	}

	@Size(min=0, max=255, message="身份证照片存储路径长度不能超过 255 个字符")
	public String getIdPicPath() {
		return idPicPath;
	}

	public void setIdPicPath(String idPicPath) {
		this.idPicPath = idPicPath;
	}

	@Size(min=0, max=255, message="红外照片存储路径长度不能超过 255 个字符")
	public String getNirPicPath() {
		return nirPicPath;
	}

	public void setNirPicPath(String nirPicPath) {
		this.nirPicPath = nirPicPath;
	}

	public byte[] getFaceFeature() {
		return faceFeature;
	}

	public void setFaceFeature(byte[] faceFeature) {
		this.faceFeature = faceFeature;
	}

	@NotBlank(message="姓名不能为空")
	@Size(min=0, max=20, message="姓名长度不能超过 20 个字符")
	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public Long getAge() {
		return age;
	}

	public void setAge(Long age) {
		this.age = age;
	}

	@NotBlank(message="性别不能为空")
	@Size(min=0, max='男', message="性别长度不能超过 ＇男＇ 个字符")
	public String getPgender() {
		return pgender;
	}

	public void setPgender(String pgender) {
		this.pgender = pgender;
	}

	@NotBlank(message="部值别不能为空")
	@Size(min=0, max=20, message="部值别长度不能超过 20 个字符")
	public String getPposition() {
		return pposition;
	}

	public void setPposition(String pposition) {
		this.pposition = pposition;
	}

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@NotNull(message="created_at不能为空")
	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	@NotNull(message="psychology_bmin不能为空")
	public Double getPsychologyBmin() {
		return psychologyBmin;
	}

	public void setPsychologyBmin(Double psychologyBmin) {
		this.psychologyBmin = psychologyBmin;
	}

	@NotNull(message="psychology_bmax不能为空")
	public Double getPsychologyBmax() {
		return psychologyBmax;
	}

	public void setPsychologyBmax(Double psychologyBmax) {
		this.psychologyBmax = psychologyBmax;
	}

	@NotNull(message="tracking_bmin不能为空")
	public Double getTrackingBmin() {
		return trackingBmin;
	}

	public void setTrackingBmin(Double trackingBmin) {
		this.trackingBmin = trackingBmin;
	}

	@NotNull(message="tracking_bmax不能为空")
	public Double getTrackingBmax() {
		return trackingBmax;
	}

	public void setTrackingBmax(Double trackingBmax) {
		this.trackingBmax = trackingBmax;
	}

	@NotNull(message="攻击性正常范围下限不能为空")
	public Double getAggressionBmin() {
		return aggressionBmin;
	}

	public void setAggressionBmin(Double aggressionBmin) {
		this.aggressionBmin = aggressionBmin;
	}

	@NotNull(message="攻击性正常范围上限不能为空")
	public Double getAggressionBmax() {
		return aggressionBmax;
	}

	public void setAggressionBmax(Double aggressionBmax) {
		this.aggressionBmax = aggressionBmax;
	}

	@NotNull(message="压力正常范围下限不能为空")
	public Double getStressBmin() {
		return stressBmin;
	}

	public void setStressBmin(Double stressBmin) {
		this.stressBmin = stressBmin;
	}

	@NotNull(message="压力正常范围上限不能为空")
	public Double getStressBmax() {
		return stressBmax;
	}

	public void setStressBmax(Double stressBmax) {
		this.stressBmax = stressBmax;
	}

	@NotNull(message="焦虑正常范围下限不能为空")
	public Double getTensionBmin() {
		return tensionBmin;
	}

	public void setTensionBmin(Double tensionBmin) {
		this.tensionBmin = tensionBmin;
	}

	@NotNull(message="焦虑正常范围上限不能为空")
	public Double getTensionBmax() {
		return tensionBmax;
	}

	public void setTensionBmax(Double tensionBmax) {
		this.tensionBmax = tensionBmax;
	}

	@NotNull(message="疲劳度正常范围下限不能为空")
	public Double getFatigueBmin() {
		return fatigueBmin;
	}

	public void setFatigueBmin(Double fatigueBmin) {
		this.fatigueBmin = fatigueBmin;
	}

	@NotNull(message="疲劳度正常范围上限不能为空")
	public Double getFatigueBmax() {
		return fatigueBmax;
	}

	public void setFatigueBmax(Double fatigueBmax) {
		this.fatigueBmax = fatigueBmax;
	}

	@NotNull(message="自信正常范围下限不能为空")
	public Double getCharmBmin() {
		return charmBmin;
	}

	public void setCharmBmin(Double charmBmin) {
		this.charmBmin = charmBmin;
	}

	@NotNull(message="自信正常范围上限不能为空")
	public Double getCharmBmax() {
		return charmBmax;
	}

	public void setCharmBmax(Double charmBmax) {
		this.charmBmax = charmBmax;
	}

	@NotNull(message="活力正常范围下限不能为空")
	public Double getEnergyBmin() {
		return energyBmin;
	}

	public void setEnergyBmin(Double energyBmin) {
		this.energyBmin = energyBmin;
	}

	@NotNull(message="活力正常范围上限不能为空")
	public Double getEnergyBmax() {
		return energyBmax;
	}

	public void setEnergyBmax(Double energyBmax) {
		this.energyBmax = energyBmax;
	}

	@NotNull(message="自控正常范围下限不能为空")
	public Double getRegulationBmin() {
		return regulationBmin;
	}

	public void setRegulationBmin(Double regulationBmin) {
		this.regulationBmin = regulationBmin;
	}

	@NotNull(message="自控正常范围上限不能为空")
	public Double getRegulationBmax() {
		return regulationBmax;
	}

	public void setRegulationBmax(Double regulationBmax) {
		this.regulationBmax = regulationBmax;
	}

	@NotNull(message="压抑正常范围下限不能为空")
	public Double getDepressionBmin() {
		return depressionBmin;
	}

	public void setDepressionBmin(Double depressionBmin) {
		this.depressionBmin = depressionBmin;
	}

	@NotNull(message="压抑正常范围上限不能为空")
	public Double getDepressionBmax() {
		return depressionBmax;
	}

	public void setDepressionBmax(Double depressionBmax) {
		this.depressionBmax = depressionBmax;
	}

	@Size(min=0, max=255, message="标注内容长度不能超过 255 个字符")
	public String getAnnotation() {
		return annotation;
	}

	public void setAnnotation(String annotation) {
		this.annotation = annotation;
	}

	@NotNull(message="标注类型不能为空")
	public Long getAnnotationType() {
		return annotationType;
	}

	public void setAnnotationType(Long annotationType) {
		this.annotationType = annotationType;
	}

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@NotNull(message="标注时间不能为空")
	public Date getAnnotationAt() {
		return annotationAt;
	}

	public void setAnnotationAt(Date annotationAt) {
		this.annotationAt = annotationAt;
	}

	@NotNull(message="个体建模状态不能为空")
	public Integer getModelingStatus() {
		return modelingStatus;
	}

	public void setModelingStatus(Integer modelingStatus) {
		this.modelingStatus = modelingStatus;
	}

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@NotNull(message="建模时间不能为空")
	public Date getModelingAt() {
		return modelingAt;
	}

	public void setModelingAt(Date modelingAt) {
		this.modelingAt = modelingAt;
	}

}