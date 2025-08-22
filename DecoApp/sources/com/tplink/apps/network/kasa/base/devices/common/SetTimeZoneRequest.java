package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class SetTimeZoneRequest extends Request {
    private String timezoneId;

    public String getMethod() {
        return AbstractSmartDevice.SET_TIMEZONE;
    }

    public String getTimezoneId() {
        return this.timezoneId;
    }

    public void setTimezoneId(String str) {
        this.timezoneId = str;
    }
}
