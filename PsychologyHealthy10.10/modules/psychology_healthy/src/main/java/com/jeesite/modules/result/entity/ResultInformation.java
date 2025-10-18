package com.jeesite.modules.result.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Date;
import com.jeesite.common.mybatis.annotation.JoinTable;
import com.jeesite.common.mybatis.annotation.JoinTable.Type;
import com.fasterxml.jackson.annotation.JsonFormat;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * emotion_subjectEntity
 * @author ztf
 * @version 2024-05-13
 */
@Table(name="result_information", alias="a", label="emotion_subject信息", columns={
		@Column(name="m_id", attrName="mid", label="m_id", isPK=true),
		@Column(name="pidcard", attrName="pidcard", label="身份证号"),
		@Column(name="pic_path", attrName="picPath", label="当前照片存储路径"),
		@Column(name="id_pic_path", attrName="idPicPath", label="身份证照片存储路径"),
		@Column(name="nir_pic_path", attrName="nirPicPath", label="红外照片存储路径"),
		@Column(name="face_feature", attrName="faceFeature", label="人脸特征信息"),
		@Column(name="pname", attrName="pname", label="姓名"),
		@Column(name="age", attrName="age", label="年龄", isUpdateForce=true),
		@Column(name="pgender", attrName="pgender", label="性别"),
		@Column(name="pposition", attrName="pposition", label="部值别"),
		@Column(name="pposition_name", attrName="ppositionName", label="部值别名称", queryType=QueryType.LIKE),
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
		@Column(name="video_id", attrName="videoId", label="视频编号"),
		@Column(name="alarm_status", attrName="alarmStatus", label="跟踪预警状态", comment="跟踪预警状态：0/未跟踪，1/低，2/中，3/高"),
		@Column(name="psychology", attrName="psychology", label="综合心理"),
		@Column(name="pressure_status", attrName="pressureStatus", label="pressure_status"),
		@Column(name="psychology_status", attrName="psychologyStatus", label="综合心理状态", comment="综合心理状态：0/正常，1/一般，2/关注"),
		@Column(name="tracking", attrName="tracking", label="跟踪预警指数"),
		@Column(name="aggression_status", attrName="aggressionStatus", label="激动状态", comment="激动状态：0/低，1/中，2/高"),
		@Column(name="stress_m", attrName="stressM", label="压力值"),
		@Column(name="stress_status", attrName="stressStatus", label="压力状态", comment="压力状态：0/低，1/中，2/高"),
		@Column(name="tension_m", attrName="tensionM", label="焦虑性值"),
		@Column(name="aggression_m", attrName="aggressionM", label="激动值"),
		@Column(name="fatigue_status", attrName="fatigueStatus", label="疲劳状态", comment="疲劳状态：0/低，1/中，2/高", isUpdateForce=true),
		@Column(name="fatigue", attrName="fatigue", label="疲劳"),
		@Column(name="charm_m", attrName="charmM", label="自信值"),
		@Column(name="tension_status", attrName="tensionStatus", label="焦虑状态", comment="焦虑状态：0/低，1/中，2/高"),
		@Column(name="charm_status", attrName="charmStatus", label="自信状态", comment="自信状态：0/低，1/中，2/高"),
		@Column(name="energy_status", attrName="energyStatus", label="活力状态", comment="活力状态：0/低，1/中，2/高"),
		@Column(name="regulation_m", attrName="regulationM", label="自控性值"),
		@Column(name="regulation_status", attrName="regulationStatus", label="自控性状态", comment="自控性状态：0/低，1/中，2/高"),
		@Column(name="depression_m", attrName="depressionM", label="压抑值"),
		@Column(name="energy_m", attrName="energyM", label="活力值"),
		@Column(name="depression_status", attrName="depressionStatus", label="压抑状态", comment="压抑状态：0/低，1/中，2/高"),
		@Column(name="oxygen", attrName="oxygen", label="血氧饱和度值"),
		@Column(name="is_upload", attrName="isUpload", label="是否上传数据", comment="是否上传数据：1/上传， 0/未上传"),
		@Column(name="heart_rate", attrName="heartRate", label="心率值"),
		@Column(name="test_number", attrName="testNumber", label="测试编码"),
		@Column(name="test_number_name", attrName="testNumberName", label="测试任务", queryType=QueryType.LIKE),
	}, orderBy="a.m_id DESC"
)
public class ResultInformation extends DataEntity<ResultInformation> {
	
