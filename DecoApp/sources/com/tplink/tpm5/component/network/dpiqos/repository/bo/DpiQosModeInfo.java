package com.tplink.tpm5.component.network.dpiqos.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DpiQosModeInfo {
    @SerializedName("dpi_qos_mode_info")
    private List<DpiQosModeBean> dpiQosModeInfoList;

    public DpiQosModeInfo() {
    }

    public DpiQosModeInfo(List<DpiQosModeBean> list) {
        this.dpiQosModeInfoList = list;
    }

    public List<DpiQosModeBean> getDpiQosModeInfoList() {
        return this.dpiQosModeInfoList;
    }

    public void setDpiQosModeInfoList(List<DpiQosModeBean> list) {
        this.dpiQosModeInfoList = list;
    }
}
