package com.tplink.tpm5.component.smart.smartaction.trigger.bean;

import java.io.Serializable;

public class SelectSensorBean implements Serializable {
    private boolean isSelect;
    private String sensor;
    private String sensorState;

    public SelectSensorBean() {
    }

    public SelectSensorBean(String str, String str2, boolean z10) {
        this.sensor = str;
        this.sensorState = str2;
        this.isSelect = z10;
    }

    public String getSensor() {
        return this.sensor;
    }

    public String getSensorState() {
        return this.sensorState;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z10) {
        this.isSelect = z10;
    }

    public void setSensor(String str) {
        this.sensor = str;
    }

    public void setSensorState(String str) {
        this.sensorState = str;
    }
}
