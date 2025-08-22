package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class ClientInfoBean {
    @SerializedName("offline_clients")
    private ClientDetailBean offlineClients;
    @SerializedName("online_clients")
    private ClientDetailBean onlineClients;

    private static class ClientDetailBean {
        private int guest;
        private int iot;
        private int main;

        public ClientDetailBean(int i10, int i11, int i12) {
            this.main = i10;
            this.guest = i11;
            this.iot = i12;
        }

        public int getGuest() {
            return this.guest;
        }

        public int getIot() {
            return this.iot;
        }

        public int getMain() {
            return this.main;
        }

        public void setGuest(int i10) {
            this.guest = i10;
        }

        public void setIot(int i10) {
            this.iot = i10;
        }

        public void setMain(int i10) {
            this.main = i10;
        }
    }

    public ClientInfoBean(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.onlineClients = new ClientDetailBean(i10, i11, i12);
        this.offlineClients = new ClientDetailBean(i13, i14, i15);
    }

    public ClientDetailBean getOfflineClients() {
        return this.offlineClients;
    }

    public ClientDetailBean getOnlineClients() {
        return this.onlineClients;
    }

    public void setOfflineClients(ClientDetailBean clientDetailBean) {
        this.offlineClients = clientDetailBean;
    }

    public void setOnlineClients(ClientDetailBean clientDetailBean) {
        this.onlineClients = clientDetailBean;
    }
}
