package com.tplink.apps.data.iot.client.model.iotfunction.occupancytag;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class OccupancyArrivalFunction implements Serializable, Cloneable {
    private Boolean is_arrival;

    public OccupancyArrivalFunction() {
    }

    public OccupancyArrivalFunction(k kVar) {
        if (kVar != null && kVar.d0("is_arrival")) {
            this.is_arrival = Boolean.valueOf(kVar.Z("is_arrival").f());
        }
    }

    public OccupancyArrivalFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("is_arrival")) {
            this.is_arrival = Boolean.valueOf(jSONObject.optBoolean("is_arrival"));
        }
    }

    public OccupancyArrivalFunction clone() {
        try {
            return (OccupancyArrivalFunction) super.clone();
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
        return (obj instanceof OccupancyArrivalFunction) && c.a(this.is_arrival, ((OccupancyArrivalFunction) obj).is_arrival());
    }

    public Boolean is_arrival() {
        return this.is_arrival;
    }

    public void setIs_arrival(boolean z10) {
        this.is_arrival = Boolean.valueOf(z10);
    }
}
