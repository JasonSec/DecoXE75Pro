package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.light.AbstractLight;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class SetBrightnessRequest extends Request {
    private Integer brightness;
    private Integer delta;
    private Integer ignoreDefault;
    private String mode;
    private Integer transitionPeriod;

    public Integer getBrightness() {
        return this.brightness;
    }

    public Integer getDelta() {
        return this.delta;
    }

    public Integer getIgnoreDefault() {
        return this.ignoreDefault;
    }

    public String getMethod() {
        return AbstractLight.SET_BRIGHTNESS;
    }

    public String getMode() {
        return this.mode;
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setDelta(Integer num) {
        this.delta = num;
    }

    public void setIgnoreDefault(Integer num) {
        this.ignoreDefault = num;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }
}
