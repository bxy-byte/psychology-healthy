package com.jeesite.modules.emotion.entity;

/**
 * @program: PsychologyHealthy
 * @description:
 * @author: ztf
 * @create: 2024-04-13 19:23
 **/

public class ZHTracking {
    private Integer unTrackingCount;
    private Integer lowCount;
    private Integer mediumCount;
    private Integer highCount;
    private Integer totalCount;
    public ZHTracking() {
    }

    public ZHTracking(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public ZHTracking(Integer unTrackingCount, Integer lowCount, Integer mediumCount, Integer highCount) {
        this.unTrackingCount = unTrackingCount;
        this.lowCount = lowCount;
        this.mediumCount = mediumCount;
        this.highCount = highCount;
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
