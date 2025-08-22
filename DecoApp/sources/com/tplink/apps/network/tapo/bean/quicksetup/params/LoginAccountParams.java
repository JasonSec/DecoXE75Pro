package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.apps.extensions.json.Base64TypeAdapter;

public class LoginAccountParams {
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String username;

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
