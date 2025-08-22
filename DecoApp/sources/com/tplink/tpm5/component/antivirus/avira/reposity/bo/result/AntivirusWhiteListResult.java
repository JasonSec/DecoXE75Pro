package com.tplink.tpm5.component.antivirus.avira.reposity.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusWhiteListBean;
import java.io.Serializable;

public class AntivirusWhiteListResult implements Serializable {
    @SerializedName("intrusion_prevention_max_count")
    private int intrusionPreventionMaxCount;
    @SerializedName("iot_protection_max_count")
    private int iotProtectionMaxCount;
    @SerializedName("web_protection_max_count")
    private int webProtectionMaxCount;
    @SerializedName("white_list")
    private AntivirusWhiteListBean whiteList;

    public int getIntrusionPreventionMaxCount() {
        return this.intrusionPreventionMaxCount;
    }

    public int getIotProtectionMaxCount() {
        return this.iotProtectionMaxCount;
    }

    public int getWebProtectionMaxCount() {
        return this.webProtectionMaxCount;
    }

    public AntivirusWhiteListBean getWhiteList() {
        return this.whiteList;
    }

    public void setIntrusionPreventionMaxCount(int i10) {
        this.intrusionPreventionMaxCount = i10;
    }

    public void setIotProtectionMaxCount(int i10) {
        this.iotProtectionMaxCount = i10;
    }

    public void setWebProtectionMaxCount(int i10) {
        this.webProtectionMaxCount = i10;
    }

    public void setWhiteList(AntivirusWhiteListBean antivirusWhiteListBean) {
        this.whiteList = antivirusWhiteListBean;
    }
}
