package com.tplink.tpm5.component.network.client.repository.bo.params;

import java.io.Serializable;

public class ClientMacParams implements Serializable {
    private String mac;

    public ClientMacParams() {
    }

    public ClientMacParams(String str) {
        this.mac = str;
    }

    public String getMac() {
        return this.mac;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
