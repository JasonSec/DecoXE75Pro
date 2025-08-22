package com.tplink.apps.network.kasa.base.devices;

import com.tplink.apps.network.kasa.base.common.DiscoveryType;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class DiscoveryRequest extends Request {
    private String appServerUrl;
    private DiscoveryType discoveryType;
    private Integer timeout;

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public DiscoveryType getDiscoveryType() {
        return this.discoveryType;
    }

    public String getMethod() {
        return "discover";
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setDiscoveryType(DiscoveryType discoveryType2) {
        this.discoveryType = discoveryType2;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }
}
