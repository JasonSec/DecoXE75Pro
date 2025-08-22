package com.tplink.tpm5.component.network.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ClientBlockListResult implements Serializable {
    @SerializedName("client_list")
    private List<ClientBlockBean> clientBlockList = new ArrayList();
    @SerializedName("max_count")
    private Integer maxCount;

    public List<ClientBlockBean> getClientBlockList() {
        return this.clientBlockList;
    }

    public Integer getMaxCount() {
        return this.maxCount;
    }

    public void setClientBlockList(List<ClientBlockBean> list) {
        this.clientBlockList = list;
    }

    public void setMaxCount(Integer num) {
        this.maxCount = num;
    }
}
