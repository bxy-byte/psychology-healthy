package com.jeesite.modules.emotion.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;
import java.util.Date;
import com.jeesite.common.mybatis.annotation.JoinTable;
import com.jeesite.common.mybatis.annotation.JoinTable.Type;
import com.fasterxml.jackson.annotation.JsonFormat;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * emotion_resultEntity
 * @author ztf
 * @version 2024-02-28
 */
@Table(name="emotion_result", alias="a", label="emotion_result信息", columns={
		@Column(name="m_id", attrName="mid", label="m_id", isPK=true),
		@Column(name="video_id", attrName="videoId", label="视频编号"),
		@Column(name="tracking", attrName="tracking", label="跟踪预警指数"),
		@Column(name="alarm_status", attrName="alarmStatus", label="跟踪预警状态", comment="跟踪预警状态：0/未跟踪，1/低，2/中，3/高"),
		@Column(name="psychology", attrName="psychology", label="综合心理"),
		@Column(name="pressure_status", attrName="pressureStatus", label="pressure_status"),
		@Column(name="psychology_status", attrName="psychologyStatus", label="综合心理状态", comment="综合心理状态：0/正常，1/一般，2/关注"),
		@Column(name="aggression_m", attrName="aggressionM", label="激动值"),
		@Column(name="aggression_status", attrName="aggressionStatus", label="激动状态", comment="激动状态：0/低，1/中，2/高"),
		@Column(name="stress_m", attrName="stressM", label="压力值"),
		@Column(name="stress_status", attrName="stressStatus", label="压力状态", comment="压力状态：0/低，1/中，2/高"),
		@Column(name="tension_m", attrName="tensionM", label="焦虑性值"),
		@Column(name="tension_status", attrName="tensionStatus", label="焦虑状态", comment="焦虑状态：0/低，1/中，2/高"),
		@Column(name="fatigue", attrName="fatigue", label="疲劳"),
		@Column(name="fatigue_status", attrName="fatigueStatus", label="疲劳状态", comment="疲劳状态：0/低，1/中，2/高"),
		@Column(name="charm_m", attrName="charmM", label="自信值"),
		@Column(name="charm_status", attrName="charmStatus", label="自信状态", comment="自信状态：0/低，1/中，2/高"),
		@Column(name="energy_m", attrName="energyM", label="活力值"),
		@Column(name="energy_status", attrName="energyStatus", label="活力状态", comment="活力状态：0/低，1/中，2/高"),
		@Column(name="regulation_m", attrName="regulationM", label="自控性值"),
		@Column(name="regulation_status", attrName="regulationStatus", label="自控性状态", comment="自控性状态：0/低，1/中，2/高"),
		@Column(name="depression_m", attrName="depressionM", label="压抑值"),
		@Column(name="depression_status", attrName="depressionStatus", label="压抑状态", comment="压抑状态：0/低，1/中，2/高"),
		@Column(name="heart_rate", attrName="heartRate", label="心率值"),
		@Column(name="oxygen", attrName="oxygen", label="血氧饱和度值"),
		@Column(name="created_at", attrName="createdAt", label="结果创建时间"),
		@Column(name="is_upload", attrName="isUpload", label="是否上传数据", comment="是否上传数据：1/上传， 0/未上传"),
		@Column(name="test_number", attrName="testNumber", label="测试编码"),
		@Column(name="test_number_name", attrName="testNumberName", label="测试任务"),
	}, orderBy="a.m_id DESC"
)
public class EmotionResult extends DataEntity<EmotionResult> {
	
	private static final long serialVersionUID = 1L;
	private Long mid;		// m_id
	private String videoId;		// 视频编号
	private Double tracking;		// 跟踪预警指数
	private Long alarmStatus;		// 跟踪预警状态：0/未跟踪，1/低，2/中，3/高
	private Double psychology;		// 综合心理
	private Long pressureStatus;		// pressure_status
	private Long psychologyStatus;		// 综合心理状态：0/正常，1/一般，2/关注
	private Double aggressionM;		// 激动值
	private Long aggressionStatus;		// 激动状态：0/低，1/中，2/高
	private Double stressM;		// 压力值
	private Long stressStatus;		// 压力状态：0/低，1/中，2/高
	private Double tensionM;		// 焦虑性值
	private Long tensionStatus;		// 焦虑状态：0/低，1/中，2/高
	private Double fatigue;		// 疲劳
	private Long fatigueStatus;		// 疲劳状态：0/低，1/中，2/高
	private Double charmM;		// 自信值
	private Long charmStatus;		// 自信状态：0/低，1/中，2/高
	private Double energyM;		// 活力值
	private Long energyStatus;		// 活力状态：0/低，1/中，2/高
	private Double regulationM;		// 自控性值
	private Long regulationStatus;		// 自控性状态：0/低，1/中，2/高
	private Double depressionM;		// 压抑值
	private Long depressionStatus;		// 压抑状态：0/低，1/中，2/高
	private Double heartRate;		// 心率值
	private Double oxygen;		// 血氧饱和度值
	private Date createdAt;		// 结果创建时间
	private Integer isUpload;		// 是否上传数据：1/上传， 0/未上传
	private String pidcard;
	private String testNumber;
	private String testNumberName;


