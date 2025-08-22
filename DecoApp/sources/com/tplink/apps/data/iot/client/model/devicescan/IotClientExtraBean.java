package com.tplink.apps.data.iot.client.model.devicescan;

import c5.a;
import java.io.Serializable;

public class IotClientExtraBean implements Serializable {
    private Long expire_time;
    private String hue_bridge_id;
    private a quick_setup;
    private String token;

    public Long getExpire_time() {
        return this.expire_time;
    }

    public String getHue_bridge_id() {
        return this.hue_bridge_id;
    }

    public a getQuick_setup() {
        return this.quick_setup;
    }

    public String getToken() {
        return this.token;
    }

    public void setExpire_time(Long l10) {
        this.expire_time = l10;
    }

    public void setHue_bridge_id(String str) {
        this.hue_bridge_id = str;
    }

    public void setQuick_setup(a aVar) {
        this.quick_setup = aVar;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
