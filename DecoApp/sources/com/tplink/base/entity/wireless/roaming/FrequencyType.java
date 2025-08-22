package com.tplink.base.entity.wireless.roaming;

import java.io.Serializable;

public enum FrequencyType implements Serializable {
    G2_4("G2_4"),
    G5("G5"),
    G6("G6");
    
    private final String value;

    private FrequencyType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
