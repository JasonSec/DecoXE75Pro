package com.tplink.tpm5.component.more.wps.repository.bo;

public enum EnumWPSStatus {
    IDLE(0, "idle"),
    SCANNING(1, "scanning");
    
    private final String name;
    private final int value;

    private EnumWPSStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
