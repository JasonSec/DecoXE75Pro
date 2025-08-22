package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class Spake2pDiscoverBean extends Spake2pBean {
    private String mac;
    @SerializedName("tmp_port")
    private List<Integer> tmpPort;
    private Spake2pTpapInfo tpap;

    public Spake2pDiscoverBean() {
        super("discover");
    }

    public String getMac() {
        return this.mac;
    }

    public List<Integer> getPake() {
        Spake2pTpapInfo spake2pTpapInfo = this.tpap;
        return (spake2pTpapInfo == null || spake2pTpapInfo.getPake() == null) ? new ArrayList() : this.tpap.getPake();
    }

    public List<Integer> getTmpPort() {
        return this.tmpPort;
    }

    public Spake2pTpapInfo getTpap() {
        return this.tpap;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setTmpPort(List<Integer> list) {
        this.tmpPort = list;
    }

    public void setTpap(Spake2pTpapInfo spake2pTpapInfo) {
        this.tpap = spake2pTpapInfo;
    }
}
