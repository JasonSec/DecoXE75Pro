package com.tplink.apps.data.iot.client.model.iotfunction.common;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class EnergyUsageFunction implements Serializable, Cloneable {
    private Double energy_usage_past30;
    private Double energy_usage_past7;
    private Double energy_usage_today;

    public EnergyUsageFunction() {
    }

    public EnergyUsageFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("energy_usage_today")) {
                this.energy_usage_today = Double.valueOf(kVar.Z("energy_usage_today").m());
            }
            if (kVar.d0("energy_usage_past7")) {
                this.energy_usage_past7 = Double.valueOf(kVar.Z("energy_usage_past7").m());
            }
            if (kVar.d0("energy_usage_past30")) {
                this.energy_usage_past30 = Double.valueOf(kVar.Z("energy_usage_past30").m());
            }
        }
    }

    public EnergyUsageFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("energy_usage_today")) {
                this.energy_usage_today = Double.valueOf(jSONObject.optDouble("energy_usage_today"));
            }
            if (jSONObject.has("energy_usage_past7")) {
                this.energy_usage_past7 = Double.valueOf(jSONObject.optDouble("energy_usage_past7"));
            }
            if (jSONObject.has("energy_usage_past30")) {
                this.energy_usage_past30 = Double.valueOf(jSONObject.optDouble("energy_usage_past30"));
            }
        }
    }

    public EnergyUsageFunction clone() {
        try {
            return (EnergyUsageFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EnergyUsageFunction)) {
            return false;
        }
        EnergyUsageFunction energyUsageFunction = (EnergyUsageFunction) obj;
        return c.a(this.energy_usage_past7, energyUsageFunction.getEnergy_usage_past7()) && c.a(this.energy_usage_today, energyUsageFunction.getEnergy_usage_today()) && c.a(this.energy_usage_past30, energyUsageFunction.getEnergy_usage_past30());
    }

    public Double getEnergy_usage_past30() {
        return this.energy_usage_past30;
    }

    public Double getEnergy_usage_past7() {
        return this.energy_usage_past7;
    }

    public Double getEnergy_usage_today() {
        return this.energy_usage_today;
    }

    public void setEnergy_usage_past30(Double d10) {
        this.energy_usage_past30 = d10;
    }

    public void setEnergy_usage_past7(Double d10) {
        this.energy_usage_past7 = d10;
    }

    public void setEnergy_usage_today(Double d10) {
        this.energy_usage_today = d10;
    }
}
