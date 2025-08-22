package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl;

import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class TestDimmerCalibrationRequest extends Request {
    private Integer delay;
    private Integer duration;

    public Integer getDelay() {
        return this.delay;
    }

    public Integer getDuration() {
        return this.duration;
    }

    public String getMethod() {
        return AbstractDimmableSmartSwitch.TEST_DIMMER_CALIBRATION;
    }

    public void setDelay(Integer num) {
        this.delay = num;
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }
}