	private static final long serialVersionUID = 1L;
	private Long mid;		// m_id
	private String pidcard;		// 身份证号
	private String picPath;		// 当前照片存储路径
	private String idPicPath;		// 身份证照片存储路径
	private String nirPicPath;		// 红外照片存储路径
	private String faceFeature;		// 人脸特征信息
	private String pname;		// 姓名
	private Long age;		// 年龄
	private String pgender;		// 性别
	private String pposition;		// 部值别
	private String ppositionName;		// 部值别名称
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
	private Long modelingStatus;		// 个体建模状态：0/未建模; 1/建模完成
	private Date modelingAt;		// 建模时间
	private String videoId;		// 视频编号
	private Long alarmStatus;		// 跟踪预警状态：0/未跟踪，1/低，2/中，3/高
	private Double psychology;		// 综合心理
	private Long pressureStatus;		// pressure_status
	private Long psychologyStatus;		// 综合心理状态：0/正常，1/一般，2/关注
	private Double tracking;		// 跟踪预警指数
	private Long aggressionStatus;		// 激动状态：0/低，1/中，2/高
	private Double stressM;		// 压力值
	private Long stressStatus;		// 压力状态：0/低，1/中，2/高
	private Double tensionM;		// 焦虑性值
	private Double aggressionM;		// 激动值
	private Long fatigueStatus;		// 疲劳状态：0/低，1/中，2/高
	private Double fatigue;		// 疲劳
	private Double charmM;		// 自信值
	private Long tensionStatus;		// 焦虑状态：0/低，1/中，2/高
	private Long charmStatus;		// 自信状态：0/低，1/中，2/高
	private Long energyStatus;		// 活力状态：0/低，1/中，2/高
	private Double regulationM;		// 自控性值
	private Long regulationStatus;		// 自控性状态：0/低，1/中，2/高
	private Double depressionM;		// 压抑值
	private Double energyM;		// 活力值
	private Long depressionStatus;		// 压抑状态：0/低，1/中，2/高
	private Double oxygen;		// 血氧饱和度值
	private Long isUpload;		// 是否上传数据：1/上传， 0/未上传
	private Double heartRate;		// 心率值
	private String testNumber;		// 测试编码
	private String testNumberName;		// 测试任务

	public ResultInformation() {
		this(null);
	}
	
	public ResultInformation(String id){
		super(id);
	}
	
	@JsonSerialize(using = ToStringSerializer.class)
	public Long getMid() {
		return mid;
	}

	public void setMid(Long mid) {
		this.mid = mid;
	}
	
	@NotBlank(message="身份证号不能为空")
	@Size(min=0, max=18, message="身份证号长度不能超过 18 个字符")
	public String getPidcard() {
		return pidcard;
	}

	public void setPidcard(String pidcard) {
		this.pidcard = pidcard;
	}
	
	@NotBlank(message="当前照片存储路径不能为空")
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
	
	public String getFaceFeature() {
		return faceFeature;
	}

	public void setFaceFeature(String faceFeature) {
		this.faceFeature = faceFeature;
	}
	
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
	
	@Size(min=0, max='男', message="性别长度不能超过 ＇男＇ 个字符")
	public String getPgender() {
		return pgender;
	}

	public void setPgender(String pgender) {
		this.pgender = pgender;
	}
	
	@Size(min=0, max=20, message="部值别长度不能超过 20 个字符")
	public String getPposition() {
		return pposition;
	}

	public void setPposition(String pposition) {
		this.pposition = pposition;
	}
	
	@Size(min=0, max=20, message="部值别名称长度不能超过 20 个字符")
	public String getPpositionName() {
		return ppositionName;
	}

