package com.jeesite.modules.export.entity;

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
import com.univocity.parsers.annotations.Parsed;
import org.bytedeco.opencv.presets.opencv_core;

/**
 * subject_informationEntity
 *
 * @author ztf
 * @version 2024-05-16
 */
@Table(name = "subject_information", alias = "a", label = "emotion_information信息", columns = {
        @Column(name = "sid", attrName = "sid", label = "sid", isPK = true),
        @Column(name = "pidcard", attrName = "pidcard", label = "身份证号"),
        @Column(name = "pic_path", attrName = "picPath", label = "当前照片存储路径"),
        @Column(name = "id_pic_path", attrName = "idPicPath", label = "身份证照片存储路径"),
        @Column(name = "nir_pic_path", attrName = "nirPicPath", label = "红外照片存储路径"),
        @Column(name = "face_feature", attrName = "faceFeature", label = "人脸特征信息"),
        @Column(name = "pname", attrName = "pname", label = "姓名"),
        @Column(name = "age", attrName = "age", label = "年龄", isUpdateForce = true),
        @Column(name = "pgender", attrName = "pgender", label = "性别"),
        @Column(name = "pposition", attrName = "pposition", label = "部值别"),
        @Column(name = "pposition_name", attrName = "ppositionName", label = "部值别名称", queryType = QueryType.LIKE),
        @Column(name = "created_at", attrName = "createdAt", label = "created_at"),
        @Column(name = "psychology_bmin", attrName = "psychologyBmin", label = "psychology_bmin"),
        @Column(name = "psychology_bmax", attrName = "psychologyBmax", label = "psychology_bmax"),
        @Column(name = "tracking_bmin", attrName = "trackingBmin", label = "tracking_bmin"),
        @Column(name = "tracking_bmax", attrName = "trackingBmax", label = "tracking_bmax"),
        @Column(name = "aggression_bmin", attrName = "aggressionBmin", label = "攻击性正常范围下限"),
        @Column(name = "aggression_bmax", attrName = "aggressionBmax", label = "攻击性正常范围上限"),
        @Column(name = "stress_bmin", attrName = "stressBmin", label = "压力正常范围下限"),
        @Column(name = "stress_bmax", attrName = "stressBmax", label = "压力正常范围上限"),
        @Column(name = "tension_bmin", attrName = "tensionBmin", label = "焦虑正常范围下限"),
        @Column(name = "tension_bmax", attrName = "tensionBmax", label = "焦虑正常范围上限"),
        @Column(name = "fatigue_bmin", attrName = "fatigueBmin", label = "疲劳度正常范围下限"),
        @Column(name = "fatigue_bmax", attrName = "fatigueBmax", label = "疲劳度正常范围上限"),
        @Column(name = "charm_bmin", attrName = "charmBmin", label = "自信正常范围下限"),
        @Column(name = "charm_bmax", attrName = "charmBmax", label = "自信正常范围上限"),
        @Column(name = "energy_bmin", attrName = "energyBmin", label = "活力正常范围下限"),
        @Column(name = "energy_bmax", attrName = "energyBmax", label = "活力正常范围上限"),
        @Column(name = "regulation_bmin", attrName = "regulationBmin", label = "自控正常范围下限"),
        @Column(name = "regulation_bmax", attrName = "regulationBmax", label = "自控正常范围上限"),
        @Column(name = "depression_bmin", attrName = "depressionBmin", label = "压抑正常范围下限"),
        @Column(name = "depression_bmax", attrName = "depressionBmax", label = "压抑正常范围上限"),
        @Column(name = "annotation", attrName = "annotation", label = "标注内容"),
        @Column(name = "annotation_type", attrName = "annotationType", label = "标注类型", comment = "标注类型：0/未标注；1/心理评价；2/压力评价；3/其他"),
        @Column(name = "annotation_at", attrName = "annotationAt", label = "标注时间"),
        @Column(name = "modeling_status", attrName = "modelingStatus", label = "个体建模状态", comment = "个体建模状态：0/未建模; 1/建模完成"),
        @Column(name = "modeling_at", attrName = "modelingAt", label = "建模时间"),
}, orderBy = "a.sid DESC"
)
public class SubjectInformationExport extends DataEntity<SubjectInformationExport> {

