package com.tplink.apps.data.iot.client.model.iotfunction.lightstrip;

import com.google.gson.annotations.SerializedName;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class LightStripLengthFunction implements Serializable, Cloneable {
    @SerializedName("light_strip_length")
    private int lightStripLength;

    public LightStripLengthFunction() {
    }

    public LightStripLengthFunction(k kVar) {
        if (kVar != null && kVar.d0("light_strip_length")) {
            this.lightStripLength = kVar.Z("light_strip_length").o();
        }
    }

    public LightStripLengthFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("light_strip_length")) {
            this.lightStripLength = jSONObject.optInt("light_strip_length");
        }
    }

    public LightStripLengthFunction clone() {
        try {
            return (LightStripLengthFunction) super.clone();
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
        return (obj instanceof LightStripLengthFunction) && c.a(Integer.valueOf(this.lightStripLength), Integer.valueOf(((LightStripLengthFunction) obj).getLightStripLength()));
    }

    public int getLightStripLength() {
        return this.lightStripLength;
    }

    public void setLightStripLength(int i10) {
        this.lightStripLength = i10;
    }
}
