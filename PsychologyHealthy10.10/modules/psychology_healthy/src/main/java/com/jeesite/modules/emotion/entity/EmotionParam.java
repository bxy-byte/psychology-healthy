package com.jeesite.modules.emotion.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import javax.validation.constraints.NotNull;

import com.jeesite.common.entity.DataEntity;
import com.jeesite.common.mybatis.annotation.Column;
import com.jeesite.common.mybatis.annotation.Table;
import com.jeesite.common.mybatis.mapper.query.QueryType;

/**
 * emotion_paramEntity
 * @author ztf
 * @version 2024-03-04
 */
@Table(name="emotion_param", alias="a", label="emotion_param信息", columns={
		@Column(name="sid", attrName="sid", label="sid", isPK=true),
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
	}, orderBy="a.sid DESC"
)
public class EmotionParam extends DataEntity<EmotionParam> {
	
	private static final long serialVersionUID = 1L;
	private Long sid;		// sid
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

	public EmotionParam() {
		this(null);
	}
	
	public EmotionParam(String id){
		super(id);
	}
	
	@JsonSerialize(using = ToStringSerializer.class)
	public Long getSid() {
		return sid;
	}

	public void setSid(Long sid) {
		this.sid = sid;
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
	
}