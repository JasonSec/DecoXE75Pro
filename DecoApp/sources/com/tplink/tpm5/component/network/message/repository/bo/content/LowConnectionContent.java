package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class LowConnectionContent implements Serializable {
    @SerializedName("custom_nickname")
    @JsonAdapter(Base64TypeAdapter.class)
    private String customNickname;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("device_number")
    private int deviceNumber;
    @SerializedName("nickname")
    private String nickname;

    public LowConnectionContent(int i10, String str) {
        this.deviceNumber = i10;
        this.deviceId = str;
    }

    public LowConnectionContent(int i10, String str, String str2) {
        this.deviceNumber = i10;
        this.deviceId = str;
        this.nickname = str2;
    }

    public LowConnectionContent(int i10, String str, String str2, String str3) {
        this.deviceNumber = i10;
        this.deviceId = str;
        this.nickname = str2;
        this.customNickname = str3;
    }

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getDeviceNumber() {
        return this.deviceNumber;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setCustomNickname(String str) {
        this.customNickname = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceNumber(int i10) {
        this.deviceNumber = i10;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
