package com.tplink.apps.data.iot.client.model.iotfunction.sensor;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.EnumIotSensorStatus;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class COSensorFunction implements Serializable, Cloneable {

    /* renamed from: co  reason: collision with root package name */
    private EnumIotSensorStatus f28405co;

    public COSensorFunction() {
    }

    public COSensorFunction(k kVar) {
        String G;
        if (kVar != null && kVar.d0("co") && (G = kVar.Z("co").G()) != null) {
            this.f28405co = EnumIotSensorStatus.fromString(G);
        }
    }

    public COSensorFunction(JSONObject jSONObject) {
        String optString;
        if (jSONObject != null && jSONObject.has("co") && (optString = jSONObject.optString("co")) != null) {
            this.f28405co = EnumIotSensorStatus.fromString(optString);
        }
    }

    public COSensorFunction clone() {
        try {
            return (COSensorFunction) super.clone();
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
        return (obj instanceof COSensorFunction) && c.a(this.f28405co, ((COSensorFunction) obj).getCo());
    }

    public EnumIotSensorStatus getCo() {
        return this.f28405co;
    }

    public void setCo(EnumIotSensorStatus enumIotSensorStatus) {
        this.f28405co = enumIotSensorStatus;
    }
}
