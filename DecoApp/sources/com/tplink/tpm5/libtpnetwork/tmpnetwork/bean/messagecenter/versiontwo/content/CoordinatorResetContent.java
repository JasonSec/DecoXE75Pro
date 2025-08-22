package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.versiontwo.content;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.Base64TypeAdapter;
import java.io.Serializable;
import org.json.JSONObject;
import xd.a;

public class CoordinatorResetContent implements Serializable {
    static final long serialVersionUID = -8061034689273504108L;
    @JsonAdapter(Base64TypeAdapter.class)
    private String custom_nickname;
    private String device_id;
    private String nickname;

    public CoordinatorResetContent() {
    }

    public CoordinatorResetContent(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.device_id = jSONObject.optString("device_id");
            this.nickname = jSONObject.optString("nickname");
            this.custom_nickname = a.a(jSONObject.optString("custom_nickname"));
        }
    }

    public String getCustom_nickname() {
        return this.custom_nickname;
    }

    public String getDevice_id() {
        return this.device_id;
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

    public void setNickname(String str) {
        this.nickname = str;
    }
}
