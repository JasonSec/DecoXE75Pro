package com.tplink.apps.data.iot.client.model.iotfunction.ble;

import java.io.Serializable;

public class BLEClientFunction implements Serializable, Cloneable {
    private String dev_id;
    private String unique_id;

    public BLEClientFunction clone() {
        try {
            return (BLEClientFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getDev_id() {
        return this.dev_id;
    }

    public String getUnique_id() {
        return this.unique_id;
    }

    public void setDev_id(String str) {
        this.dev_id = str;
    }

    public void setUnique_id(String str) {
        this.unique_id = str;
    }
}
