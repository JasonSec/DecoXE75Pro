package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import rd.b;

public class IpInfoSetResultAnalysisBean {
    @SerializedName("dial_type")
    private EnumWanConnectType dialType;
    private Boolean enable;
    private SaveResultType saveResult;
    private String version;

    public IpInfoSetResultAnalysisBean() {
    }

    public IpInfoSetResultAnalysisBean(Boolean bool, String str, SaveResultType saveResultType, EnumWanConnectType enumWanConnectType) {
        this.enable = bool;
        this.version = str;
        this.saveResult = saveResultType;
        this.dialType = enumWanConnectType;
    }

    public EnumWanConnectType getDialType() {
        return this.dialType;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public String getVersion() {
        return this.version;
    }

    public void setDialType(EnumWanConnectType enumWanConnectType) {
        this.dialType = enumWanConnectType;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
