package com.tplink.tdp.bean;

import com.tplink.libtputility.tlv.adapter.IPAdapter;
import com.tplink.libtputility.tlv.annotation.TLVCustomAdapter;
import com.tplink.libtputility.tlv.annotation.TLVType;
import pe.i;

@Deprecated
public abstract class BaseTDPDevice implements i {
    @TLVCustomAdapter(IPAdapter.class)
    @TLVType(1)

    /* renamed from: ip  reason: collision with root package name */
    protected String f57620ip;
    @TLVType(2)
    protected String mac;
    private long ttl = System.currentTimeMillis();

    public String getContextId() {
        return getMac();
    }

    public String getIp() {
        return this.f57620ip;
    }

    public String getMac() {
        return this.mac;
    }

    public long getTtl() {
        return this.ttl;
    }

    public void setIp(String str) {
        this.f57620ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setTtl(long j10) {
        this.ttl = j10;
    }
}
