package com.tplink.apps.data.iot.client.model.iotfunction.hue;

import java.io.Serializable;

public class HueBridgeFunction implements Serializable, Cloneable {
    private int badge_number;
    private String mac;

    public HueBridgeFunction clone() {
        try {
            return (HueBridgeFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int getBadge_number() {
        return this.badge_number;
    }

    public String getMac() {
        return this.mac;
    }

    public void setBadge_number(int i10) {
        this.badge_number = i10;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
