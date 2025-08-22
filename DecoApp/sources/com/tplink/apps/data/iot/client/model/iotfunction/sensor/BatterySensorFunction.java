package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class BatterySensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus battery;

    public BatterySensorFunction() {
    }

    public BatterySensorFunction(k kVar) {
        String G;
        if (kVar != null && kVar.d0("battery") && (G = kVar.Z("battery").G()) != null) {
            this.battery = EnumIotSensorStatus.fromString(G);
        }
    }

    public BatterySensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("battery") && (optString = jSONObject.optString("battery")) != null) {
            this.battery = EnumIotSensorStatus.fromString(optString);
        }
    }

    public BatterySensorFunction clone() {
        try {
            return (BatterySensorFunction) super.clone();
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
        return (obj instanceof BatterySensorFunction) && c.a(this.battery, ((BatterySensorFunction) obj).getBattery());
    }

    public EnumIotSensorStatus getBattery() {
        return this.battery;
    }

    public void setBattery(EnumIotSensorStatus enumIotSensorStatus) {
        this.battery = enumIotSensorStatus;
    }
}
