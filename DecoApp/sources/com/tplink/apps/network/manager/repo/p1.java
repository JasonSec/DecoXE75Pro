package com.tplink.apps.network.manager.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class p1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1 f44502a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n1 f44503b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f44504c;

    public /* synthetic */ p1(r1 r1Var, n1 n1Var, String str) {
        this.f44502a = r1Var;
        this.f44503b = n1Var;
        this.f44504c = str;
    }

    public final Object call() {
        return r1.g(this.f44502a, this.f44503b, this.f44504c);
    }
}
