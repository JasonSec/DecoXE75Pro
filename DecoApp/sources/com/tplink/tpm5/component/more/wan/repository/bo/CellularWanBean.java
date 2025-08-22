package com.tplink.tpm5.component.more.wan.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;
import java.io.Serializable;

public class CellularWanBean implements Serializable {
    private static final long serialVersionUID = -7069430464695359313L;
    @SerializedName("cellular_wan")
    private CellularWanResult cellularWan;
    @SerializedName("ethernet_wan")
    private CellularWanResult ethernetWan;

    public CellularWanResult getCellularWan() {
        return this.cellularWan;
    }

    public CellularWanResult getEthernetWan() {
        return this.ethernetWan;
    }

    public void setCellularWan(CellularWanResult cellularWanResult) {
        this.cellularWan = cellularWanResult;
    }

    public void setEthernetWan(CellularWanResult cellularWanResult) {
        this.ethernetWan = cellularWanResult;
    }
}
