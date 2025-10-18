package com.jeesite.modules.face.dto;

import lombok.Data;

/**
 * @author shentao
 * @desc
 * @date 2022/3/30
 */
@Data
public class CompareFacesReqDTO {
    private String image1;
    private String image2;

    public String getImage1() {
        return image1;
    }

    public void setImage1(String image1) {
        this.image1 = image1;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }
}
