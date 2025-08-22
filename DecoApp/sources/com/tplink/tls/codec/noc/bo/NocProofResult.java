package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.security.cipher.SecEncryptor;
import com.tplink.tls.session.e;
import oe.a;
import org.bouncycastle.util.encoders.c;

public class NocProofResult extends NocBean {
    @SerializedName("dev_proof_encrypt")
    private String devProof;
    @SerializedName("expired")
    private int sessionExpired;
    @SerializedName("stok")
    private String sessionId;
    private String tag;

    public NocProofResult() {
        super("noc_proof");
    }

    public String getDevProof() {
        return this.devProof;
    }

    public NocDevProofBean getRawDevProof(a aVar) {
        return (NocDevProofBean) e.f57743a.n(new String(aVar.b().a(new SecEncryptor.a(c.c(getDevProof()), c.c(getTag())).a(), 1)), NocDevProofBean.class);
    }

    public int getSessionExpired() {
        return this.sessionExpired;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getTag() {
        return this.tag;
    }

    public void setDevProof(String str) {
        this.devProof = str;
    }

    public void setSessionExpired(int i10) {
        this.sessionExpired = i10;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }
}
