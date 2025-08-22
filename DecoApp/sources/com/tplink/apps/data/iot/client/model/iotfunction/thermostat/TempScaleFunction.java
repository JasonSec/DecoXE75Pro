package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class TempScaleFunction implements Serializable, Cloneable {
    private String temp_scale;

    public TempScaleFunction() {
    }

    public TempScaleFunction(k kVar) {
        if (kVar != null && kVar.d0("temp_scale")) {
            this.temp_scale = kVar.Z("temp_scale").G();
        }
    }

    public TempScaleFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("temp_scale")) {
            this.temp_scale = jSONObject.optString("temp_scale");
        }
    }

    public TempScaleFunction clone() {
        try {
            return (TempScaleFunction) super.clone();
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
        return (obj instanceof TempScaleFunction) && c.a(this.temp_scale, ((TempScaleFunction) obj).getTemp_scale());
    }

    public String getTemp_scale() {
        return this.temp_scale;
    }

    public void setTemp_scale(String str) {
        this.temp_scale = str;
    }
}
