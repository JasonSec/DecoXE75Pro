package com.tplink.apps.data.iot.client.model.iotfunction.lightstrip;

import com.google.gson.annotations.SerializedName;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class DegreeLinearChangeFunction implements Serializable, Cloneable {
    @SerializedName("diming_linear_change")
    private Boolean dimingLinearChange;

    public DegreeLinearChangeFunction() {
    }

    public DegreeLinearChangeFunction(k kVar) {
        if (kVar != null && kVar.d0("diming_linear_change")) {
            this.dimingLinearChange = Boolean.valueOf(kVar.Z("diming_linear_change").f());
        }
    }

    public DegreeLinearChangeFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("diming_linear_change")) {
            this.dimingLinearChange = Boolean.valueOf(jSONObject.optBoolean("diming_linear_change"));
        }
    }

    public DegreeLinearChangeFunction clone() {
        try {
            return (DegreeLinearChangeFunction) super.clone();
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
        return (obj instanceof DegreeLinearChangeFunction) && c.a(this.dimingLinearChange, ((DegreeLinearChangeFunction) obj).getDimingLinearChange());
    }

    public Boolean getDimingLinearChange() {
        return this.dimingLinearChange;
    }

    public void setDimingLinearChange(Boolean bool) {
        this.dimingLinearChange = bool;
    }
}
