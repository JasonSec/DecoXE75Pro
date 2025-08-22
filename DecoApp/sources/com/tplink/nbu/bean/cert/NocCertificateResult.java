package com.tplink.nbu.bean.cert;

public class NocCertificateResult {
    private String certificate;
    private String certificateChain;

    public String getCertificate() {
        return this.certificate;
    }

    public String getCertificateChain() {
        return this.certificateChain;
    }

    public void setCertificate(String str) {
        this.certificate = str;
    }

    public void setCertificateChain(String str) {
        this.certificateChain = str;
    }
}
