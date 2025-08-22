package com.tplink.tpm5.component.smart.client.repository.bo;

public enum EnumIotBindStatus {
    NEW("new"),
    BINDED("binded"),
    SKIPPED("skipped");
    
    private final String name;

    private EnumIotBindStatus(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return getName();
    }
}
