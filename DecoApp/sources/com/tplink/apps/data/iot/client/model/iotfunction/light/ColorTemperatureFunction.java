package com.tplink.apps.data.iot.client.model.iotfunction.light;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class ColorTemperatureFunction implements Serializable, Cloneable {
    private Integer color_temp_max;
    private Integer color_temp_min;
    private Integer color_temperature;

    public ColorTemperatureFunction() {
    }

    public ColorTemperatureFunction(k kVar) {
        if (kVar != null) {
            if (kVar.d0("color_temperature")) {
                this.color_temperature = Integer.valueOf(kVar.Z("color_temperature").o());
            }
            if (kVar.d0("color_temp_min")) {
                this.color_temp_min = Integer.valueOf(kVar.Z("color_temp_min").o());
            }
            if (kVar.d0("color_temp_max")) {
                this.color_temp_max = Integer.valueOf(kVar.Z("color_temp_max").o());
            }
        }
    }

    public ColorTemperatureFunction(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.has("color_temperature")) {
                this.color_temperature = Integer.valueOf(jSONObject.optInt("color_temperature"));
            }
            if (jSONObject.has("color_temp_min")) {
                this.color_temp_min = Integer.valueOf(jSONObject.optInt("color_temp_min"));
            }
            if (jSONObject.has("color_temp_max")) {
                this.color_temp_max = Integer.valueOf(jSONObject.optInt("color_temp_max"));
            }
        }
    }

    public ColorTemperatureFunction clone() {
        try {
            return (ColorTemperatureFunction) super.clone();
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
        if (!(obj instanceof ColorTemperatureFunction)) {
            return false;
        }
        ColorTemperatureFunction colorTemperatureFunction = (ColorTemperatureFunction) obj;
        return c.a(this.color_temperature, colorTemperatureFunction.getColor_temperature()) && c.a(this.color_temp_max, colorTemperatureFunction.getColor_temp_max()) && c.a(this.color_temp_min, colorTemperatureFunction.getColor_temp_min());
    }

    public Integer getColor_temp_max() {
        return this.color_temp_max;
    }

    public Integer getColor_temp_min() {
        return this.color_temp_min;
    }

    public Integer getColor_temperature() {
        return this.color_temperature;
    }

    public void setColor_temp_max(Integer num) {
        this.color_temp_max = num;
    }

    public void setColor_temp_min(Integer num) {
        this.color_temp_min = num;
    }

    public void setColor_temperature(Integer num) {
        this.color_temperature = num;
    }
}
