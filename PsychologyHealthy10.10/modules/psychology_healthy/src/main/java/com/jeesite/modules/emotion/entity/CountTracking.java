package com.jeesite.modules.emotion.entity;

public class CountTracking {
    private String currentTime;
    private Integer unTrackingCount;
    private Integer lowCount;
    private Integer mediumCount;
    private Integer highCount;
    private Integer totalCount;

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public CountTracking() {
    }

    public CountTracking(String currentTime, Integer unTrackingCount, Integer lowCount, Integer mediumCount, Integer highCount) {
        this.currentTime = currentTime;
        this.unTrackingCount = unTrackingCount;
        this.lowCount = lowCount;
        this.mediumCount = mediumCount;
        this.highCount = highCount;

    }

    public String getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(String currentTime) {
        this.currentTime = currentTime;
    }

    public Integer getUnTrackingCount() {
        return unTrackingCount;
    }

    public void setUnTrackingCount(Integer unTrackingCount) {
        this.unTrackingCount = unTrackingCount;
    }

    public Integer getLowCount() {
        return lowCount;
    }

    public void setLowCount(Integer lowCount) {
        this.lowCount = lowCount;
    }

    public Integer getMediumCount() {
        return mediumCount;
    }

    public void setMediumCount(Integer mediumCount) {
        this.mediumCount = mediumCount;
    }

    public Integer getHighCount() {
        return highCount;
    }

    public void setHighCount(Integer highCount) {
        this.highCount = highCount;
    }
}
