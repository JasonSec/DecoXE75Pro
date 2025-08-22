package com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.triggerfunction.thermostat;

import com.google.gson.i;
import com.google.gson.k;
import java.io.Serializable;

public class TriggerHumidityFunction implements Serializable, Cloneable {
    private double humidity_max = -1.0d;
    private double humidity_min = -1.0d;

    public TriggerHumidityFunction() {
    }

    public TriggerHumidityFunction(i iVar) {
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("humidity_min")) {
                this.humidity_min = t10.Z("humidity_min").m();
            }
            if (t10.d0("humidity_max")) {
                this.humidity_max = t10.Z("humidity_max").m();
            }
        }
    }

    public TriggerHumidityFunction clone() {
        try {
            return (TriggerHumidityFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public double getHumidity_max() {
        return this.humidity_max;
    }

    public double getHumidity_min() {
        return this.humidity_min;
    }

    public void setHumidity_max(double d10) {
        this.humidity_max = d10;
    }

    public void setHumidity_min(double d10) {
        this.humidity_min = d10;
    }
}
