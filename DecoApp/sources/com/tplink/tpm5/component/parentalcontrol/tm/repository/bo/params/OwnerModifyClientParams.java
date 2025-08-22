package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import java.util.ArrayList;
import java.util.List;

public class OwnerModifyClientParams {
    @SerializedName("client_list")
    @Expose(deserialize = false)
    private List<OwnerClientBean> clientBean = new ArrayList();
    @SerializedName("owner_id")
    private String ownerId;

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
