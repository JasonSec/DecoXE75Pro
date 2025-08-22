package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.b;

public class BlockClientAnalysisBean {
    @SerializedName("client_type")
    private String clientType;
    @SerializedName("network_type")
    private String networkType;
    private Boolean online;
    private SaveResultType saveResult;

    public BlockClientAnalysisBean() {
    }

    public BlockClientAnalysisBean(ClientBean clientBean, SaveResultType saveResultType) {
        this.online = clientBean.getOnline();
        this.networkType = clientBean.getInterfaceType();
        this.clientType = b.Q(clientBean);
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

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return rd.b.a().z(this);
    }
}
