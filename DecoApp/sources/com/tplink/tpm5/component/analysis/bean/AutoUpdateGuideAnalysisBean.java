package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class AutoUpdateGuideAnalysisBean {
    @SerializedName("auto_upgrade_enable")
    private Boolean autoUpdateEnable;
    @SerializedName("auto_upgrade_support")
    private Boolean autoUpdateSupport;
    @SerializedName("is_auto_update_selected")
    private Boolean isAutoUpdateSelected;
    @SerializedName("is_firmware_need_update")
    private Boolean isFirmwareNeedUpdate;

    public AutoUpdateGuideAnalysisBean() {
    }

    public AutoUpdateGuideAnalysisBean(boolean z10) {
        this.isAutoUpdateSelected = Boolean.valueOf(z10);
    }

    public AutoUpdateGuideAnalysisBean(boolean z10, boolean z11, Boolean bool) {
        this.autoUpdateSupport = Boolean.valueOf(z10);
        if (z10) {
            this.autoUpdateEnable = Boolean.valueOf(z11);
        }
        this.isFirmwareNeedUpdate = bool;
    }

    public Boolean getAutoUpdateEnable() {
        return this.autoUpdateEnable;
    }

    public Boolean getAutoUpdateSelected() {
        return this.isAutoUpdateSelected;
    }

    public Boolean getAutoUpdateSupport() {
        return this.autoUpdateSupport;
    }

    public Boolean getFirmwareNeedUpdate() {
        return this.isFirmwareNeedUpdate;
    }

    public void setAutoUpdateEnable(Boolean bool) {
        this.autoUpdateEnable = bool;
    }

    public void setAutoUpdateSelected(Boolean bool) {
        this.isAutoUpdateSelected = bool;
    }

    public void setAutoUpdateSupport(Boolean bool) {
        this.autoUpdateSupport = bool;
    }

    public void setFirmwareNeedUpdate(Boolean bool) {
        this.isFirmwareNeedUpdate = bool;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
