package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.LocationBase64TypeAdapter;
import java.io.Serializable;

public class NetworkDownContentV2 implements Serializable {
    @SerializedName("custom_nickname")
    @JsonAdapter(LocationBase64TypeAdapter.class)
    private String customNickname;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("inet_error_msg")
    private String internetErrorMessage;
    @SerializedName("isp_error_code")
    private int ispErrorCode;
    private String nickname;

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getInternetErrorMessage() {
        return this.internetErrorMessage;
    }

    public int getIspErrorCode() {
        return this.ispErrorCode;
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

    public void setInternetErrorMessage(String str) {
        this.internetErrorMessage = str;
    }

    public void setIspErrorCode(int i10) {
        this.ispErrorCode = i10;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
