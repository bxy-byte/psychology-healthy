package com.jeesite.modules.emotion.entity;

/**
 * @program: PsychologyHealthy10.10
 * @description: 大屏显示任务统计
 * @author: 鄢文杰
 * @create: 2024-10-17 17:47
 **/
public class TestCount {
    private Integer allCount;
    private Integer normalCount;
    private Integer mediumCount;
    private Integer followCount;
    private String testName;

    public TestCount(Integer allCount, Integer normalCount, Integer mediumCount, Integer followCount, String testNumberName, String testName) {
        this.allCount = allCount;
        this.normalCount = normalCount;
        this.mediumCount = mediumCount;
        this.followCount = followCount;
        this.testName = testName;
    }

    public TestCount() {
    }

    public Integer getAllCount() {
        return allCount;
    }

    public void setAllCount(Integer allCount) {
        this.allCount = allCount;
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


    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }
}
