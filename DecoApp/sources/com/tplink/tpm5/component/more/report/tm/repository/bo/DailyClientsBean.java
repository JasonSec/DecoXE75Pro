package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DailyClientsBean implements Serializable {
    @SerializedName("client_count_list")
    private List<Integer> clientCountList = new ArrayList();
    @SerializedName("new_client_list")
    private List<ClientInfoBean> newClientList = new ArrayList();

    public List<Integer> getClientCountList() {
        return this.clientCountList;
    }

    public List<ClientInfoBean> getNewClientList() {
        return this.newClientList;
    }

    public List<ClientInfoBean> getNewClientListBySort() {
        ArrayList arrayList = new ArrayList(this.newClientList);
        Collections.sort(arrayList);
        return arrayList;
    }

    public void setClientCountList(List<Integer> list) {
        this.clientCountList = list;
    }

    public void setNewClientList(List<ClientInfoBean> list) {
        this.newClientList = list;
    }
}
