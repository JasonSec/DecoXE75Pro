package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class FireSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus fire;

    public FireSensorFunction() {
    }

    public FireSensorFunction(k kVar) {
        String G;
        if (kVar != null && kVar.d0("fire") && (G = kVar.Z("fire").G()) != null) {
            this.fire = EnumIotSensorStatus.fromString(G);
        }
    }

    public FireSensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("fire") && (optString = jSONObject.optString("fire")) != null) {
            this.fire = EnumIotSensorStatus.fromString(optString);
        }
    }

    public FireSensorFunction clone() {
        try {
            return (FireSensorFunction) super.clone();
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
        return (obj instanceof FireSensorFunction) && c.a(this.fire, ((FireSensorFunction) obj).getFire());
    }

    public EnumIotSensorStatus getFire() {
        return this.fire;
    }

    public void setFire(EnumIotSensorStatus enumIotSensorStatus) {
        this.fire = enumIotSensorStatus;
    }
}
