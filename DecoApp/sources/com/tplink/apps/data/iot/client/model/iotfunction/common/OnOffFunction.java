package com.tplink.apps.data.iot.client.model.iotfunction.common;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class OnOffFunction implements Serializable, Cloneable {
    private Boolean is_on;

    public OnOffFunction() {
    }

    public OnOffFunction(k kVar) {
        if (kVar != null && kVar.d0("is_on")) {
            this.is_on = Boolean.valueOf(kVar.Z("is_on").f());
        }
    }

    public OnOffFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("is_on")) {
            this.is_on = Boolean.valueOf(jSONObject.optBoolean("is_on"));
        }
    }

    public OnOffFunction clone() {
        try {
            return (OnOffFunction) super.clone();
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
        return (obj instanceof OnOffFunction) && c.a(this.is_on, ((OnOffFunction) obj).is_on());
    }

    public Boolean is_on() {
        return this.is_on;
    }

    public void setIs_on(Boolean bool) {
        this.is_on = bool;
    }
}
