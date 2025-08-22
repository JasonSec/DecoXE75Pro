package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Response;

public class TransitionLightStateResponse extends Response {
    private LightState lightState;
    private LightStateGroup lightStateGroup;

    public LightState getLightState() {
        return this.lightState;
    }

    public LightStateGroup getLightStateGroup() {
        return this.lightStateGroup;
    }

    public void setLightState(LightState lightState2) {
        this.lightState = lightState2;
    }

    public void setLightStateGroup(LightStateGroup lightStateGroup2) {
        this.lightStateGroup = lightStateGroup2;
    }
}
