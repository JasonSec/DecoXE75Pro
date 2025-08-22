package com.tplink.apps.data.iot.client.model.iotfunction.switchs;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class PowerLevelFunction implements Serializable, Cloneable {
    private Integer power_level;

    public PowerLevelFunction() {
    }

    public PowerLevelFunction(k kVar) {
        if (kVar != null && kVar.d0("power_level")) {
            this.power_level = Integer.valueOf(kVar.Z("power_level").o());
        }
    }

    public PowerLevelFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("power_level")) {
            this.power_level = Integer.valueOf(jSONObject.optInt("power_level"));
        }
    }

    public PowerLevelFunction clone() {
        try {
            return (PowerLevelFunction) super.clone();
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
        return (obj instanceof PowerLevelFunction) && c.a(this.power_level, ((PowerLevelFunction) obj).getPower_level());
    }

    public Integer getPower_level() {
        return this.power_level;
    }

    public void setPower_level(int i10) {
        this.power_level = Integer.valueOf(i10);
    }
}
