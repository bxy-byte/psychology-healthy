package com.jeesite.modules.export.entity;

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
import com.univocity.parsers.annotations.Parsed;

/**
 * emotion_resultEntity
 * @author szj
 * @version 2024-05-16
 */
@Table(name="emotion_result", alias="a", label="emotion_resultpro信息", columns={
		@Column(name="m_id", attrName="mid", label="m_id", isPK=true),
		@Column(name="video_id", attrName="videoId", label="视频编号"),
		@Column(name="pidcard", attrName="pidcard", label="身份证信息"),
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
		@Column(name="test_number_name", attrName="testNumberName", label="测试任务", queryType=QueryType.LIKE),
	}, orderBy="a.m_id DESC"
)
public class EmotionResultExport extends DataEntity<EmotionResultExport> {
	
	private static final long serialVersionUID = 1L;
	//	@Parsed(field = "mid")
	private String mid;		// m_id
	@Parsed(field = "videoId")
	private String videoId;		// 视频编号
	@Parsed(field = "pidcard")
	private String pidcard;
	@Parsed(field = "alarmStatus")
	private String alarmStatus;		// 跟踪预警状态：0/未跟踪，1/低，2/中，3/高
	@Parsed(field = "psychology")
	private String psychology;		// 综合心理
	@Parsed(field = "pressureStatus")
	private String pressureStatus;		// pressure_status
	@Parsed(field = "psychologyStatus")
	private String psychologyStatus;		// 综合心理状态：0/正常，1/一般，2/关注
	@Parsed(field = "tracking")
	private String tracking;		// 跟踪预警指数
	@Parsed(field = "aggressionStatus")
	private String aggressionStatus;		// 激动状态：0/低，1/中，2/高
	@Parsed(field = "stressM")
	private String stressM;		// 压力值
	@Parsed(field = "stressStatus")
	private String stressStatus;		// 压力状态：0/低，1/中，2/高
	@Parsed(field = "tensionM")
	private String tensionM;		// 焦虑性值
	@Parsed(field = "aggressionM")
	private String aggressionM;		// 激动值
	@Parsed(field = "fatigue")
	private String fatigue;		// 疲劳
	@Parsed(field = "fatigueStatus")
	private String fatigueStatus;		// 疲劳状态：0/低，1/中，2/高
	@Parsed(field = "charmM")
	private String charmM;		// 自信值
	@Parsed(field = "tensionStatus")
	private String tensionStatus;		// 焦虑状态：0/低，1/中，2/高
	@Parsed(field = "charmStatus")
	private String charmStatus;		// 自信状态：0/低，1/中，2/高
	@Parsed(field = "energyStatus")
	private String energyStatus;		// 活力状态：0/低，1/中，2/高
	@Parsed(field = "regulationM")
	private String regulationM;		// 自控性值
	@Parsed(field = "regulationStatus")
	private String regulationStatus;		// 自控性状态：0/低，1/中，2/高
	@Parsed(field = "depressionM")
	private String depressionM;		// 压抑值
	@Parsed(field = "energyM")
	private String energyM;		// 活力值
	@Parsed(field = "depressionStatus")
	private String depressionStatus;		// 压抑状态：0/低，1/中，2/高
	@Parsed(field = "oxygen")
	private String oxygen;		// 血氧饱和度值
	@Parsed(field = "createdAts")
	private String createdAts;		// 结果创建时间
	@Parsed(field = "isUpload")
	private String isUpload;		// 是否上传数据：1/上传， 0/未上传
	@Parsed(field = "heartRate")
	private String heartRate;		// 心率值
	@Parsed(field = "testNumber")
	private String testNumber;
	@Parsed(field = "testNumberName")
	private String testNumberName;

	public EmotionResultExport() {
		this(null);
	}

	public EmotionResultExport(String id){
		super(id);
	}

	@JsonSerialize(using = ToStringSerializer.class)
	public String getMid() {
		return mid;
	}

