package com.jeesite.modules.subject.entity;

public class Min {
    private Double stressMMin;		// 压力值
    private Double aggressionMMin;		// 激动值
    private Double tensionMMin;		// 焦虑性值
    private Double fatigueMin;		// 疲劳
    private Double charmMin;		// 自信值
    private Double energyMin;		// 活力值
    private Double regulationMin;		// 自控性值
    private Double depressionMin;		// 压抑值

    public Min() {
    }

    public Min(Double stressMMin, Double aggressionMMin, Double tensionMMin, Double fatigueMin, Double charmMin, Double energyMin, Double regulationMin, Double depressionMin) {
        this.stressMMin = stressMMin;
        this.aggressionMMin = aggressionMMin;
        this.tensionMMin = tensionMMin;
        this.fatigueMin = fatigueMin;
        this.charmMin = charmMin;
        this.energyMin = energyMin;
        this.regulationMin = regulationMin;
        this.depressionMin = depressionMin;
    }

    public Double getStressMMin() {
        return stressMMin;
    }

    public void setStressMMin(Double stressMMin) {
        this.stressMMin = stressMMin;
    }

    public Double getAggressionMMin() {
        return aggressionMMin;
    }

    public void setAggressionMMin(Double aggressionMMin) {
        this.aggressionMMin = aggressionMMin;
    }

    public Double getTensionMMin() {
        return tensionMMin;
    }

    public void setTensionMMin(Double tensionMMin) {
        this.tensionMMin = tensionMMin;
    }

    public Double getFatigueMin() {
        return fatigueMin;
    }

    public void setFatigueMin(Double fatigueMin) {
        this.fatigueMin = fatigueMin;
    }

    public Double getCharmMin() {
        return charmMin;
    }

    public void setCharmMin(Double charmMin) {
        this.charmMin = charmMin;
    }

    public Double getEnergyMin() {
        return energyMin;
    }

    public void setEnergyMin(Double energyMin) {
        this.energyMin = energyMin;
    }

    public Double getRegulationMin() {
        return regulationMin;
    }

    public void setRegulationMin(Double regulationMin) {
        this.regulationMin = regulationMin;
    }

    public Double getDepressionMin() {
        return depressionMin;
    }

    public void setDepressionMin(Double depressionMin) {
        this.depressionMin = depressionMin;
    }
}
