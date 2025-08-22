package com.tplink.tpm5.component.more.smartdhcp.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64924a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f64925b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f64926c;

    public /* synthetic */ b(e eVar, long j10, boolean z10) {
        this.f64924a = eVar;
        this.f64925b = j10;
        this.f64926c = z10;
    }

    public final Object call() {
        return this.f64924a.l(this.f64925b, this.f64926c);
    }
}