	public void setMid(String mid) {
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

	@NotBlank(message="身份证信息不能为空")
	@Size(min=0, max=18, message="身份证信息长度不能超过 18 个字符")
	public String getPidcard() {
		return pidcard;
	}

	public void setPidcard(String pidcard) {
		this.pidcard = pidcard;
	}

	@NotNull(message="跟踪预警指数不能为空")
	public String getTracking() {
		return tracking;
	}

	public void setTracking(String tracking) {
		this.tracking = tracking;
	}

	@NotNull(message="跟踪预警状态不能为空")
	public String getAlarmStatus() {
		return alarmStatus;
	}

	public void setAlarmStatus(String alarmStatus) {
		this.alarmStatus = alarmStatus;
	}

	@NotNull(message="综合心理不能为空")
	public String getPsychology() {
		return psychology;
	}

	public void setPsychology(String psychology) {
		this.psychology = psychology;
	}

	@NotNull(message="pressure_status不能为空")
	public String getPressureStatus() {
		return pressureStatus;
	}

	public void setPressureStatus(String pressureStatus) {
		this.pressureStatus = pressureStatus;
	}

	@NotNull(message="综合心理状态不能为空")
	public String getPsychologyStatus() {
		return psychologyStatus;
	}

	public void setPsychologyStatus(String psychologyStatus) {
		this.psychologyStatus = psychologyStatus;
	}

	@NotNull(message="激动值不能为空")
	public String getAggressionM() {
		return aggressionM;
	}

	public void setAggressionM(String aggressionM) {
		this.aggressionM = aggressionM;
	}

	@NotNull(message="激动状态不能为空")
	public String getAggressionStatus() {
		return aggressionStatus;
	}

	public void setAggressionStatus(String aggressionStatus) {
		this.aggressionStatus = aggressionStatus;
	}

	@NotNull(message="压力值不能为空")
	public String getStressM() {
		return stressM;
	}

	public void setStressM(String stressM) {
		this.stressM = stressM;
	}

	@NotNull(message="压力状态不能为空")
	public String getStressStatus() {
		return stressStatus;
	}

	public void setStressStatus(String stressStatus) {
		this.stressStatus = stressStatus;
	}

	@NotNull(message="焦虑性值不能为空")
	public String getTensionM() {
		return tensionM;
	}

	public void setTensionM(String tensionM) {
		this.tensionM = tensionM;
	}

	@NotNull(message="焦虑状态不能为空")
	public String getTensionStatus() {
		return tensionStatus;
	}

	public void setTensionStatus(String tensionStatus) {
		this.tensionStatus = tensionStatus;
	}

	@NotNull(message="疲劳不能为空")
	public String getFatigue() {
		return fatigue;
	}

	public void setFatigue(String fatigue) {
		this.fatigue = fatigue;
	}

	@NotNull(message="疲劳状态不能为空")
	public String getFatigueStatus() {
		return fatigueStatus;
	}

	public void setFatigueStatus(String fatigueStatus) {
		this.fatigueStatus = fatigueStatus;
	}

	@NotNull(message="自信值不能为空")
	public String getCharmM() {
		return charmM;
	}

	public void setCharmM(String charmM) {
		this.charmM = charmM;
	}

	@NotNull(message="自信状态不能为空")
	public String getCharmStatus() {
		return charmStatus;
	}

	public void setCharmStatus(String charmStatus) {
		this.charmStatus = charmStatus;
	}

	@NotNull(message="活力值不能为空")
	public String getEnergyM() {
		return energyM;
	}

	public void setEnergyM(String energyM) {
		this.energyM = energyM;
	}

	@NotNull(message="活力状态不能为空")
	public String getEnergyStatus() {
		return energyStatus;
	}

	public void setEnergyStatus(String energyStatus) {
		this.energyStatus = energyStatus;
	}

	@NotNull(message="自控性值不能为空")
	public String getRegulationM() {
		return regulationM;
	}

	public void setRegulationM(String regulationM) {
		this.regulationM = regulationM;
	}

	@NotNull(message="自控性状态不能为空")
	public String getRegulationStatus() {
		return regulationStatus;
	}

	public void setRegulationStatus(String regulationStatus) {
		this.regulationStatus = regulationStatus;
	}

	@NotNull(message="压抑值不能为空")
	public String getDepressionM() {
		return depressionM;
	}

	public void setDepressionM(String depressionM) {
		this.depressionM = depressionM;
	}

	@NotNull(message="压抑状态不能为空")
	public String getDepressionStatus() {
		return depressionStatus;
	}

	public void setDepressionStatus(String depressionStatus) {
		this.depressionStatus = depressionStatus;
	}

	@NotNull(message="心率值不能为空")
	public String getHeartRate() {
		return heartRate;
	}

	public void setHeartRate(String heartRate) {
		this.heartRate = heartRate;
	}

	@NotNull(message="血氧饱和度值不能为空")
	public String getOxygen() {
		return oxygen;
	}

	public void setOxygen(String oxygen) {
		this.oxygen = oxygen;
	}



	@NotNull(message="是否上传数据不能为空")
	public String getIsUpload() {
		return isUpload;
	}

	public void setIsUpload(String isUpload) {
		this.isUpload = isUpload;
	}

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