package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;

public class QuickSetupDeviceInfoBean implements Serializable {
    private String avatar;
    private String location;
    @JsonAdapter(Base64TypeAdapter.class)
    private String nickname;

    public QuickSetupDeviceInfoBean() {
    }

    public QuickSetupDeviceInfoBean(String str, String str2) {
        this.nickname = str;
        this.avatar = str2;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getLocation() {
        return this.location;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
