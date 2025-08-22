package com.tplink.nbu.bean.matter;

public class MatterICACResult {
    private String cat;
    private String fabricId;
    private String icac;
    private String ipk;
    private String nodeId;
    private String rcac;

    public String getCat() {
        return this.cat;
    }

    public String getFabricId() {
        return this.fabricId;
    }

    public String getIcac() {
        return this.icac;
    }

    public String getIpk() {
        return this.ipk;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public String getRcac() {
        return this.rcac;
    }

    public void setCat(String str) {
        this.cat = str;
    }

    public void setFabricId(String str) {
        this.fabricId = str;
    }

    public void setIcac(String str) {
        this.icac = str;
    }

    public void setIpk(String str) {
        this.ipk = str;
    }

    public void setNodeId(String str) {
        this.nodeId = str;
    }

    public void setRcac(String str) {
        this.rcac = str;
    }
}
