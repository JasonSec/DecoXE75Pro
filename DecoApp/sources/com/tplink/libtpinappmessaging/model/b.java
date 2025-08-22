package com.tplink.libtpinappmessaging.model;

import java.util.List;

public class b extends f {

    /* renamed from: g  reason: collision with root package name */
    private String f55598g;

    /* renamed from: h  reason: collision with root package name */
    private List<String> f55599h;

    public b() {
        this.f55618a = "inner web's url";
    }

    public List<String> k() {
        return this.f55599h;
    }

    public String l() {
        return this.f55598g;
    }

    public void m(List<String> list) {
        this.f55599h = list;
    }

    public void n(String str) {
        this.f55598g = str;
    }

    public String toString() {
        return "DiscoverMessage{webUrl='" + this.f55598g + '\'' + ", description='" + this.f55618a + '\'' + '}';
    }
}
