package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class TemperatureLockFunction implements Serializable, Cloneable {
    private Boolean is_locked;
    private Float locked_temp_max;
    private Float locked_temp_min;

    public TemperatureLockFunction() {
    }

    public TemperatureLockFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("is_locked")) {
                this.is_locked = Boolean.valueOf(kVar.Z("is_locked").f());
            }
            if (kVar.d0("locked_temp_min")) {
                this.locked_temp_min = Float.valueOf(kVar.Z("locked_temp_min").n());
            }
            if (kVar.d0("locked_temp_max")) {
                this.locked_temp_max = Float.valueOf(kVar.Z("locked_temp_max").n());
            }
        }
    }

    public TemperatureLockFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("is_locked")) {
                this.is_locked = Boolean.valueOf(jSONObject.optBoolean("is_locked"));
            }
            if (jSONObject.has("locked_temp_min")) {
                this.locked_temp_min = Float.valueOf((float) jSONObject.optDouble("locked_temp_min"));
            }
            if (jSONObject.has("locked_temp_max")) {
                this.locked_temp_max = Float.valueOf((float) jSONObject.optDouble("locked_temp_max"));
            }
        }
    }

    public TemperatureLockFunction clone() {
        try {
            return (TemperatureLockFunction) super.clone();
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
        if (!(obj instanceof TemperatureLockFunction)) {
            return false;
        }
        TemperatureLockFunction temperatureLockFunction = (TemperatureLockFunction) obj;
        return c.a(this.is_locked, temperatureLockFunction.is_locked()) && c.a(this.locked_temp_max, temperatureLockFunction.getLocked_temp_max()) && c.a(this.locked_temp_min, temperatureLockFunction.getLocked_temp_min());
    }

    public Float getLocked_temp_max() {
        return this.locked_temp_max;
    }

    public Float getLocked_temp_min() {
        return this.locked_temp_min;
    }

    public Boolean is_locked() {
        return this.is_locked;
    }

    public void setIs_locked(boolean z10) {
        this.is_locked = Boolean.valueOf(z10);
    }

    public void setLocked_temp_max(float f10) {
        this.locked_temp_max = Float.valueOf(f10);
    }

    public void setLocked_temp_min(float f10) {
        this.locked_temp_min = Float.valueOf(f10);
    }
}
