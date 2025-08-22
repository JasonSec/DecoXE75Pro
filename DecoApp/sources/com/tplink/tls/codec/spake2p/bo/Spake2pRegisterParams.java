package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Spake2pRegisterParams extends Spake2pBean {
    @SerializedName("cipher_suites")
    private List<Integer> cipherSuites;
    private List<String> encryption;
    @SerializedName("passcode_type")
    private String passcodeType;
    @SerializedName("stok")
    private String sessionId;
    @SerializedName("user_random")
    private String userRandom;
    private String username;

    public Spake2pRegisterParams() {
        super("pake_register");
    }

    public Spake2pRegisterParams(String str, String str2, List<Integer> list, List<String> list2, String str3, String str4) {
        super("pake_register");
        this.username = str;
        this.userRandom = str2;
        this.cipherSuites = list;
        this.encryption = list2;
        this.passcodeType = str3;
        this.sessionId = str4;
    }

    public List<Integer> getCipherSuites() {
        return this.cipherSuites;
    }

    public List<String> getEncryption() {
        return this.encryption;
    }

    public String getPasscodeType() {
        return this.passcodeType;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getUserRandom() {
        return this.userRandom;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCipherSuites(List<Integer> list) {
        this.cipherSuites = list;
    }

    public void setEncryption(List<String> list) {
        this.encryption = list;
    }

    public void setPasscodeType(String str) {
        this.passcodeType = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setUserRandom(String str) {
        this.userRandom = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
