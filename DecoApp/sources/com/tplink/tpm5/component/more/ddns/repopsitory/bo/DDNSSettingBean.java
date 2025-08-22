package com.tplink.tpm5.component.more.ddns.repopsitory.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DDNSSettingBean implements Serializable {
    @SerializedName("ap_changed")
    private boolean apChanged = false;
    @SerializedName("ddns_enable")
    private boolean ddnsEnable = false;
    @SerializedName("ddns_info")
    private DDNSInfoBean mDDNSInfo;

    public DDNSInfoBean getDDNSInfo() {
        return this.mDDNSInfo;
    }

    public boolean isApChanged() {
        return this.apChanged;
    }

    public boolean isDdnsEnable() {
        return this.ddnsEnable;
    }

    public void setApChanged(boolean z10) {
        this.apChanged = z10;
    }

    public void setDDNSInfo(DDNSInfoBean dDNSInfoBean) {
        this.mDDNSInfo = dDNSInfoBean;
    }

    public void setDdnsEnable(boolean z10) {
        this.ddnsEnable = z10;
    }
}
