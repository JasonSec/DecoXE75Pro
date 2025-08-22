package com.tplink.tpm5.component.network.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.util.ArrayList;
import java.util.List;

public class ClientRemoveParams {
    @SerializedName("client_list")
    private List<ClientRemoveBean> clientList = new ArrayList();

    public static class ClientRemoveBean {
        private String mac;

        public ClientRemoveBean(String str) {
            this.mac = str;
        }

        public String getMac() {
            return this.mac;
        }

        public void setMac(String str) {
            this.mac = str;
        }
    }

    public ClientRemoveParams(List<ClientBean> list) {
        for (ClientBean mac : list) {
            this.clientList.add(new ClientRemoveBean(mac.getMac()));
        }
    }

    public List<ClientRemoveBean> getClientList() {
        return this.clientList;
    }

    public void setClientList(List<ClientRemoveBean> list) {
        this.clientList = list;
    }
}
