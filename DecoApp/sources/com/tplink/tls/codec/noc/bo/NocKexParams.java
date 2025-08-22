package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class NocKexParams extends NocBean {
    private List<String> encryption;
    @SerializedName("stok")
    private String sessionId;
    @SerializedName("user_pk")
    private String userPublicKey;
    private String username;

    public NocKexParams() {
        super("noc_kex");
    }

    public NocKexParams(String str, List<String> list, String str2, String str3) {
        super("noc_kex");
        this.username = str;
        this.encryption = list;
        this.userPublicKey = str2;
        this.sessionId = str3;
    }

    public List<String> getEncryption() {
        return this.encryption;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getUserPublicKey() {
        return this.userPublicKey;
    }

    public String getUsername() {
        return this.username;
    }

    public void setEncryption(List<String> list) {
        this.encryption = list;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setUserPublicKey(String str) {
        this.userPublicKey = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
