package com.tplink.apps.network.kasa.bean;

public enum ExternalNetwork {
    tplink(true),
    google,
    nest,
    facebook,
    honeywell,
    ifttt,
    stripe,
    amazon,
    mock,
    samsung_smartthings,
    sapient;
    
    private boolean internal;

    private ExternalNetwork(boolean z10) {
        this.internal = z10;
    }

    public boolean isInternal() {
        return this.internal;
    }
}
