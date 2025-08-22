package com.tplink.apps.data.iot.client.model.iotfunction.light;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class ColorModeFunction implements Serializable, Cloneable {
    private String color_mode;

    public ColorModeFunction() {
    }

    public ColorModeFunction(k kVar) {
        if (kVar != null && kVar.d0("color_mode")) {
            this.color_mode = kVar.Z("color_mode").G();
        }
    }

    public ColorModeFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("color_mode")) {
            this.color_mode = jSONObject.optString("color_mode");
        }
    }

    public ColorModeFunction clone() {
        try {
            return (ColorModeFunction) super.clone();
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
        return (obj instanceof ColorModeFunction) && c.a(this.color_mode, ((ColorModeFunction) obj).getColor_mode());
    }

    public String getColor_mode() {
        return this.color_mode;
    }

    public void setColor_mode(String str) {
        this.color_mode = str;
    }
}
