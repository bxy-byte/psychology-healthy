package com.jeesite.modules.subject.entity;

public class Avg {
    private Double stressAvg;		// 压力值
    private Double aggressionAvg;		// 激动值
    private Double tensionAvg;		// 焦虑性值
    private Double fatigueAvg;		// 疲劳
    private Double charmAvg;		// 自信值
    private Double energyAvg;		// 活力值
    private Double regulationAvg;		// 自控性值
    private Double depressionAvg;		// 压抑值

    public Avg() {
    }

    public Avg(Double stressAvg, Double aggressionAvg, Double tensionAvg, Double fatigueAvg, Double charmAvg, Double energyAvg, Double regulationAvg, Double depressionAvg) {
        this.stressAvg = stressAvg;
        this.aggressionAvg = aggressionAvg;
        this.tensionAvg = tensionAvg;
        this.fatigueAvg = fatigueAvg;
        this.charmAvg = charmAvg;
        this.energyAvg = energyAvg;
        this.regulationAvg = regulationAvg;
        this.depressionAvg = depressionAvg;
    }

    public Double getStressAvg() {
        return stressAvg;
    }

    public void setStressAvg(Double stressAvg) {
        this.stressAvg = stressAvg;
    }

    public Double getAggressionAvg() {
        return aggressionAvg;
    }

    public void setAggressionAvg(Double aggressionAvg) {
        this.aggressionAvg = aggressionAvg;
    }

    public Double getTensionAvg() {
        return tensionAvg;
    }

    public void setTensionAvg(Double tensionAvg) {
        this.tensionAvg = tensionAvg;
    }

    public Double getFatigueAvg() {
        return fatigueAvg;
    }

    public void setFatigueAvg(Double fatigueAvg) {
        this.fatigueAvg = fatigueAvg;
    }

    public Double getCharmAvg() {
        return charmAvg;
    }

    public void setCharmAvg(Double charmAvg) {
        this.charmAvg = charmAvg;
    }

    public Double getEnergyAvg() {
        return energyAvg;
    }

    public void setEnergyAvg(Double energyAvg) {
        this.energyAvg = energyAvg;
    }

    public Double getRegulationAvg() {
        return regulationAvg;
    }

    public void setRegulationAvg(Double regulationAvg) {
        this.regulationAvg = regulationAvg;
    }

    public Double getDepressionAvg() {
        return depressionAvg;
    }

    public void setDepressionAvg(Double depressionAvg) {
        this.depressionAvg = depressionAvg;
    }
}
