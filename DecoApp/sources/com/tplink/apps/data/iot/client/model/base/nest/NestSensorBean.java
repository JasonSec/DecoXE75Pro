package com.tplink.apps.data.iot.client.model.base.nest;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotSensorBean;
import z4.a;

public class NestSensorBean extends IotSensorBean implements a, Cloneable {
    private String structure_id;

    public NestSensorBean() {
    }

    public NestSensorBean(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("structure_id")) {
                this.structure_id = t10.Z("structure_id").G();
            }
        }
    }

    public NestSensorBean clone() {
        return (NestSensorBean) super.clone();
    }

    public String getStructure_id() {
        return this.structure_id;
    }

    public void setStructure_id(String str) {
        this.structure_id = str;
    }
}
