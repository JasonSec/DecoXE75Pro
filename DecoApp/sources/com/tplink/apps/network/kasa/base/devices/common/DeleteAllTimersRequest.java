package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Request;

public class DeleteAllTimersRequest extends Request {
    public String getMethod() {
        return "deleteAllTimers";
    }
}
