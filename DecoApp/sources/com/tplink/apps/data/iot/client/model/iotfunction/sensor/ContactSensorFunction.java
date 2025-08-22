package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class ContactSensorFunction implements Serializable, Cloneable {
    private EnumIotSensorStatus open;

    public ContactSensorFunction() {
    }

    public ContactSensorFunction(k kVar) {
        String G;
        if (kVar != null && kVar.d0("open") && (G = kVar.Z("open").G()) != null) {
            this.open = EnumIotSensorStatus.fromString(G);
        }
    }

    public ContactSensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("open") && (optString = jSONObject.optString("open")) != null) {
            this.open = EnumIotSensorStatus.fromString(optString);
        }
    }

    public ContactSensorFunction clone() {
        try {
            return (ContactSensorFunction) super.clone();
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
        return (obj instanceof ContactSensorFunction) && c.a(this.open, ((ContactSensorFunction) obj).getOpen());
    }

    public EnumIotSensorStatus getOpen() {
        return this.open;
    }

    public void setOpen(EnumIotSensorStatus enumIotSensorStatus) {
        this.open = enumIotSensorStatus;
    }
}
