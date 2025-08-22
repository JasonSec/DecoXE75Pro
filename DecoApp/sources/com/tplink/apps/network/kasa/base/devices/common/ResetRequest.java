package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class ResetRequest extends Request {
    private Integer delay;
    private Boolean isFullReset;
    private Integer noReboot;

    public Integer getDelay() {
        return this.delay;
    }

    public Boolean getFullReset() {
        return this.isFullReset;
    }

    public String getMethod() {
        return AbstractSmartDevice.RESET_DEVICE;
    }

    public Integer getNoReboot() {
        return this.noReboot;
    }

    public void setDelay(Integer num) {
        this.delay = num;
    }

    public void setFullReset(Boolean bool) {
        this.isFullReset = bool;
    }

    public void setNoReboot(Integer num) {
        this.noReboot = num;
    }
}
