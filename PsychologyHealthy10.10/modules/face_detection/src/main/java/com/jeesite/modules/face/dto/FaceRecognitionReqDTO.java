package com.jeesite.modules.face.dto;

import lombok.Data;

/**
 * @author st7251
 * @date 2020/3/13 14:50
 */
@Data
public class FaceRecognitionReqDTO {

    private String image;

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
