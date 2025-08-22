package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.Base64TypeAdapter;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean.InetErrorType;
import java.io.Serializable;
import org.json.JSONObject;
import xd.a;

public class NetworkDownContent implements Serializable {
    static final long serialVersionUID = 4242645104650508053L;
    @JsonAdapter(Base64TypeAdapter.class)
    private String custom_nickname;
    private String device_id;
    private InetErrorType inet_error_msg;
    private int isp_error_code;
    private String nickname;

    public NetworkDownContent() {
    }

    public NetworkDownContent(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.device_id = jSONObject.optString("device_id");
            this.nickname = jSONObject.optString("nickname");
            this.custom_nickname = a.a(jSONObject.optString("custom_nickname"));
            this.inet_error_msg = InetErrorType.fromString(jSONObject.optString("inet_error_msg"));
            this.isp_error_code = jSONObject.optInt("isp_error_code");
        }
    }

    public String getCustom_nickname() {
        return this.custom_nickname;
    }

    public String getDevice_id() {
        return this.device_id;
    }

    public InetErrorType getInet_error_msg() {
        return this.inet_error_msg;
    }

    public int getIsp_error_code() {
        return this.isp_error_code;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setCustom_nickname(String str) {
        this.custom_nickname = str;
    }

    public void setDevice_id(String str) {
        this.device_id = str;
    }

    public void setInet_error_msg(InetErrorType inetErrorType) {
        this.inet_error_msg = inetErrorType;
    }

    public void setIsp_error_code(int i10) {
        this.isp_error_code = i10;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
