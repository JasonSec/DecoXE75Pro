package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.LocationBase64TypeAdapter;

public class QsReplaceFapNickNameBean {
    @SerializedName("custom_nickname")
    @JsonAdapter(LocationBase64TypeAdapter.class)
    private String customNickname;
    private String nickname;

    public QsReplaceFapNickNameBean() {
    }

    public QsReplaceFapNickNameBean(String str) {
        this.nickname = str;
    }

    public QsReplaceFapNickNameBean(String str, String str2) {
        this.nickname = str;
        this.customNickname = str2;
    }

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setCustomNickname(String str) {
        this.customNickname = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
