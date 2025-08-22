package com.tplink.apps.data.iot.client.model.iotfunction.light;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class ColorFunction implements Serializable, Cloneable {
    private Integer color;

    public ColorFunction() {
    }

    public ColorFunction(k kVar) {
        if (kVar != null && kVar.d0("color")) {
            this.color = Integer.valueOf(kVar.Z("color").o());
        }
    }

    public ColorFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("color")) {
            this.color = Integer.valueOf(jSONObject.optInt("color"));
        }
    }

    public ColorFunction clone() {
        try {
            return (ColorFunction) super.clone();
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
        return (obj instanceof ColorFunction) && c.a(this.color, ((ColorFunction) obj).getColor());
    }

    public Integer getColor() {
        return this.color;
    }

    public void setColor(Integer num) {
        this.color = num;
    }
}