	public void setPpositionName(String ppositionName) {
		this.ppositionName = ppositionName;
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
	
	@NotBlank(message="标注内容不能为空")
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
	public Long getModelingStatus() {
		return modelingStatus;
	}

	public void setModelingStatus(Long modelingStatus) {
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
	
	@NotBlank(message="视频编号不能为空")
	@Size(min=0, max=32, message="视频编号长度不能超过 32 个字符")
	public String getVideoId() {
		return videoId;
	}

	public void setVideoId(String videoId) {
		this.videoId = videoId;
	}
	
	@NotNull(message="跟踪预警状态不能为空")
	public Long getAlarmStatus() {
		return alarmStatus;
	}

	public void setAlarmStatus(Long alarmStatus) {
		this.alarmStatus = alarmStatus;
	}
	
	@NotNull(message="综合心理不能为空")
	public Double getPsychology() {
		return psychology;
	}

	public void setPsychology(Double psychology) {
		this.psychology = psychology;
	}
	
	@NotNull(message="pressure_status不能为空")
	public Long getPressureStatus() {
		return pressureStatus;
	}

	public void setPressureStatus(Long pressureStatus) {
		this.pressureStatus = pressureStatus;
	}
	
	@NotNull(message="综合心理状态不能为空")
	public Long getPsychologyStatus() {
		return psychologyStatus;
	}

	public void setPsychologyStatus(Long psychologyStatus) {
		this.psychologyStatus = psychologyStatus;
	}
	
	@NotNull(message="跟踪预警指数不能为空")
	public Double getTracking() {
		return tracking;
	}

	public void setTracking(Double tracking) {
		this.tracking = tracking;
	}
	
	@NotNull(message="激动状态不能为空")
	public Long getAggressionStatus() {
		return aggressionStatus;
	}

	public void setAggressionStatus(Long aggressionStatus) {
		this.aggressionStatus = aggressionStatus;
	}
	
	@NotNull(message="压力值不能为空")
	public Double getStressM() {
		return stressM;
	}

	public void setStressM(Double stressM) {
		this.stressM = stressM;
	}
	
	@NotNull(message="压力状态不能为空")
	public Long getStressStatus() {
		return stressStatus;
	}

	public void setStressStatus(Long stressStatus) {
		this.stressStatus = stressStatus;
	}
	
	@NotNull(message="焦虑性值不能为空")
	public Double getTensionM() {
		return tensionM;
	}

	public void setTensionM(Double tensionM) {
		this.tensionM = tensionM;
	}
	
	@NotNull(message="激动值不能为空")
	public Double getAggressionM() {
		return aggressionM;
	}

	public void setAggressionM(Double aggressionM) {
		this.aggressionM = aggressionM;
	}
	
	public Long getFatigueStatus() {
		return fatigueStatus;
	}

	public void setFatigueStatus(Long fatigueStatus) {
		this.fatigueStatus = fatigueStatus;
	}
	
	@NotNull(message="疲劳不能为空")
	public Double getFatigue() {
		return fatigue;
	}

	public void setFatigue(Double fatigue) {
		this.fatigue = fatigue;
	}
	
	@NotNull(message="自信值不能为空")
	public Double getCharmM() {
		return charmM;
	}

	public void setCharmM(Double charmM) {
		this.charmM = charmM;
	}
	
	@NotNull(message="焦虑状态不能为空")
	public Long getTensionStatus() {
		return tensionStatus;
	}

	public void setTensionStatus(Long tensionStatus) {
		this.tensionStatus = tensionStatus;
	}
	
	@NotNull(message="自信状态不能为空")
	public Long getCharmStatus() {
		return charmStatus;
	}

	public void setCharmStatus(Long charmStatus) {
		this.charmStatus = charmStatus;
	}
	
	@NotNull(message="活力状态不能为空")
	public Long getEnergyStatus() {
		return energyStatus;
	}

	public void setEnergyStatus(Long energyStatus) {
		this.energyStatus = energyStatus;
	}
	
	@NotNull(message="自控性值不能为空")
	public Double getRegulationM() {
		return regulationM;
	}

	public void setRegulationM(Double regulationM) {
		this.regulationM = regulationM;
	}
	
	@NotNull(message="自控性状态不能为空")
	public Long getRegulationStatus() {
		return regulationStatus;
	}

	public void setRegulationStatus(Long regulationStatus) {
		this.regulationStatus = regulationStatus;
	}
	
	@NotNull(message="压抑值不能为空")
	public Double getDepressionM() {
		return depressionM;
	}

	public void setDepressionM(Double depressionM) {
		this.depressionM = depressionM;
	}
	
	@NotNull(message="活力值不能为空")
	public Double getEnergyM() {
		return energyM;
	}

	public void setEnergyM(Double energyM) {
		this.energyM = energyM;
	}
	
	@NotNull(message="压抑状态不能为空")
	public Long getDepressionStatus() {
		return depressionStatus;
	}

	public void setDepressionStatus(Long depressionStatus) {
		this.depressionStatus = depressionStatus;
	}
	
	@NotNull(message="血氧饱和度值不能为空")
	public Double getOxygen() {
		return oxygen;
	}

	public void setOxygen(Double oxygen) {
		this.oxygen = oxygen;
	}
	
	@NotNull(message="是否上传数据不能为空")
	public Long getIsUpload() {
		return isUpload;
	}

	public void setIsUpload(Long isUpload) {
		this.isUpload = isUpload;
	}
	
	@NotNull(message="心率值不能为空")
	public Double getHeartRate() {
		return heartRate;
	}

	public void setHeartRate(Double heartRate) {
		this.heartRate = heartRate;
	}
	
	@NotBlank(message="测试编码不能为空")
	@Size(min=0, max=25, message="测试编码长度不能超过 25 个字符")
	public String getTestNumber() {
		return testNumber;
	}

	public void setTestNumber(String testNumber) {
		this.testNumber = testNumber;
	}
	
	@NotBlank(message="测试任务不能为空")
	@Size(min=0, max=25, message="测试任务长度不能超过 25 个字符")
	public String getTestNumberName() {
		return testNumberName;
	}

	public void setTestNumberName(String testNumberName) {
		this.testNumberName = testNumberName;
	}
	
}