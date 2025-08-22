package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl;

import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class CalibrateBrightnessRequest extends Request {
    private Integer minThreshold;

    public String getMethod() {
        return AbstractDimmableSmartSwitch.CALIBRATE_BRIGHTNESS;
    }

    public Integer getMinThreshold() {
        return this.minThreshold;
    }

    public void setMinThreshold(Integer num) {
        this.minThreshold = num;
    }
}
