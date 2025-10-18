package com.jeesite.modules.subject.entity;

import javax.xml.crypto.Data;
import java.util.Date;

public class VideoSubject {
    private String pname;
    private String pgender;		// 性别
    private String pposition;		// 部值别
    private String ppositionName;
    private String videoId;		// 视频编号，与emotion_result中的video_id对应
    private String pidcard;
    private String testNumber;
    private String testNumberName;
    private Date createdAt;
    private int status;
    private int sid;
    private int age;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getPpositionName() {
        return ppositionName;
    }

    public void setPpositionName(String ppositionName) {
        this.ppositionName = ppositionName;
    }

    public String getPidcard() {
        return pidcard;
    }

    public void setPidcard(String pidcard) {
        this.pidcard = pidcard;
    }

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

    public VideoSubject(String pname, String pgender, String pposition, String videoId) {
        this.pname = pname;
        this.pgender = pgender;
        this.pposition = pposition;
        this.videoId = videoId;
    }

    public VideoSubject() {
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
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

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }
}
