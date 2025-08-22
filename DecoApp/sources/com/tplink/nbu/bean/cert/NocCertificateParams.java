package com.tplink.nbu.bean.cert;

public class NocCertificateParams {
    private String csr;
    private String userToken;

    public NocCertificateParams() {
    }

    public NocCertificateParams(String str, String str2) {
        this.userToken = str;
        this.csr = str2;
    }

    public String getCsr() {
        return this.csr;
    }

    public String getUserToken() {
        return this.userToken;
    }

    public void setCsr(String str) {
        this.csr = str;
    }

    public void setUserToken(String str) {
        this.userToken = str;
    }
}
