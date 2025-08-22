package com.tplink.tpm5.component.more.roaming.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64601a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Boolean f64602b;

    public /* synthetic */ a(e eVar, Boolean bool) {
        this.f64601a = eVar;
        this.f64602b = bool;
    }

    public final Object call() {
        return this.f64601a.m(this.f64602b);
    }
}
