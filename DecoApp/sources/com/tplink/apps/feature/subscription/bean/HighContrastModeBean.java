package com.tplink.apps.feature.subscription.bean;

import androidx.annotation.Keep;

@Keep
public class HighContrastModeBean {
    private boolean isHighContrastMode;

    public HighContrastModeBean(boolean z10) {
        this.isHighContrastMode = z10;
    }

    public boolean isHighContrastMode() {
        return this.isHighContrastMode;
    }

    public void setHighContrastMode(boolean z10) {
        this.isHighContrastMode = z10;
    }
}
