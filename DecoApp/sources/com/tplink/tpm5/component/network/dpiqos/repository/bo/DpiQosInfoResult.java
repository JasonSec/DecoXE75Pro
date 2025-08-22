package com.tplink.tpm5.component.network.dpiqos.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DpiQosInfoResult extends DpiQosModifyParams {
    @SerializedName("dpi_custom_mode_max_count")
    private int dpiCustomModeMaxCount;
    @SerializedName("has_set_dpi_qos")
    private boolean hasSetDpiQos;
    @SerializedName("most_used_apps")
    private List<Integer> mostUsedApps;

    public int getDpiCustomModeMaxCount() {
        return this.dpiCustomModeMaxCount;
    }

    public List<Integer> getMostUsedApps() {
        return this.mostUsedApps;
    }

    public boolean isHasSetDpiQos() {
        return this.hasSetDpiQos;
    }

    public void setDpiCustomModeMaxCount(int i10) {
        this.dpiCustomModeMaxCount = i10;
    }

    public void setHasSetDpiQos(boolean z10) {
        this.hasSetDpiQos = z10;
    }

    public void setMostUsedApps(List<Integer> list) {
        this.mostUsedApps = list;
    }
}
