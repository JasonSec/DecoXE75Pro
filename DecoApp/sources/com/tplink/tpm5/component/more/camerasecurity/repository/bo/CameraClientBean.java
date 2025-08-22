package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.util.List;

public class CameraClientBean {
    @SerializedName("client_type")
    private String clientType;
    private String mac;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private List<TrafficInfoBean> trafficInfo;

    public CameraClientBean() {
    }

    public CameraClientBean(String str, String str2, String str3) {
        this.mac = str;
        this.name = str2;
        this.clientType = str3;
    }

    public CameraClientBean(String str, String str2, String str3, List<TrafficInfoBean> list) {
        this.mac = str;
        this.name = str2;
        this.clientType = str3;
        this.trafficInfo = list;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public List<TrafficInfoBean> getTrafficInfo() {
        return this.trafficInfo;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTrafficInfo(List<TrafficInfoBean> list) {
        this.trafficInfo = list;
    }
}
