package com.tplink.tpm5.component.more.hybridmesh.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HybridMeshInfoBean {
    @SerializedName("backup_device_id")
    private String deviceId;
    private Boolean enable;
    @SerializedName("has_set_hybrid_mesh")
    private Boolean hasSetHybridMesh;

    public HybridMeshInfoBean() {
    }

    public HybridMeshInfoBean(Boolean bool) {
        this.enable = bool;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public boolean hasSetHybridMesh() {
        Boolean bool = this.hasSetHybridMesh;
        return bool != null && bool.booleanValue();
    }

    public boolean isEnable() {
        Boolean bool = this.enable;
        return bool != null && bool.booleanValue();
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setHasSetHybridMesh(Boolean bool) {
        this.hasSetHybridMesh = bool;
    }
}
