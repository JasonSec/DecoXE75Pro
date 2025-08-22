package com.tplink.libtpnetwork.mesh.repository.bo.device.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DeviceAliasParams {
    @SerializedName("alias_list")
    private List<DeviceNickParams> aliasList;

    public DeviceAliasParams(List<DeviceNickParams> list) {
        this.aliasList = list;
    }

    public List<DeviceNickParams> getAliasList() {
        return this.aliasList;
    }

    public void setAliasList(List<DeviceNickParams> list) {
        this.aliasList = list;
    }
}
