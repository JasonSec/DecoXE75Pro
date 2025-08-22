package com.tplink.apps.network.kasa.base.threadpools;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private c f44213a;

    /* renamed from: b  reason: collision with root package name */
    private List<c> f44214b;

    public void a(String str, ExecutorService executorService) {
        if (this.f44214b == null) {
            this.f44214b = new ArrayList();
        }
        c cVar = new c(str, executorService);
        this.f44214b.add(cVar);
        if (this.f44213a == null) {
            this.f44213a = new c();
        }
        this.f44213a.k(cVar.a());
        this.f44213a.l(cVar.c());
        this.f44213a.m(cVar.i());
    }

    public List<c> b() {
        return this.f44214b;
    }

    public c c() {
        return this.f44213a;
    }

    /* access modifiers changed from: package-private */
    public void d(List<c> list) {
        this.f44214b = list;
    }

    /* access modifiers changed from: package-private */
    public void e(c cVar) {
        this.f44213a = cVar;
    }
}
