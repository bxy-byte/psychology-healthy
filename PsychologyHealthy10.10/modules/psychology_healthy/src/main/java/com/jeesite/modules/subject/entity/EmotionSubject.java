package com.jeesite.modules.subject.entity;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import com.alibaba.excel.enums.poi.VerticalAlignmentEnum;
import com.jeesite.common.entity.DataEntity;
import lombok.EqualsAndHashCode;

import java.util.Date;
@ExcelIgnoreUnannotated
@EqualsAndHashCode
public class EmotionSubject extends DataEntity<EmotionSubject> {
    private static final long serialVersionUID = 1L;
    private Long mid;		// m_id
    @ExcelProperty({"心理健康分析结果汇总", "视频编号"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String videoId;		// 视频编号
    @ExcelProperty({"心理健康分析结果汇总", "姓名"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String pname;		// 姓名
    @ExcelProperty({"心理健康分析结果汇总", "年龄"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long age;		// 年龄
    @ExcelProperty({"心理健康分析结果汇总", "性别"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String pgender;		// 性别
    @ExcelProperty({"心理健康分析结果汇总", "部值别"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String pposition;		// 部值别
    @ExcelProperty({"心理健康分析结果汇总", "部值别名称"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String ppositionName;		// 部值别
    @ExcelProperty({"心理健康分析结果汇总", "身份证"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String pidcard;
    @ExcelProperty({"心理健康分析结果汇总", "跟踪预警指数"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double tracking;		// 跟踪预警指数
    @ExcelProperty({"心理健康分析结果汇总", "跟踪预警状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long alarmStatus;		// 跟踪预警状态：0/未跟踪，1/低，2/中，3/高
    @ExcelProperty({"心理健康分析结果汇总", "综合心理"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double psychology;		// 综合心理
    @ExcelProperty({"心理健康分析结果汇总", "综合心理状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long psychologyStatus;		// 综合心理状态：0/正常，1/一般，2/关注
    @ExcelProperty({"心理健康分析结果汇总", "压力状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long pressureStatus;		// pressure_status
    @ExcelProperty({"心理健康分析结果汇总", "激动值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double aggressionM;		// 激动值
    @ExcelProperty({"心理健康分析结果汇总", "激动状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long aggressionStatus;		// 激动状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "压力值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double stressM;		// 压力值
    @ExcelProperty({"心理健康分析结果汇总", "压力状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long stressStatus;		// 压力状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "焦虑性值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double tensionM;		// 焦虑性值
    @ExcelProperty({"心理健康分析结果汇总", "焦虑状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long tensionStatus;		// 焦虑状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "疲劳"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double fatigue;		// 疲劳
    @ExcelProperty({"心理健康分析结果汇总", "疲劳状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long fatigueStatus;		// 疲劳状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "自信值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double charmM;		// 自信值
    @ExcelProperty({"心理健康分析结果汇总", "自信状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long charmStatus;		// 自信状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "活力值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double energyM;		// 活力值
    @ExcelProperty({"心理健康分析结果汇总", "活力状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long energyStatus;		// 活力状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "自控性值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double regulationM;		// 自控性值
    @ExcelProperty({"心理健康分析结果汇总", "自控性状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long regulationStatus;		// 自控性状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "压抑值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double depressionM;		// 压抑值
    @ExcelProperty({"心理健康分析结果汇总", "压抑状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long depressionStatus;		// 压抑状态：0/低，1/中，2/高
    @ExcelProperty({"心理健康分析结果汇总", "心率值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double heartRate;		// 心率值
    @ExcelProperty({"心理健康分析结果汇总", "血氧饱和度值"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Double oxygen;		// 血氧饱和度值
    @ExcelProperty({"心理健康分析结果汇总", "结果创建时间"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Date createdAt;		// 结果创建时间
    private Integer isUpload;		// 是否上传数据：1/上传， 0/未上传
    private Long sid;		// sid
    @ExcelProperty({"心理健康分析结果汇总", "当前照片存储路径"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String picPath;		// 当前照片存储路径
    @ExcelProperty({"心理健康分析结果汇总", "身份证照片存储路径"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String idPicPath;		// 身份证照片存储路径
    @ExcelProperty({"心理健康分析结果汇总", "红外照片存储路径"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String nirPicPath;		// 红外照片存储路径
//    @ExcelProperty({"心理健康分析结果汇总", "人脸特征信息"})
//    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String faceFeature;		// 人脸特征信息
    private String testNumber;
    @ExcelProperty({"心理健康分析结果汇总", "任务批次"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String testNumberName;

    public String getPpositionName() {
        return ppositionName;
    }

    public void setPpositionName(String ppositionName) {
        this.ppositionName = ppositionName;
    }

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
    @ExcelProperty({"心理健康分析结果汇总", "标注内容"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private String annotation;		// 标注内容
    @ExcelProperty({"心理健康分析结果汇总", "标注类型"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Long annotationType;		// 标注类型：0/未标注；1/心理评价；2/压力评价；3/其他
    @ExcelProperty({"心理健康分析结果汇总", "标注时间"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Date annotationAt;		// 标注时间
    @ExcelProperty({"心理健康分析结果汇总", "个体建模状态"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Integer modelingStatus;		// 个体建模状态：0/未建模; 1/建模完成
    @ExcelProperty({"心理健康分析结果汇总", "建模时间"})
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER)
    private Date modelingAt;		// 建模时间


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

    public Long getMid() {
        return mid;
    }

    public void setMid(Long mid) {
        this.mid = mid;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public String getPidcard() {
        return pidcard;
    }

    public void setPidcard(String pidcard) {
        this.pidcard = pidcard;
    }

    public Double getTracking() {
        return tracking;
    }

    public void setTracking(Double tracking) {
        this.tracking = tracking;
    }

    public Long getAlarmStatus() {
        return alarmStatus;
    }

    public void setAlarmStatus(Long alarmStatus) {
        this.alarmStatus = alarmStatus;
    }

    public Double getPsychology() {
        return psychology;
    }

    public void setPsychology(Double psychology) {
        this.psychology = psychology;
    }

    public Long getPressureStatus() {
        return pressureStatus;
    }

    public void setPressureStatus(Long pressureStatus) {
        this.pressureStatus = pressureStatus;
    }

    public Long getPsychologyStatus() {
        return psychologyStatus;
    }

    public void setPsychologyStatus(Long psychologyStatus) {
        this.psychologyStatus = psychologyStatus;
    }

    public Double getAggressionM() {
        return aggressionM;
    }

    public void setAggressionM(Double aggressionM) {
        this.aggressionM = aggressionM;
    }

    public Long getAggressionStatus() {
        return aggressionStatus;
    }

    public void setAggressionStatus(Long aggressionStatus) {
        this.aggressionStatus = aggressionStatus;
    }

    public Double getStressM() {
        return stressM;
    }

    public void setStressM(Double stressM) {
        this.stressM = stressM;
    }

    public Long getStressStatus() {
        return stressStatus;
    }

    public void setStressStatus(Long stressStatus) {
        this.stressStatus = stressStatus;
    }

    public Double getTensionM() {
        return tensionM;
    }

    public void setTensionM(Double tensionM) {
        this.tensionM = tensionM;
    }

    public Long getTensionStatus() {
        return tensionStatus;
    }


    public void setTensionStatus(Long tensionStatus) {
        this.tensionStatus = tensionStatus;
    }

    public Double getFatigue() {
        return fatigue;
    }

    public void setFatigue(Double fatigue) {
        this.fatigue = fatigue;
    }

    public Long getFatigueStatus() {
        return fatigueStatus;
    }

    public void setFatigueStatus(Long fatigueStatus) {
        this.fatigueStatus = fatigueStatus;
    }

    public Double getCharmM() {
        return charmM;
    }

    public void setCharmM(Double charmM) {
        this.charmM = charmM;
    }

    public Long getCharmStatus() {
        return charmStatus;
    }

    public void setCharmStatus(Long charmStatus) {
        this.charmStatus = charmStatus;
    }

    public Double getEnergyM() {
        return energyM;
    }

    public void setEnergyM(Double energyM) {
        this.energyM = energyM;
    }

    public Long getEnergyStatus() {
        return energyStatus;
    }

    public void setEnergyStatus(Long energyStatus) {
        this.energyStatus = energyStatus;
    }

    public Double getRegulationM() {
        return regulationM;
    }

    public void setRegulationM(Double regulationM) {
        this.regulationM = regulationM;
    }

    public Long getRegulationStatus() {
        return regulationStatus;
    }

    public void setRegulationStatus(Long regulationStatus) {
        this.regulationStatus = regulationStatus;
    }

    public Double getDepressionM() {
        return depressionM;
    }

    public void setDepressionM(Double depressionM) {
        this.depressionM = depressionM;
    }

    public Long getDepressionStatus() {
        return depressionStatus;
    }

    public void setDepressionStatus(Long depressionStatus) {
        this.depressionStatus = depressionStatus;
    }

    public Double getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(Double heartRate) {
        this.heartRate = heartRate;
    }

    public Double getOxygen() {
        return oxygen;
    }

    public void setOxygen(Double oxygen) {
        this.oxygen = oxygen;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getIsUpload() {
        return isUpload;
    }

    public void setIsUpload(Integer isUpload) {
        this.isUpload = isUpload;
    }

    public Long getSid() {
        return sid;
    }

    public void setSid(Long sid) {
        this.sid = sid;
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

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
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
