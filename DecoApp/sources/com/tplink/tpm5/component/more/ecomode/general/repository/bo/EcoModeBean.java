package com.tplink.tpm5.component.more.ecomode.general.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class EcoModeBean implements Serializable {
    private DurationBean duration;
    private boolean enable;
    @SerializedName("has_set_eco_mode")
    private boolean hasSetEcoMode;
    @SerializedName("power_mode")
    private PowerModeBean powerModeBean;

    public EcoModeBean() {
    }

    public EcoModeBean(Boolean bool, Boolean bool2, PowerModeBean powerModeBean2) {
        Boolean bool3 = Boolean.TRUE;
        this.hasSetEcoMode = bool3.equals(bool);
        this.enable = bool3.equals(bool2);
        this.powerModeBean = powerModeBean2;
    }

    public DurationBean getDurationBean() {
        return this.duration;
    }

    public PowerModeBean getPowerModeBean() {
        return this.powerModeBean;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isSetEcoMode() {
        return this.hasSetEcoMode;
    }

    public void setDurationBean(DurationBean durationBean) {
        this.duration = durationBean;
    }

    public void setEcoMode(boolean z10) {
        this.hasSetEcoMode = z10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setPowerModeBean(PowerModeBean powerModeBean2) {
        this.powerModeBean = powerModeBean2;
    }
}
