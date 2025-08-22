package com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.impl;

import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class GetDimmerParameterRequest extends Request {
    public String getMethod() {
        return AbstractDimmableSmartSwitch.GET_DIMMER_PARAMETER;
    }
}
