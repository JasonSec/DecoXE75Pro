package com.tplink.tpm5.component.more.ipreservation.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ClientLeaseListBean {
    @SerializedName("client_lease")
    private List<ClientLeaseBean> clientLeaseList;

    public List<ClientLeaseBean> getClientLeaseList() {
        return this.clientLeaseList;
    }

    public void setClientLeaseList(List<ClientLeaseBean> list) {
        this.clientLeaseList = list;
    }
}
