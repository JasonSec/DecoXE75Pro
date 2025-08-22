package com.android.billingclient.api;

import java.util.concurrent.Callable;

final class l2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f18290a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ m f18291b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ f f18292c;

    l2(f fVar, String str, m mVar) {
        this.f18292c = fVar;
        this.f18290a = str;
        this.f18291b = mVar;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        c0 U = f.U(this.f18292c, this.f18290a);
        this.f18291b.e(U.a(), U.b());
        return null;
    }
}
