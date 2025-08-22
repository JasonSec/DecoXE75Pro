package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class ResetDimmerSettingsRequest extends Request {
    public String getMethod() {
        return AbstractDimmableSmartSwitch.RESET_DIMMER_SETTINGS;
    }
}
