package com.tplink.tpm5.component.more.sip.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f64890a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f64891b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f64892c;

    public /* synthetic */ a(e eVar, long j10, boolean z10) {
        this.f64890a = eVar;
        this.f64891b = j10;
        this.f64892c = z10;
    }

    public final Object call() {
        return this.f64890a.l(this.f64891b, this.f64892c);
    }
}
