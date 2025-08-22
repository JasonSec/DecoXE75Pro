package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class TemperatureFunction implements Serializable, Cloneable {
    private Float tgt_temp;
    private Float tgt_temp_max;
    private Float tgt_temp_min;

    public TemperatureFunction() {
    }

    public TemperatureFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("tgt_temp")) {
                this.tgt_temp = Float.valueOf(kVar.Z("tgt_temp").n());
            }
            if (kVar.d0("tgt_temp_max")) {
                this.tgt_temp_max = Float.valueOf(kVar.Z("tgt_temp_max").n());
            }
            if (kVar.d0("tgt_temp_min")) {
                this.tgt_temp_min = Float.valueOf(kVar.Z("tgt_temp_min").n());
            }
        }
    }

    public TemperatureFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("tgt_temp")) {
                this.tgt_temp = Float.valueOf((float) jSONObject.optDouble("tgt_temp"));
            }
            if (jSONObject.has("tgt_temp_max")) {
                this.tgt_temp_max = Float.valueOf((float) jSONObject.optDouble("tgt_temp_max"));
            }
            if (jSONObject.has("tgt_temp_min")) {
                this.tgt_temp_min = Float.valueOf((float) jSONObject.optDouble("tgt_temp_min"));
            }
        }
    }

    public TemperatureFunction clone() {
        try {
            return (TemperatureFunction) super.clone();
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
        if (!(obj instanceof TemperatureFunction)) {
            return false;
        }
        TemperatureFunction temperatureFunction = (TemperatureFunction) obj;
        return c.a(this.tgt_temp, temperatureFunction.getTgt_temp()) && c.a(this.tgt_temp_max, temperatureFunction.getTgt_temp_max()) && c.a(this.tgt_temp_min, temperatureFunction.getTgt_temp_min());
    }

    public Float getTgt_temp() {
        return this.tgt_temp;
    }

    public Float getTgt_temp_max() {
        return this.tgt_temp_max;
    }

    public Float getTgt_temp_min() {
        return this.tgt_temp_min;
    }

    public void setTgt_temp(float f10) {
        this.tgt_temp = Float.valueOf(f10);
    }

    public void setTgt_temp_max(float f10) {
        this.tgt_temp_max = Float.valueOf(f10);
    }

    public void setTgt_temp_min(float f10) {
        this.tgt_temp_min = Float.valueOf(f10);
    }
}
