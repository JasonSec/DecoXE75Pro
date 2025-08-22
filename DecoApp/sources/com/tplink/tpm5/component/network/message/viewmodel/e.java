package com.tplink.tpm5.component.network.message.viewmodel;

import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74223a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74224b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f74225c;

    public /* synthetic */ e(k kVar, String str, boolean z10) {
        this.f74223a = kVar;
        this.f74224b = str;
        this.f74225c = z10;
    }

    public final void accept(Object obj) {
        this.f74223a.n0(this.f74224b, this.f74225c, (b) obj);
    }
}
