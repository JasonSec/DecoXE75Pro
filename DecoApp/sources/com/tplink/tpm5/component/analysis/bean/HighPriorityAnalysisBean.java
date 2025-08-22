package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.SafeIntegerTypeAdapter;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.b;

public class HighPriorityAnalysisBean {
    @SerializedName("client_type")
    private String clientType;
    @SerializedName("network_type")
    private String networkType;
    private Boolean online;
    private boolean qos;
    private SaveResultType saveResult;
    @SerializedName("time_period")
    @JsonAdapter(SafeIntegerTypeAdapter.class)
    private Integer timePeriod;
    private String version;

    public HighPriorityAnalysisBean() {
    }

    public HighPriorityAnalysisBean(ClientBean clientBean, SaveResultType saveResultType, boolean z10) {
        this.clientType = b.Q(clientBean);
        this.timePeriod = clientBean.getTimePeriod();
        this.qos = z10;
        this.online = Boolean.valueOf(clientBean.isOnline());
        this.networkType = clientBean.getInterfaceType();
        this.saveResult = saveResultType;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public Integer getTimePeriod() {
        return this.timePeriod;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isQos() {
        return this.qos;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setQos(boolean z10) {
        this.qos = z10;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setTimePeriod(Integer num) {
        this.timePeriod = num;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return rd.b.a().z(this);
    }
}
