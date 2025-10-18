package com.jeesite.modules.emotion.entity;

/**
 * @program: PsychologyHealthy
 * @description: 性别预警
 * @author: ztf
 * @create: 2024-04-13 16:19
 **/

public class GenderWarning {

    private String pgender;
    private Integer normalCount;
    private Integer attentionCount;
    private Integer emphasisAttentionCount;

    public GenderWarning(String pgender, Integer normalCount, Integer attentionCount, Integer emphasisAttentionCount) {
        this.pgender = pgender;
        this.normalCount = normalCount;
        this.attentionCount = attentionCount;
        this.emphasisAttentionCount = emphasisAttentionCount;
    }

    public String getPgender() {
        return pgender;
    }

    public void setPgender(String pgender) {
        this.pgender = pgender;
    }

    public Integer getNormalCount() {
        return normalCount;
    }

    public void setNormalCount(Integer normalCount) {
        this.normalCount = normalCount;
    }

    public Integer getAttentionCount() {
        return attentionCount;
    }

    public void setAttentionCount(Integer attentionCount) {
        this.attentionCount = attentionCount;
    }

    public Integer getEmphasisAttentionCount() {
        return emphasisAttentionCount;
    }

    public void setEmphasisAttentionCount(Integer emphasisAttentionCount) {
        this.emphasisAttentionCount = emphasisAttentionCount;
    }
}
