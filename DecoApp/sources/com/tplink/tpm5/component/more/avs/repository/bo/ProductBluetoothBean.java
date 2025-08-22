package com.tplink.tpm5.component.more.avs.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class ProductBluetoothBean {
    private boolean bluetooth;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("bt_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public ProductBluetoothBean() {
    }

    public ProductBluetoothBean(String str, boolean z10) {
        this.deviceId = str;
        this.bluetooth = z10;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getName() {
        return this.name;
    }

    public boolean isBluetooth() {
        return this.bluetooth;
    }

    public void setBluetooth(boolean z10) {
        this.bluetooth = z10;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
