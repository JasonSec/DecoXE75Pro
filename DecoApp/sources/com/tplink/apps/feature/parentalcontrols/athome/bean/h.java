package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.parentalcontrols.athome.model.n;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private String f36180a;

    /* renamed from: b  reason: collision with root package name */
    private n f36181b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f36182c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f36183d;

    public h() {
    }

    public h(n nVar, boolean z10, boolean z11) {
        this.f36181b = nVar;
        this.f36182c = z10;
        this.f36183d = z11;
    }

    public h(String str) {
        this.f36180a = str;
    }

    public String a() {
        return this.f36180a;
    }

    public n b() {
        return this.f36181b;
    }

    public boolean c() {
        return this.f36183d;
    }

    public boolean d() {
        return this.f36182c;
    }

    public boolean e() {
        return this.f36181b == null;
    }

    public void f(boolean z10) {
        this.f36183d = z10;
    }

    public void g(boolean z10) {
        this.f36182c = z10;
    }

    public void h(String str) {
        this.f36180a = str;
    }

    public void i(n nVar) {
        this.f36181b = nVar;
    }
}
