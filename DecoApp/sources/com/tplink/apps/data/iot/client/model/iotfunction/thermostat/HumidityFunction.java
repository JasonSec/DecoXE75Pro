package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class HumidityFunction implements Serializable, Cloneable {
    private Float humidity;

    public HumidityFunction() {
    }

    public HumidityFunction(k kVar) {
        if (kVar != null && kVar.d0("humidity")) {
            this.humidity = Float.valueOf(kVar.Z("humidity").n());
        }
    }

    public HumidityFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("humidity")) {
            this.humidity = Float.valueOf((float) jSONObject.optDouble("humidity"));
        }
    }

    public HumidityFunction clone() {
        try {
            return (HumidityFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof HumidityFunction) && c.a(this.humidity, ((HumidityFunction) obj).getHumidity());
    }

    public Float getHumidity() {
        return this.humidity;
    }

    public void setHumidity(float f10) {
        this.humidity = Float.valueOf(f10);
    }
}
