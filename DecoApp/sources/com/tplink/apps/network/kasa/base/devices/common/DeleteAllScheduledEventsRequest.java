package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Request;

public class DeleteAllScheduledEventsRequest extends Request {
    public String getMethod() {
        return "deleteAllScheduledEvents";
    }
}
