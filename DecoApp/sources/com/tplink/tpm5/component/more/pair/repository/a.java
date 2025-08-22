package com.tplink.tpm5.component.more.pair.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f64112b;

    public /* synthetic */ a(e eVar, boolean z10) {
        this.f64111a = eVar;
        this.f64112b = z10;
    }

    public final Object call() {
        return this.f64111a.m(this.f64112b);
    }
}
