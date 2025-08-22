package com.tplink.tpm5.component.more.portforwarding.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class PortForwardingIdBean implements Serializable {
    @SerializedName("port_forwarding_id")
    private String portForwardingId;

    public PortForwardingIdBean() {
    }

    public PortForwardingIdBean(String str) {
        this.portForwardingId = str;
    }

    public String getPortForwardingId() {
        return this.portForwardingId;
    }

    public void setPortForwardingId(String str) {
        this.portForwardingId = str;
    }
}
