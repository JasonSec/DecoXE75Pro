package com.tplink.apps.data.iot.client.model.base.ble;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotOccupancyTagBean;
import java.io.Serializable;
import x4.a;

public class BleOccupancyTagBean extends IotOccupancyTagBean implements Serializable, a, Cloneable {
    private String dev_id;
    private String unique_id;

    public BleOccupancyTagBean() {
    }

    public BleOccupancyTagBean(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("dev_id")) {
                this.dev_id = t10.Z("dev_id").G();
            }
            if (t10.d0("unique_id")) {
                this.unique_id = t10.Z("unique_id").G();
            }
        }
    }

    public BleOccupancyTagBean clone() {
        return (BleOccupancyTagBean) super.clone();
    }

    public String getDev_id() {
        return this.dev_id;
    }

    public String getUnique_id() {
        return this.unique_id;
    }

    public void setDev_id(String str) {
        this.dev_id = str;
    }

    public void setUnique_id(String str) {
        this.unique_id = str;
    }
}
