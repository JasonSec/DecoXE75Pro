package com.tplink.tls.codec.tslp.bo;

import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.tplink.tls.session.e;
import ve.a;

public class TslpAuthResponse implements TslpResponse {
    @SerializedName("error_code")
    private int errorCode;
    @SerializedName("error_info")
    private i errorInfo;
    private String msg;
    private i result;
    private transient int sequence;

    public TslpAuthResponse() {
    }

    public TslpAuthResponse(int i10, i iVar, String str, int i11, i iVar2) {
        this.errorCode = i10;
        this.errorInfo = iVar;
        this.msg = str;
        this.result = iVar2;
        this.sequence = i11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TslpAuthResponse(int r8, java.lang.Object r9, java.lang.String r10, int r11, java.lang.Object r12) {
        /*
            r7 = this;
            com.google.gson.Gson r0 = com.tplink.tls.session.e.f57743a
            com.google.gson.i r3 = r0.G(r9)
            com.google.gson.i r6 = r0.G(r12)
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            r1.<init>((int) r2, (com.google.gson.i) r3, (java.lang.String) r4, (int) r5, (com.google.gson.i) r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tls.codec.tslp.bo.TslpAuthResponse.<init>(int, java.lang.Object, java.lang.String, int, java.lang.Object):void");
    }

    public a buildPacket() {
        return a.p(this.sequence, e.f57743a.z(this).getBytes(), true);
    }

    public <T> T fromResult(Class<T> cls) {
        return e.f57743a.i(this.result, cls);
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public i getErrorInfo() {
        return this.errorInfo;
    }

    public String getMsg() {
        return this.msg;
    }

    public i getResult() {
        return this.result;
    }

    public int getSequence() {
        return this.sequence;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setErrorInfo(i iVar) {
        this.errorInfo = iVar;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(i iVar) {
        this.result = iVar;
    }

    public void setSequence(int i10) {
        this.sequence = i10;
    }
}
