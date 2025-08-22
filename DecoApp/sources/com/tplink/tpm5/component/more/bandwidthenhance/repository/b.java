package com.tplink.tpm5.component.more.bandwidthenhance.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f61373a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f61374b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f61375c;

    public /* synthetic */ b(e eVar, long j10, boolean z10) {
        this.f61373a = eVar;
        this.f61374b = j10;
        this.f61375c = z10;
    }

    public final Object call() {
        return this.f61373a.l(this.f61374b, this.f61375c);
    }
}
