package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class TemperatureSensorFunction implements Serializable, Cloneable {
    private Float temp_c;
    private Float temp_f;
    private Boolean temp_get;
    private String temp_scale;

    public TemperatureSensorFunction() {
    }

    public TemperatureSensorFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("temp_get")) {
                this.temp_get = Boolean.valueOf(kVar.Z("temp_get").f());
            }
            if (kVar.d0("temp_c")) {
                this.temp_c = Float.valueOf(kVar.Z("temp_c").n());
            }
            if (kVar.d0("temp_f")) {
                this.temp_f = Float.valueOf(kVar.Z("temp_f").n());
            }
            if (kVar.d0("temp_scale")) {
                this.temp_scale = kVar.Z("temp_scale").G();
            }
        }
    }

    public TemperatureSensorFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.temp_get = Boolean.valueOf(jSONObject.optBoolean("temp_get"));
            if (jSONObject.has("temp_c")) {
                this.temp_c = Float.valueOf((float) jSONObject.optDouble("temp_c"));
            }
            if (jSONObject.has("temp_f")) {
                this.temp_f = Float.valueOf((float) jSONObject.optDouble("temp_f"));
            }
            if (jSONObject.has("temp_scale")) {
                this.temp_scale = jSONObject.optString("temp_scale");
            }
        }
    }

    public TemperatureSensorFunction clone() {
        try {
            return (TemperatureSensorFunction) super.clone();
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
        if (!(obj instanceof TemperatureSensorFunction)) {
            return false;
        }
        TemperatureSensorFunction temperatureSensorFunction = (TemperatureSensorFunction) obj;
        return c.a(this.temp_get, temperatureSensorFunction.isTemp_get()) && c.a(this.temp_c, temperatureSensorFunction.getTemp_c()) && c.a(this.temp_f, temperatureSensorFunction.getTemp_f()) && c.a(this.temp_scale, temperatureSensorFunction.getTemp_scale());
    }

    public Float getTemp_c() {
        return this.temp_c;
    }

    public Float getTemp_f() {
        return this.temp_f;
    }

    public String getTemp_scale() {
        return this.temp_scale;
    }

    public Boolean isTemp_get() {
        return this.temp_get;
    }

    public void setTemp_c(float f10) {
        this.temp_c = Float.valueOf(f10);
    }

    public void setTemp_f(float f10) {
        this.temp_f = Float.valueOf(f10);
    }

    public void setTemp_get(boolean z10) {
        this.temp_get = Boolean.valueOf(z10);
    }

    public void setTemp_scale(String str) {
        this.temp_scale = str;
    }
}
