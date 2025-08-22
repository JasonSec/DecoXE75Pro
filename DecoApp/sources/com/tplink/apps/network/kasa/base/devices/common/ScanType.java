package com.tplink.apps.network.kasa.base.devices.common;

public enum ScanType {
    NORMAL("normal"),
    FAST("fast");
    
    private String value;

    private ScanType(String str) {
        this.value = str;
    }

    public static ScanType fromValue(String str) {
        for (ScanType scanType : values()) {
            if (scanType.getValue().equalsIgnoreCase(str)) {
                return scanType;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
