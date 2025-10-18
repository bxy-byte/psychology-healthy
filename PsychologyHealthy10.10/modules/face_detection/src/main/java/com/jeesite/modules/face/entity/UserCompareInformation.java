package com.jeesite.modules.face.entity;

import com.jeesite.modules.subject.entity.SubjectInformation;
import lombok.Data;

@Data
public class UserCompareInformation extends SubjectInformation {
    private Float similar;

    public Float getSimilar() {
        return similar;
    }

    public void setSimilar(Float similar) {
        this.similar = similar;
    }
}
