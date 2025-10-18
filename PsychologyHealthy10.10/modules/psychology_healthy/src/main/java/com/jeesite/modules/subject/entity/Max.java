package com.jeesite.modules.subject.entity;

public class Max {
    private Double stressMMax;		// 压力值
    private Double aggressionMMax;		// 激动值
    private Double tensionMMax;		// 焦虑性值
    private Double fatigueMax;		// 疲劳
    private Double charmMax;		// 自信值
    private Double energyMax;		// 活力值
    private Double regulationMax;		// 自控性值
    private Double depressionMaxn;		// 压抑值

    public Max() {
    }

    public Max(Double stressMMax, Double aggressionMMax, Double tensionMMax, Double fatigueMax, Double charmMax, Double energyMax, Double regulationMax, Double depressionMaxn) {
        this.stressMMax = stressMMax;
        this.aggressionMMax = aggressionMMax;
        this.tensionMMax = tensionMMax;
        this.fatigueMax = fatigueMax;
        this.charmMax = charmMax;
        this.energyMax = energyMax;
        this.regulationMax = regulationMax;
        this.depressionMaxn = depressionMaxn;
    }

    public Double getStressMMax() {
        return stressMMax;
    }

    public void setStressMMax(Double stressMMax) {
        this.stressMMax = stressMMax;
    }

    public Double getAggressionMMax() {
        return aggressionMMax;
    }

    public void setAggressionMMax(Double aggressionMMax) {
        this.aggressionMMax = aggressionMMax;
    }

    public Double getTensionMMax() {
        return tensionMMax;
    }

    public void setTensionMMax(Double tensionMMax) {
        this.tensionMMax = tensionMMax;
    }

    public Double getFatigueMax() {
        return fatigueMax;
    }

    public void setFatigueMax(Double fatigueMax) {
        this.fatigueMax = fatigueMax;
    }

    public Double getCharmMax() {
        return charmMax;
    }

    public void setCharmMax(Double charmMax) {
        this.charmMax = charmMax;
    }

    public Double getEnergyMax() {
        return energyMax;
    }

    public void setEnergyMax(Double energyMax) {
        this.energyMax = energyMax;
    }

    public Double getRegulationMax() {
        return regulationMax;
    }

    public void setRegulationMax(Double regulationMax) {
        this.regulationMax = regulationMax;
    }

    public Double getDepressionMaxn() {
        return depressionMaxn;
    }

    public void setDepressionMaxn(Double depressionMaxn) {
        this.depressionMaxn = depressionMaxn;
    }
}
