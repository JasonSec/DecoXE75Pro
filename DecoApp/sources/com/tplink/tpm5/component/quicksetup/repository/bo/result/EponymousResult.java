package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.EponymousNetworkBean;

public class EponymousResult {
    @SerializedName("eponymous_network")
    private EponymousNetworkBean eponymousNetwork;
    @SerializedName("eponymous_network_exist")
    private boolean exist;

    public EponymousNetworkBean getEponymousNetwork() {
        return this.eponymousNetwork;
    }

    public boolean isExist() {
        return this.exist;
    }

    public void setEponymousNetwork(EponymousNetworkBean eponymousNetworkBean) {
        this.eponymousNetwork = eponymousNetworkBean;
    }

    public void setExist(boolean z10) {
        this.exist = z10;
    }
}
