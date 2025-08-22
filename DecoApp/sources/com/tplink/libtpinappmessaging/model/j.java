package com.tplink.libtpinappmessaging.model;

public class j extends f {

    /* renamed from: g  reason: collision with root package name */
    private String f55632g;

    public j() {
        this.f55618a = "inner web's url";
        this.f55622e = 100;
    }

    public String k() {
        return this.f55632g;
    }

    public void l(String str) {
        this.f55632g = str;
    }

    public String toString() {
        return "WebMessage{webUrl='" + this.f55632g + '\'' + ", description='" + this.f55618a + '\'' + '}';
    }
}
