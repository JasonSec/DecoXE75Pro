package com.tplink.apps.network.kasa.base.common;

import java.io.Serializable;

public class DeviceNewFeature implements Serializable {
    private Boolean isSupportFullDuplexAudio;
    private Boolean isSupportSDCardEncryption;

    public DeviceNewFeature() {
        Boolean bool = Boolean.FALSE;
        this.isSupportSDCardEncryption = bool;
        this.isSupportFullDuplexAudio = bool;
    }

    public Boolean getSupportFullDuplexAudio() {
        return this.isSupportFullDuplexAudio;
    }

    public Boolean getSupportSDCardEncryption() {
        return this.isSupportSDCardEncryption;
    }

    public void setSupportFullDuplexAudio(Boolean bool) {
        this.isSupportFullDuplexAudio = bool;
    }

    public void setSupportSDCardEncryption(Boolean bool) {
        this.isSupportSDCardEncryption = bool;
    }
}
