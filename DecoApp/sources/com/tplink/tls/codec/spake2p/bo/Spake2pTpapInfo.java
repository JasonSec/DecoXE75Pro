package com.tplink.tls.codec.spake2p.bo;

import java.util.List;

public class Spake2pTpapInfo {
    private Integer dac;
    private Integer noc;
    private List<Integer> pake;
    private Integer port;
    private Integer tls;

    public Integer getDac() {
        return this.dac;
    }

    public int getDacValue() {
        Integer num = this.dac;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Integer getNoc() {
        return this.noc;
    }

    public List<Integer> getPake() {
        return this.pake;
    }

    public Integer getPort() {
        return this.port;
    }

    public Integer getTls() {
        return this.tls;
    }

    public int getTlsValue() {
        Integer num = this.tls;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public void setDac(Integer num) {
        this.dac = num;
    }

    public void setNoc(Integer num) {
        this.noc = num;
    }

    public void setPake(List<Integer> list) {
        this.pake = list;
    }

    public void setPort(Integer num) {
        this.port = num;
    }

    public void setTls(Integer num) {
        this.tls = num;
    }
}
