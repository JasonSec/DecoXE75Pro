package com.tplink.libtpnetwork.mesh.repository.bo.negotiation.params;

public class SyncParams {
    private String lang;

    public SyncParams(String str) {
        this.lang = str;
    }

    public String getLang() {
        return this.lang;
    }

    public void setLang(String str) {
        this.lang = str;
    }
}
