package com.jeesite.modules.subject.entity;

public class PersonnelManagement {
    private String pidcard;
    private String pname;
    private Long age;
    private String pgender;
    private String pposition;
    private Long annotationType;
    private Integer modelingStatus;
    private Integer normalCount;
    private Integer attentionCount;
    private Integer emphasisAttentionCount;
    public PersonnelManagement(String pidcard, String pname, Long age, String pgender, String pposition, Long annotationType, Integer modelingStatus, Integer normalCount, Integer attentionCount, Integer emphasisAttentionCount) {
        this.pidcard = pidcard;
        this.pname = pname;
        this.age = age;
        this.pgender = pgender;
        this.pposition = pposition;
        this.annotationType = annotationType;
        this.modelingStatus = modelingStatus;
        this.normalCount = normalCount;
        this.attentionCount = attentionCount;
        this.emphasisAttentionCount = emphasisAttentionCount;
    }

    public String getPidcard() {
        return pidcard;
    }

    public void setPidcard(String pidcard) {
        this.pidcard = pidcard;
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

    public Long getAnnotationType() {
        return annotationType;
    }

    public void setAnnotationType(Long annotationType) {
        this.annotationType = annotationType;
    }

    public Integer getModelingStatus() {
        return modelingStatus;
    }

    public void setModelingStatus(Integer modelingStatus) {
        this.modelingStatus = modelingStatus;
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
