package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class SmokeSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus smoke;

    public SmokeSensorFunction() {
    }

    public SmokeSensorFunction(k kVar) {
        String G;
        if (kVar != null && kVar.d0("smoke") && (G = kVar.Z("smoke").G()) != null) {
            this.smoke = EnumIotSensorStatus.fromString(G);
        }
    }

    public SmokeSensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("smoke") && (optString = jSONObject.optString("smoke")) != null) {
            this.smoke = EnumIotSensorStatus.fromString(optString);
        }
    }

    public SmokeSensorFunction clone() {
        try {
            return (SmokeSensorFunction) super.clone();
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
        return (obj instanceof SmokeSensorFunction) && c.a(this.smoke, ((SmokeSensorFunction) obj).getSmoke());
    }

    public EnumIotSensorStatus getSmoke() {
        return this.smoke;
    }

    public void setSmoke(EnumIotSensorStatus enumIotSensorStatus) {
        this.smoke = enumIotSensorStatus;
    }
}
