package com.jeesite.modules.emotion.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public class PsychologyStatus {

    private Integer totalCount;
    private Integer normalCount;
    private Integer commonlyCount;
    private Integer concernCount;
    private Integer untestCount;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date createdAt;
    public PsychologyStatus() {
    }

    public PsychologyStatus(Date createdAt) {
        this.createdAt = createdAt;
    }

    public PsychologyStatus(Integer totalCount, Integer normalCount, Integer commonlyCount, Integer concernCount, Integer untestCount) {
        this.totalCount = totalCount;
        this.normalCount = normalCount;
        this.commonlyCount = commonlyCount;
        this.concernCount = concernCount;
        this.untestCount = untestCount;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getCommonlyCount() {
        return commonlyCount;
    }

    public void setCommonlyCount(Integer commonlyCount) {
        this.commonlyCount = commonlyCount;
    }

    public Integer getConcernCount() {
        return concernCount;
    }

    public void setConcernCount(Integer concernCount) {
        this.concernCount = concernCount;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getNormalCount() {
        return normalCount;
    }

    public void setNormalCount(Integer normalCount) {
        this.normalCount = normalCount;
    }

    public Integer getUntestCount() {
        return untestCount;
    }

    public void setUntestCount(Integer untestCount) {
        this.untestCount = untestCount;
    }


}

