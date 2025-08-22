package com.tplink.apps.data.iot.client.model.iotfunction.light;

import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.c;
import java.io.Serializable;
import org.json.JSONObject;

public class DimingDegreeFunction implements Serializable, Cloneable {
    private Integer diming_degree;

    public DimingDegreeFunction() {
    }

    public DimingDegreeFunction(k kVar) {
        if (kVar != null && kVar.d0("diming_degree")) {
            this.diming_degree = Integer.valueOf(kVar.Z("diming_degree").o());
        }
    }

    public DimingDegreeFunction(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("diming_degree")) {
            this.diming_degree = Integer.valueOf(jSONObject.optInt("diming_degree"));
        }
    }

    public DimingDegreeFunction clone() {
        try {
            return (DimingDegreeFunction) super.clone();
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
        return (obj instanceof DimingDegreeFunction) && c.a(this.diming_degree, ((DimingDegreeFunction) obj).getDiming_degree());
    }

    public Integer getDiming_degree() {
        return this.diming_degree;
    }

    public void setDiming_degree(Integer num) {
        this.diming_degree = num;
    }
}
