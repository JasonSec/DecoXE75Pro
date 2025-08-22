package com.tplink.base.entity.wireless.roaming;

import java.io.Serializable;

public enum RoamingInfoType implements Serializable {
    UPDATE("UPDATE"),
    ADD("ADD");
    
    private final String value;

    private RoamingInfoType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
