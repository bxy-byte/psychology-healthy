package com.jeesite.modules.face.dto;


import com.arcsoft.face.Rect;
import lombok.Data;

/**
* @Description: 人脸识别个人详情信息
* @return:
* @Author: ztf
* @Date: 2024/4/14 16:22
*/
@Data
public class FaceRecognitionResDTO {

    private Rect rect; // 包含人脸标注方框的两个顶点坐标
    private String name; // 测试人员姓名
    private String pidcard; // 测试人员身份证号
    private String position; // 测试人员部职别信息
    private Long age;
    private String gender;
    private float similar;

    public String getPidcard() {
        return pidcard;
    }

    public void setPidcard(String pidcard) {
        this.pidcard = pidcard;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Rect getRect() {
        return rect;
    }

    public void setRect(Rect rect) {
        this.rect = rect;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getSimilar() {
        return similar;
    }

    public void setSimilar(float similar) {
        this.similar = similar;
    }
}
