package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.common;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class TriggerTemperatureFunction implements Serializable, Cloneable {
    private double amb_temp_max = -1.0d;
    private double amb_temp_min = -1.0d;
    private String temp_scale;

    public TriggerTemperatureFunction() {
    }

    public TriggerTemperatureFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("temp_scale")) {
                this.temp_scale = t10.Z("temp_scale").G();
            }
            if (t10.d0("amb_temp_min")) {
                this.amb_temp_min = t10.Z("amb_temp_min").m();
            }
            if (t10.d0("amb_temp_max")) {
                this.amb_temp_max = t10.Z("amb_temp_max").m();
            }
        }
    }

    public TriggerTemperatureFunction clone() {
        try {
            return (TriggerTemperatureFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public double getAmb_temp_max() {
        return this.amb_temp_max;
    }

    public double getAmb_temp_min() {
        return this.amb_temp_min;
    }

    public String getTemp_scale() {
        return this.temp_scale;
    }

    public void setAmb_temp_max(double d10) {
        this.amb_temp_max = d10;
    }

    public void setAmb_temp_min(double d10) {
        this.amb_temp_min = d10;
    }

    public void setTemp_scale(String str) {
        this.temp_scale = str;
    }
}
