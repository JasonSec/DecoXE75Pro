package com.tplink.libtpinappmessaging.model;

public class i extends f {

    /* renamed from: g  reason: collision with root package name */
    private String f55629g;

    /* renamed from: h  reason: collision with root package name */
    private String f55630h;

    /* renamed from: i  reason: collision with root package name */
    private String f55631i;

    public i() {
        this.f55618a = "browser's webUrl";
    }

    public String k() {
        return this.f55630h;
    }

    public String l() {
        return this.f55631i;
    }

    public String m() {
        return this.f55629g;
    }

    public void n(String str) {
        this.f55630h = str;
    }

    public void o(String str) {
        this.f55631i = str;
    }

    public void p(String str) {
        this.f55629g = str;
    }

    public String toString() {
        return "SplashMessage{webUrl='" + this.f55629g + '\'' + ", deepLinkUrl='" + this.f55630h + '\'' + ", filePath='" + this.f55631i + '\'' + ", description='" + this.f55618a + '\'' + '}';
    }
}
