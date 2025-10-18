package com.jeesite.modules.face.dto;

import lombok.Data;

/**
 * @author shentao
 * @desc
 * @date 2022/3/31
 */
@Data
public class FaceAddReqDTO {

    private String name;

    private String image;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
