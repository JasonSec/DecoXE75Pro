package com.tplink.apps.data.iot.client.model.iotdetail;

import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.iotfunction.occupancytag.OccupancyArrivalFunction;
import d5.a;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONObject;

public class OccupancyTagDetail implements a, Serializable, Cloneable {
    private OccupancyArrivalFunction occupancyArrivalFunction;

    public OccupancyTagDetail() {
    }

    public OccupancyTagDetail(i iVar) {
        if (iVar != null && iVar.K()) {
            this.occupancyArrivalFunction = new OccupancyArrivalFunction(iVar.t());
        }
    }

    public OccupancyTagDetail(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("is_arrival")) {
            this.occupancyArrivalFunction = new OccupancyArrivalFunction(jSONObject);
        }
    }

    public OccupancyTagDetail clone() {
        OccupancyTagDetail occupancyTagDetail;
        CloneNotSupportedException e10;
        try {
            occupancyTagDetail = (OccupancyTagDetail) super.clone();
            try {
                OccupancyArrivalFunction occupancyArrivalFunction2 = this.occupancyArrivalFunction;
                if (occupancyArrivalFunction2 != null) {
                    occupancyTagDetail.setOccupancyArrivalFunction(occupancyArrivalFunction2.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return occupancyTagDetail;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            occupancyTagDetail = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return occupancyTagDetail;
        }
        return occupancyTagDetail;
    }

    public OccupancyArrivalFunction getOccupancyArrivalFunction() {
        return this.occupancyArrivalFunction;
    }

    public void setOccupancyArrivalFunction(OccupancyArrivalFunction occupancyArrivalFunction2) {
        this.occupancyArrivalFunction = occupancyArrivalFunction2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.occupancyArrivalFunction != null) {
            arrayList.add("is_arrival");
            arrayList2.add(this.occupancyArrivalFunction.is_arrival());
        }
        return com.tplink.apps.data.iot.client.util.a.a(arrayList, arrayList2);
    }
}
