package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Response;

public class BindCloudResponse extends Response {
    private Integer cloudStatus;

    public Integer getCloudStatus() {
        return this.cloudStatus;
    }

    public void setCloudStatus(Integer num) {
        this.cloudStatus = num;
    }
}
