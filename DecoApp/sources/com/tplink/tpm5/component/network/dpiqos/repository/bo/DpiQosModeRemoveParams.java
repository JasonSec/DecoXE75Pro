package com.tplink.tpm5.component.network.dpiqos.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DpiQosModeRemoveParams {
    @SerializedName("dpi_qos_mode_id_list")
    private List<String> dpiQosModeIdList;

    public DpiQosModeRemoveParams() {
    }

    public DpiQosModeRemoveParams(List<String> list) {
        this.dpiQosModeIdList = list;
    }

    public List<String> getDpiQosModeIdList() {
        return this.dpiQosModeIdList;
    }

    public void setDpiQosModeIdList(List<String> list) {
        this.dpiQosModeIdList = list;
    }
}
