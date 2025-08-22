package com.tplink.tls.codec.tslp.bo;

import com.google.gson.i;
import com.tplink.tls.session.e;
import ve.a;

public class TslpAuthRequest implements TslpRequest {
    private String method;
    private i params;
    private transient int sequence;

    public TslpAuthRequest() {
    }

    public TslpAuthRequest(String str, i iVar) {
        this.method = str;
        this.params = iVar;
        this.sequence = a.b();
    }

    public TslpAuthRequest(String str, Object obj) {
        this(str, e.f57743a.G(obj));
    }

    public a buildPacket() {
        return a.p(this.sequence, e.f57743a.z(this).getBytes(), false);
    }

    public String getMethod() {
        return this.method;
    }

    public i getParams() {
        return this.params;
    }

    public int getSequence() {
        return this.sequence;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(i iVar) {
        this.params = iVar;
    }

    public void setSequence(int i10) {
        this.sequence = i10;
    }
}
