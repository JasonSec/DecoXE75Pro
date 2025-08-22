package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import rd.b;

public class DHCPServerAnalysisBean {
    @SerializedName("end_ip")
    private String endIP;
    @SerializedName("dns1")
    private String primaryDNS;
    private SaveResultType saveResult;
    @SerializedName("dns2")
    private String secondaryDNS;
    @SerializedName("start_ip")
    private String startIP;

    public DHCPServerAnalysisBean() {
    }

    public DHCPServerAnalysisBean(DHCPServerBean dHCPServerBean, SaveResultType saveResultType) {
        this.startIP = dHCPServerBean.getStartIP();
        this.endIP = dHCPServerBean.getEndIP();
        this.primaryDNS = dHCPServerBean.getPrimaryDNS();
        this.secondaryDNS = dHCPServerBean.getSecondaryDNS();
        this.saveResult = saveResultType;
    }

    public String getEndIP() {
        return this.endIP;
    }

    public String getPrimaryDNS() {
        return this.primaryDNS;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public String getSecondaryDNS() {
        return this.secondaryDNS;
    }

    public String getStartIP() {
        return this.startIP;
    }

    public void setEndIP(String str) {
        this.endIP = str;
    }

    public void setPrimaryDNS(String str) {
        this.primaryDNS = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setSecondaryDNS(String str) {
        this.secondaryDNS = str;
    }

    public void setStartIP(String str) {
        this.startIP = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
