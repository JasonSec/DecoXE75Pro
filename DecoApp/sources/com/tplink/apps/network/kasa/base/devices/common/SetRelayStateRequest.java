package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.light.AbstractLight;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class SetRelayStateRequest extends Request {
    private Integer state;
    private Integer transitionPeriod;

    public String getMethod() {
        return AbstractLight.SET_RELAY_STATE;
    }

    public Integer getState() {
        return this.state;
    }

    public Integer getTransitionPeriod() {
        return this.transitionPeriod;
    }

    public void setState(Integer num) {
        this.state = num;
    }

    public void setTransitionPeriod(Integer num) {
        this.transitionPeriod = num;
    }
}
