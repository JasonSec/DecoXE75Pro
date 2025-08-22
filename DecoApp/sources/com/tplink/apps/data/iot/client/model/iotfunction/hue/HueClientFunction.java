package com.tplink.apps.data.iot.client.model.iotfunction.hue;

import java.io.Serializable;

public class HueClientFunction implements Serializable, Cloneable {
    private String bridgeId;
    private String uniqueid;
    private String url;

    public HueClientFunction clone() {
        try {
            return (HueClientFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getBridgeId() {
        return this.bridgeId;
    }

    public String getUniqueid() {
        return this.uniqueid;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBridgeId(String str) {
        this.bridgeId = str;
    }

    public void setUniqueid(String str) {
        this.uniqueid = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
