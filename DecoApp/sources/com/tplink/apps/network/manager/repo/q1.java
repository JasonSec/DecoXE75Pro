package com.tplink.apps.network.manager.repo;

import java.util.concurrent.Callable;

public final /* synthetic */ class q1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1 f44507a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n1 f44508b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f44509c;

    public /* synthetic */ q1(r1 r1Var, n1 n1Var, String str) {
        this.f44507a = r1Var;
        this.f44508b = n1Var;
        this.f44509c = str;
    }

    public final Object call() {
        return r1.f(this.f44507a, this.f44508b, this.f44509c);
    }
}
