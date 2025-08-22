package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import java.util.ArrayList;
import java.util.List;

public class DeviceFeatureComponentBean {
    @SerializedName("owner")
    private List<NegotiationComponentBean> ownerComponentList = new ArrayList();
    @SerializedName("user")
    private List<NegotiationComponentBean> userComponentList = new ArrayList();

    public List<NegotiationComponentBean> getOwnerComponentList() {
        return this.ownerComponentList;
    }

    public List<NegotiationComponentBean> getUserComponentList() {
        return this.userComponentList;
    }

    public void setOwnerComponentList(List<NegotiationComponentBean> list) {
        this.ownerComponentList = list;
    }

    public void setUserComponentList(List<NegotiationComponentBean> list) {
        this.userComponentList = list;
    }
}
