package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import java.util.ArrayList;
import java.util.List;

public class OwnerAddClientParams {
    @SerializedName("client_list")
    @Expose(deserialize = false)
    private List<OwnerClientBean> clientBean;
    @SerializedName("owner_id")
    private String ownerId;

    public OwnerAddClientParams() {
        this.clientBean = new ArrayList();
    }

    public OwnerAddClientParams(String str, List<OwnerClientBean> list) {
        new ArrayList();
        this.ownerId = str;
        this.clientBean = list;
    }

    public List<OwnerClientBean> getClientBean() {
        return this.clientBean;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setClientBean(List<OwnerClientBean> list) {
        this.clientBean = list;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
