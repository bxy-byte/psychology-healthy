package com.jeesite.modules.emotion.entity;

import com.alibaba.excel.annotation.ExcelProperty;

import java.util.Date;

public class ResultExport {
    private Long sid;		// sid
    @ExcelProperty({"个人评测结果", "身份证号"})
    private String pidcard;		// 身份证号
    private String picPath;		// 当前照片存储路径
    private String idPicPath;		// 身份证照片存储路径
    private String nirPicPath;		// 红外照片存储路径
    private String faceFeature;		// 人脸特征信息
    @ExcelProperty({"个人评测结果", "姓名"})
    private String pname;		// 姓名
    @ExcelProperty({"个人评测结果", "年龄"})
    private Long page;		// 年龄
    @ExcelProperty({"个人评测结果", "性别"})
    private String pgender;		// 性别
    @ExcelProperty({"个人评测结果", "部职别"})
    private String pposition;		// 部值别
    @ExcelProperty({"个人评测结果", "创建时间"})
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

    public Long getSid() {
        return sid;
    }

    public void setSid(Long sid) {
        this.sid = sid;
    }

    public String getPidcard() {
        return pidcard;
    }

    public void setPidcard(String pidcard) {
        this.pidcard = pidcard;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }

    public String getIdPicPath() {
        return idPicPath;
    }

    public void setIdPicPath(String idPicPath) {
        this.idPicPath = idPicPath;
    }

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

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public Long getPage() {
        return page;
    }

    public void setPage(Long page) {
        this.page = page;
    }

    public String getPgender() {
        return pgender;
    }

    public void setPgender(String pgender) {
        this.pgender = pgender;
    }

    public String getPposition() {
        return pposition;
    }

    public void setPposition(String pposition) {
        this.pposition = pposition;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Double getPsychologyBmin() {
        return psychologyBmin;
    }

    public void setPsychologyBmin(Double psychologyBmin) {
        this.psychologyBmin = psychologyBmin;
    }

    public Double getPsychologyBmax() {
        return psychologyBmax;
    }

    public void setPsychologyBmax(Double psychologyBmax) {
        this.psychologyBmax = psychologyBmax;
    }

    public Double getTrackingBmin() {
        return trackingBmin;
    }

    public void setTrackingBmin(Double trackingBmin) {
        this.trackingBmin = trackingBmin;
    }

    public Double getTrackingBmax() {
        return trackingBmax;
    }

    public void setTrackingBmax(Double trackingBmax) {
        this.trackingBmax = trackingBmax;
    }

    public Double getAggressionBmin() {
        return aggressionBmin;
    }

    public void setAggressionBmin(Double aggressionBmin) {
        this.aggressionBmin = aggressionBmin;
    }

    public Double getAggressionBmax() {
        return aggressionBmax;
    }

    public void setAggressionBmax(Double aggressionBmax) {
        this.aggressionBmax = aggressionBmax;
    }

    public Double getStressBmin() {
        return stressBmin;
    }

    public void setStressBmin(Double stressBmin) {
        this.stressBmin = stressBmin;
    }

    public Double getStressBmax() {
        return stressBmax;
    }

    public void setStressBmax(Double stressBmax) {
        this.stressBmax = stressBmax;
    }

    public Double getTensionBmin() {
        return tensionBmin;
    }

    public void setTensionBmin(Double tensionBmin) {
        this.tensionBmin = tensionBmin;
    }

    public Double getTensionBmax() {
        return tensionBmax;
    }

    public void setTensionBmax(Double tensionBmax) {
        this.tensionBmax = tensionBmax;
    }

    public Double getFatigueBmin() {
        return fatigueBmin;
    }

    public void setFatigueBmin(Double fatigueBmin) {
        this.fatigueBmin = fatigueBmin;
    }

    public Double getFatigueBmax() {
        return fatigueBmax;
    }

    public void setFatigueBmax(Double fatigueBmax) {
        this.fatigueBmax = fatigueBmax;
    }

    public Double getCharmBmin() {
        return charmBmin;
    }

    public void setCharmBmin(Double charmBmin) {
        this.charmBmin = charmBmin;
    }

    public Double getCharmBmax() {
        return charmBmax;
    }

    public void setCharmBmax(Double charmBmax) {
        this.charmBmax = charmBmax;
    }

    public Double getEnergyBmin() {
        return energyBmin;
    }

    public void setEnergyBmin(Double energyBmin) {
        this.energyBmin = energyBmin;
    }

    public Double getEnergyBmax() {
        return energyBmax;
    }

    public void setEnergyBmax(Double energyBmax) {
        this.energyBmax = energyBmax;
    }

    public Double getRegulationBmin() {
        return regulationBmin;
    }

    public void setRegulationBmin(Double regulationBmin) {
        this.regulationBmin = regulationBmin;
    }

    public Double getRegulationBmax() {
        return regulationBmax;
    }

    public void setRegulationBmax(Double regulationBmax) {
        this.regulationBmax = regulationBmax;
    }

    public Double getDepressionBmin() {
        return depressionBmin;
    }

    public void setDepressionBmin(Double depressionBmin) {
        this.depressionBmin = depressionBmin;
    }

    public Double getDepressionBmax() {
        return depressionBmax;
    }

    public void setDepressionBmax(Double depressionBmax) {
        this.depressionBmax = depressionBmax;
    }

    public String getAnnotation() {
        return annotation;
    }

    public void setAnnotation(String annotation) {
        this.annotation = annotation;
    }

    public Long getAnnotationType() {
        return annotationType;
    }

    public void setAnnotationType(Long annotationType) {
        this.annotationType = annotationType;
    }

    public Date getAnnotationAt() {
        return annotationAt;
    }

    public void setAnnotationAt(Date annotationAt) {
        this.annotationAt = annotationAt;
    }

    public Integer getModelingStatus() {
        return modelingStatus;
    }

    public void setModelingStatus(Integer modelingStatus) {
        this.modelingStatus = modelingStatus;
    }

    public Date getModelingAt() {
        return modelingAt;
    }

    public void setModelingAt(Date modelingAt) {
        this.modelingAt = modelingAt;
    }
}
