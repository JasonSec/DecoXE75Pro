package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class WaterSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus water;

    public WaterSensorFunction() {
    }

    public WaterSensorFunction(k kVar) {
        String G;
        if (kVar != null && kVar.d0("water") && (G = kVar.Z("water").G()) != null) {
            this.water = EnumIotSensorStatus.fromString(G);
        }
    }

    public WaterSensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("water") && (optString = jSONObject.optString("water")) != null) {
            this.water = EnumIotSensorStatus.fromString(optString);
        }
    }

    public WaterSensorFunction clone() {
        try {
            return (WaterSensorFunction) super.clone();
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
        return (obj instanceof WaterSensorFunction) && c.a(this.water, ((WaterSensorFunction) obj).getWater());
    }

    public EnumIotSensorStatus getWater() {
        return this.water;
    }

    public void setWater(EnumIotSensorStatus enumIotSensorStatus) {
        this.water = enumIotSensorStatus;
    }
}
