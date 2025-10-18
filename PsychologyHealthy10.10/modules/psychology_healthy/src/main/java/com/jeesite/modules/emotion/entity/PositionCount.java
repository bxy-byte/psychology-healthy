package com.jeesite.modules.emotion.entity;

public class PositionCount {
    private Integer testNumber;
    private Integer normalCount;
    private Integer mediumCount;
    private Integer followCount;
    private String position;
    public PositionCount() {
    }

    public PositionCount(String position, Integer testNumber, Integer normalCount, Integer mediumCount, Integer followCount) {
        this.position = position;
        this.testNumber = testNumber;
        this.normalCount = normalCount;
        this.mediumCount = mediumCount;
        this.followCount = followCount;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Integer getTestNumber() {
        return testNumber;
    }

    public void setTestNumber(Integer testNumber) {
        this.testNumber = testNumber;
    }

    public Integer getNormalCount() {
        return normalCount;
    }

    public void setNormalCount(Integer normalCount) {
        this.normalCount = normalCount;
    }

    public Integer getMediumCount() {
        return mediumCount;
    }

    public void setMediumCount(Integer mediumCount) {
        this.mediumCount = mediumCount;
    }

    public Integer getFollowCount() {
        return followCount;
    }

    public void setFollowCount(Integer followCount) {
        this.followCount = followCount;
    }


}
