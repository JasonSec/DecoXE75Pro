package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.b;

public class EditClientAnalysisBean {
    @SerializedName("client_type")
    private String clientType;
    @SerializedName("network_type")
    private String interfaceType;
    @SerializedName("client_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private Boolean online;
    private SaveResultType saveResult;

    public EditClientAnalysisBean(ClientBean clientBean, boolean z10, SaveResultType saveResultType) {
        if (z10) {
            this.clientType = b.Q(clientBean);
        } else {
            this.name = clientBean.getName();
        }
        this.online = Boolean.valueOf(clientBean.isOnline());
        this.interfaceType = clientBean.getInterfaceType();
        this.saveResult = saveResultType;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public String getName() {
        return this.name;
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

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setName(String str) {
        this.name = str;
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
