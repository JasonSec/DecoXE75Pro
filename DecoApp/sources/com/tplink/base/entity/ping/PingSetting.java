package com.tplink.base.entity.ping;

import java.io.Serializable;

public class PingSetting implements Serializable {
    private Integer count;

    /* renamed from: id  reason: collision with root package name */
    private String f45007id;
    private String ipv6;
    private Integer payloadSize;
    private Float period;
    private Float timeout;
    private Integer ttl;
    private String url;

    public PingSetting() {
    }

    public PingSetting(String str, Integer num) {
        this.url = str;
        this.count = num;
    }

    public PingSetting(String str, Integer num, Float f10) {
        this.url = str;
        this.count = num;
        this.timeout = f10;
    }

    public PingSetting(String str, Integer num, Integer num2, Float f10, Integer num3, Float f11) {
        this.url = str;
        this.count = num;
        this.payloadSize = num2;
        this.timeout = f10;
        this.ttl = num3;
        this.period = f11;
    }

    public Integer getCount() {
        return this.count;
    }

    public String getId() {
        return this.f45007id;
    }

    public String getIpv6() {
        return this.ipv6;
    }

    public Integer getPayloadSize() {
        return this.payloadSize;
    }

    public Float getPeriod() {
        return this.period;
    }

    public Float getTimeout() {
        return this.timeout;
    }

    public Integer getTtl() {
        return this.ttl;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCount(Integer num) {
        this.count = num;
    }

    public void setId(String str) {
        this.f45007id = str;
    }

    public void setIpv6(String str) {
        this.ipv6 = str;
    }

    public void setPayloadSize(Integer num) {
        this.payloadSize = num;
    }

    public void setPeriod(Float f10) {
        this.period = f10;
    }

    public void setTimeout(Float f10) {
        this.timeout = f10;
    }

    public void setTtl(Integer num) {
        this.ttl = num;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