    private static final long serialVersionUID = 1L;
    private Long sid;        // sid
    @Parsed(field = "pidcard")
    private String pidcard;        // 身份证号
    @Parsed(field = "picPath")
    private String picPath;        // 当前照片存储路径
    @Parsed(field = "idPicPath")
    private String idPicPath;        // 身份证照片存储路径
    @Parsed(field = "nirPicPath")
    private String nirPicPath;        // 红外照片存储路径
    //	@Parsed(field ="faceFeature" )
    private String faceFeature;        // 人脸特征信息
    @Parsed(field = "pname")
    private String pname;        // 姓名
    @Parsed(field = "age")
    private String age;        // 年龄
    @Parsed(field = "pgender")
    private String pgender;        // 性别
    @Parsed(field = "pposition")
    private String pposition;        // 部值别
    @Parsed(field = "ppositionName")
    private String ppositionName;        // 部值别名称
    @Parsed(field = "createdAts")
    private String createdAts;        // created_at
    @Parsed(field = "psychologyBmin")
    private String psychologyBmin;        // psychology_bmin
    @Parsed(field = "psychologyBmax")
    private String psychologyBmax;        // psychology_bmax
    @Parsed(field = "trackingBmin")
    private String trackingBmin;        // tracking_bmin
    @Parsed(field = "trackingBmax")
    private String trackingBmax;        // tracking_bmax
    @Parsed(field = "aggressionBmin")
    private String aggressionBmin;        // 攻击性正常范围下限
    @Parsed(field = "aggressionBmax")
    private String aggressionBmax;        // 攻击性正常范围上限
    @Parsed(field = "stressBmin")
    private String stressBmin;        // 压力正常范围下限
    @Parsed(field = "stressBmax")
    private String stressBmax;        // 压力正常范围上限
    @Parsed(field = "tensionBmin")
    private String tensionBmin;        // 焦虑正常范围下限
    @Parsed(field = "tensionBmax")
    private String tensionBmax;        // 焦虑正常范围上限
    @Parsed(field = "fatigueBmin")
    private String fatigueBmin;        // 疲劳度正常范围下限
    @Parsed(field = "fatigueBmax")
    private String fatigueBmax;        // 疲劳度正常范围上限
    @Parsed(field = "charmBmin")
    private String charmBmin;        // 自信正常范围下限
    @Parsed(field = "charmBmax")
    private String charmBmax;        // 自信正常范围上限
    @Parsed(field = "energyBmin")
    private String energyBmin;        // 活力正常范围下限
    @Parsed(field = "energyBmax")
    private String energyBmax;        // 活力正常范围上限
    @Parsed(field = "regulationBmin")
    private String regulationBmin;        // 自控正常范围下限
    @Parsed(field = "regulationBmax")
    private String regulationBmax;        // 自控正常范围上限
    @Parsed(field = "depressionBmin")
    private String depressionBmin;        // 压抑正常范围下限
    @Parsed(field = "depressionBmax")
    private String depressionBmax;        // 压抑正常范围上限
    @Parsed(field = "annotation")
    private String annotation;        // 标注内容
    @Parsed(field = "annotationType")
    private String annotationType;        // 标注类型：0/未标注；1/心理评价；2/压力评价；3/其他
    @Parsed(field = "annotationAt")
    private String annotationAt;        // 标注时间
    @Parsed(field = "modelingStatus")
    private String modelingStatus;        // 个体建模状态：0/未建模; 1/建模完成
    @Parsed(field = "modelingAt")
    private String modelingAt;        // 建模时间

    public SubjectInformationExport() {
        this(null);
    }

    public SubjectInformationExport(String id) {
        super(id);
    }

    @JsonSerialize(using = ToStringSerializer.class)
    public Long getSid() {
        return sid;
    }

    public void setSid(Long sid) {
        this.sid = sid;
    }

    @NotBlank(message = "身份证号不能为空")
    @Size(min = 0, max = 18, message = "身份证号长度不能超过 18 个字符")
    public String getPidcard() {
        return pidcard;
    }

    public void setPidcard(String pidcard) {
        this.pidcard = pidcard;
    }

    @Size(min = 0, max = 255, message = "当前照片存储路径长度不能超过 255 个字符")
    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }

    @Size(min = 0, max = 255, message = "身份证照片存储路径长度不能超过 255 个字符")
    public String getIdPicPath() {
        return idPicPath;
    }

    public void setIdPicPath(String idPicPath) {
        this.idPicPath = idPicPath;
    }

    @Size(min = 0, max = 255, message = "红外照片存储路径长度不能超过 255 个字符")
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

    @NotBlank(message = "姓名不能为空")
    @Size(min = 0, max = 20, message = "姓名长度不能超过 20 个字符")
    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }


    @NotBlank(message = "性别不能为空")
    @Size(min = 0, max = '男', message = "性别长度不能超过 ＇男＇ 个字符")
    public String getPgender() {
        return pgender;
    }

    public void setPgender(String pgender) {
        this.pgender = pgender;
    }

    @NotBlank(message = "部值别不能为空")
    @Size(min = 0, max = 20, message = "部值别长度不能超过 20 个字符")
    public String getPposition() {
        return pposition;
    }

    public void setPposition(String pposition) {
        this.pposition = pposition;
    }

    @NotBlank(message = "部值别名称不能为空")
    @Size(min = 0, max = 20, message = "部值别名称长度不能超过 20 个字符")
    public String getPpositionName() {
        return ppositionName;
    }

    public void setPpositionName(String ppositionName) {
        this.ppositionName = ppositionName;
    }

    @Size(min = 0, max = 255, message = "标注内容长度不能超过 255 个字符")
    public String getAnnotation() {
        return annotation;
    }

    public void setAnnotation(String annotation) {
        this.annotation = annotation;
    }


}