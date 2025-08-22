package com.tplink.apps.data.iot.client.model.base;

import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.iotdetail.OccupancyTagDetail;
import java.io.Serializable;

public class IotOccupancyTagBean extends IotClientBean implements Serializable, Cloneable {
    OccupancyTagDetail occupancyTagDetail;

    public IotOccupancyTagBean() {
    }

    public IotOccupancyTagBean(i iVar) {
        if (iVar != null) {
            this.occupancyTagDetail = new OccupancyTagDetail(iVar);
        }
    }

    public IotOccupancyTagBean clone() {
        IotOccupancyTagBean iotOccupancyTagBean = (IotOccupancyTagBean) super.clone();
        OccupancyTagDetail occupancyTagDetail2 = this.occupancyTagDetail;
        if (occupancyTagDetail2 != null) {
            iotOccupancyTagBean.setDetail(occupancyTagDetail2.clone());
        }
        return iotOccupancyTagBean;
    }

    public OccupancyTagDetail getDetail() {
        return this.occupancyTagDetail;
    }

    public OccupancyTagDetail getOccupancyTagDetail() {
        return this.occupancyTagDetail;
    }

    public boolean isModifyArrivalStatusSupport() {
        return (getSubcategory().intValue() & 1) > 0;
    }

    public boolean is_arrival() {
        OccupancyTagDetail occupancyTagDetail2 = this.occupancyTagDetail;
        return (occupancyTagDetail2 == null || occupancyTagDetail2.getOccupancyArrivalFunction() == null || this.occupancyTagDetail.getOccupancyArrivalFunction().is_arrival() == null || !this.occupancyTagDetail.getOccupancyArrivalFunction().is_arrival().booleanValue()) ? false : true;
    }

    public boolean is_empty() {
        return this.occupancyTagDetail.getOccupancyArrivalFunction() == null;
    }

    public void setDetail(Object obj) {
        this.occupancyTagDetail = (OccupancyTagDetail) obj;
    }

    public void setIs_arrival(boolean z10) {
        if (this.occupancyTagDetail.getOccupancyArrivalFunction() != null) {
            this.occupancyTagDetail.getOccupancyArrivalFunction().setIs_arrival(z10);
        }
    }

    public void setOccupancyTagDetail(OccupancyTagDetail occupancyTagDetail2) {
        this.occupancyTagDetail = occupancyTagDetail2;
    }
}
