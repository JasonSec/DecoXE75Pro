package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tls.session.e;
import java.security.cert.Certificate;

public class NocDevProofBean {
    @SerializedName("dev_icac")
    private String devIcac;
    @SerializedName("dev_noc")
    private String devNoc;
    private String proof;

    public String getDevIcac() {
        return this.devIcac;
    }

    public Certificate getDevIcacCertificate() {
        return e.b(this.devIcac);
    }

    public String getDevNoc() {
        return this.devNoc;
    }

    public Certificate getDevNocCertificate() {
        return e.b(this.devNoc);
    }

    public String getProof() {
        return this.proof;
    }

    public void setDevIcac(String str) {
        this.devIcac = str;
    }

    public void setDevNoc(String str) {
        this.devNoc = str;
    }

    public void setProof(String str) {
        this.proof = str;
    }
}
