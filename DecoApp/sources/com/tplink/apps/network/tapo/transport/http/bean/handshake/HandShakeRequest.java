package com.tplink.apps.network.tapo.transport.http.bean.handshake;

import androidx.annotation.Keep;

@Keep
public class HandShakeRequest {
    private String key;

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }
}
