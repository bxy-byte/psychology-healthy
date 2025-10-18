package com.jeesite.modules.emotion.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jeesite.common.entity.BaseEntity;
import com.jeesite.common.entity.DataEntity;
import com.jeesite.modules.subject.entity.SubjectInformation;

import java.util.List;

/**
 * @program: jeesite4
 * @description: 统计数据
 * @author: 张腾飞
 * @create: 2024-03-12 21:16
 **/

public class StatisticalData{
    private static final long serialVersionUID = 1L;
    private String month;
    private Integer monthCount;
    private Integer totalCount;         //测评总数量
    private Integer normalCount;		// 评测结果正常数量
    private Integer commonlyCount;		// 评测结果一般数量
    private Integer concernCount;		// 评测结果关注数量

    public StatisticalData() {
        this.monthCount = 0;
        this.totalCount = 0;
        this.normalCount = 0;
        this.commonlyCount = 0;
        this.concernCount = 0;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Integer getMonthCount() {
        return monthCount;
    }

    public void setMonthCount(Integer monthCount) {
        this.monthCount = monthCount;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getNormalCount() {
        return normalCount;
    }

    public void setNormalCount(Integer normalCount) {
        this.normalCount = normalCount;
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
}


