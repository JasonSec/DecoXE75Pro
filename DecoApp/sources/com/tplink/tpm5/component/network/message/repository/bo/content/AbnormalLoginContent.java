package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class AbnormalLoginContent implements Serializable {
    private String ipAddress;
    private String location;
    private long loginTime;
    private String terminalMeta;
    private String terminalModel;
    private String terminalName;

    public AbnormalLoginContent(String str, String str2, String str3, String str4, String str5) {
        this.terminalMeta = str;
        this.terminalName = str2;
        this.terminalModel = str3;
        this.ipAddress = str4;
        this.location = str5;
    }

    public AbnormalLoginContent(String str, String str2, String str3, String str4, String str5, long j10) {
        this.terminalMeta = str;
        this.terminalName = str2;
        this.terminalModel = str3;
        this.ipAddress = str4;
        this.location = str5;
        this.loginTime = j10;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getLocation() {
        return this.location;
    }

    public long getLoginTime() {
        return this.loginTime;
    }

    public String getTerminalMeta() {
        return this.terminalMeta;
    }

    public String getTerminalModel() {
        return this.terminalModel;
    }

    public String getTerminalName() {
        return this.terminalName;
    }

    public void setIpAddress(String str) {
        this.ipAddress = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLoginTime(long j10) {
        this.loginTime = j10;
    }

    public void setTerminalMeta(String str) {
        this.terminalMeta = str;
    }

    public void setTerminalModel(String str) {
        this.terminalModel = str;
    }

    public void setTerminalName(String str) {
        this.terminalName = str;
    }
}
