package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Request;

public class EraseRuntimeStatsRequest extends Request {
    public String getMethod() {
        return "eraseRuntimeStats";
    }
}
