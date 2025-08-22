package com.tplink.base.entity.speed;

import java.io.Serializable;

public enum SpeedTestStatue implements Serializable {
    UPLOAD("UPLOAD"),
    DOWNLOAD("DOWNLOAD"),
    DOWNLOADFINISH("DOWNLOADFINISH"),
    COMPLETION("COMPLETION"),
    ERROR("ERROR");
    
    private final String value;

    private SpeedTestStatue(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
