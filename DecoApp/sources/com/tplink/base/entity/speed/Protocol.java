package com.tplink.base.entity.speed;

import java.io.Serializable;

public enum Protocol implements Serializable {
    TCP("TCP"),
    UDP("UDP");
    
    private final String value;

    private Protocol(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
