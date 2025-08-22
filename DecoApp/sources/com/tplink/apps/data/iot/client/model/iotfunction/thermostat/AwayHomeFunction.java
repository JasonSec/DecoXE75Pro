package com.tplink.apps.data.iot.client.model.iotfunction.thermostat;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class AwayHomeFunction implements Serializable, Cloneable {
    private String away_home_mode;

    public AwayHomeFunction() {
    }

    public AwayHomeFunction(k kVar) {
        if (kVar != null && kVar.d0("away_home_mode")) {
            this.away_home_mode = kVar.Z("away_home_mode").G();
        }
    }

    public AwayHomeFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("away_home_mode")) {
            this.away_home_mode = jSONObject.optString("away_home_mode");
        }
    }

    public AwayHomeFunction clone() {
        try {
            return (AwayHomeFunction) super.clone();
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
        return (obj instanceof AwayHomeFunction) && c.a(this.away_home_mode, ((AwayHomeFunction) obj).getAway_home_mode());
    }

    public String getAway_home_mode() {
        return this.away_home_mode;
    }

    public void setAway_home_mode(String str) {
        this.away_home_mode = str;
    }
}
