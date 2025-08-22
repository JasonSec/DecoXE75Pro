package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class EcoFunction implements Serializable, Cloneable {
    private Float eco_temp_max;
    private Float eco_temp_min;

    public EcoFunction() {
    }

    public EcoFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("eco_temp_max")) {
                this.eco_temp_max = Float.valueOf(kVar.Z("eco_temp_max").n());
            }
            if (kVar.d0("eco_temp_min")) {
                this.eco_temp_min = Float.valueOf(kVar.Z("eco_temp_min").n());
            }
        }
    }

    public EcoFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("eco_temp_max")) {
                this.eco_temp_max = Float.valueOf((float) jSONObject.optDouble("eco_temp_max"));
            }
            if (jSONObject.has("eco_temp_min")) {
                this.eco_temp_min = Float.valueOf((float) jSONObject.optDouble("eco_temp_min"));
            }
        }
    }

    public EcoFunction clone() {
        try {
            return (EcoFunction) super.clone();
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
        if (!(obj instanceof EcoFunction)) {
            return false;
        }
        EcoFunction ecoFunction = (EcoFunction) obj;
        return c.a(this.eco_temp_max, ecoFunction.getEco_temp_max()) && c.a(this.eco_temp_min, ecoFunction.getEco_temp_min());
    }

    public Float getEco_temp_max() {
        return this.eco_temp_max;
    }

    public Float getEco_temp_min() {
        return this.eco_temp_min;
    }

    public void setEco_temp_max(float f10) {
        this.eco_temp_max = Float.valueOf(f10);
    }

    public void setEco_temp_min(float f10) {
        this.eco_temp_min = Float.valueOf(f10);
    }
}