	public EmotionResult() {
		this.aggressionM = 0.0;		// 激动值
		this.aggressionStatus = 0L;		// 激动状态：0/低，1/中，2/高
		this.stressM = 0.0;		// 压力值
		this.stressStatus = 0L;		// 压力状态：0/低，1/中，2/高
		this.tensionM = 0.0;		// 焦虑性值
		this.tensionStatus = 0L;		// 焦虑状态：0/低，1/中，2/高
		this.fatigue = 0.0;		// 疲劳
		this.fatigueStatus = 0L;		// 疲劳状态：0/低，1/中，2/高
		this.charmM = 0.0;		// 自信值
		this.charmStatus = 0L;		// 自信状态：0/低，1/中，2/高
		this.energyM = 0.0;		// 活力值
		this.energyStatus = 0L;		// 活力状态：0/低，1/中，2/高
		this.regulationM = 0.0;		// 自控性值
		this.regulationStatus = 0L;		// 自控性状态：0/低，1/中，2/高
		this.depressionM = 0.0;		// 压抑值
		this.depressionStatus = 0L;		// 压抑状态：0/低，1/中，2/高
	}

	public EmotionResult(String id){
		super(id);
	}
	
	@JsonSerialize(using = ToStringSerializer.class)
	public Long getMid() {
		return mid;
	}

	public void setMid(Long mid) {
		this.mid = mid;
	}
	
	@NotBlank(message="视频编号不能为空")
	@Size(min=0, max=32, message="视频编号长度不能超过 32 个字符")
	public String getVideoId() {
		return videoId;
	}

	public void setVideoId(String videoId) {
		this.videoId = videoId;
	}
	
	@NotNull(message="跟踪预警指数不能为空")
	public Double getTracking() {
		return tracking;
	}

	public void setTracking(Double tracking) {
		this.tracking = tracking;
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
	
	@NotNull(message="激动值不能为空")
	public Double getAggressionM() {
		return aggressionM;
	}

	public void setAggressionM(Double aggressionM) {
		this.aggressionM = aggressionM;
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
	
	@NotNull(message="焦虑状态不能为空")
	public Long getTensionStatus() {
		return tensionStatus;
	}

	public void setTensionStatus(Long tensionStatus) {
		this.tensionStatus = tensionStatus;
	}
	
	@NotNull(message="疲劳不能为空")
	public Double getFatigue() {
		return fatigue;
	}

	public void setFatigue(Double fatigue) {
		this.fatigue = fatigue;
	}
	
	@NotNull(message="疲劳状态不能为空")
	public Long getFatigueStatus() {
		return fatigueStatus;
	}

	public void setFatigueStatus(Long fatigueStatus) {
		this.fatigueStatus = fatigueStatus;
	}
	
	@NotNull(message="自信值不能为空")
	public Double getCharmM() {
		return charmM;
	}

	public void setCharmM(Double charmM) {
		this.charmM = charmM;
	}
	
	@NotNull(message="自信状态不能为空")
	public Long getCharmStatus() {
		return charmStatus;
	}

	public void setCharmStatus(Long charmStatus) {
		this.charmStatus = charmStatus;
	}
	
	@NotNull(message="活力值不能为空")
	public Double getEnergyM() {
		return energyM;
	}

	public void setEnergyM(Double energyM) {
		this.energyM = energyM;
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
	
	@NotNull(message="压抑状态不能为空")
	public Long getDepressionStatus() {
		return depressionStatus;
	}

	public void setDepressionStatus(Long depressionStatus) {
		this.depressionStatus = depressionStatus;
	}
	
	@NotNull(message="心率值不能为空")
	public Double getHeartRate() {
		return heartRate;
	}

	public void setHeartRate(Double heartRate) {
		this.heartRate = heartRate;
	}
	
	@NotNull(message="血氧饱和度值不能为空")
	public Double getOxygen() {
		return oxygen;
	}

	public void setOxygen(Double oxygen) {
		this.oxygen = oxygen;
	}
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@NotNull(message="结果创建时间不能为空")
	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
	@NotNull(message="是否上传数据不能为空")
	public Integer getIsUpload() {
		return isUpload;
	}

	public void setIsUpload(Integer isUpload) {
		this.isUpload = isUpload;
	}

	public String getPidcard() {
		return pidcard;
	}

	public void setPidcard(String pidcard) {
		this.pidcard = pidcard;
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
}