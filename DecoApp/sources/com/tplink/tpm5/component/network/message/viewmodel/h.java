package com.tplink.tpm5.component.network.message.viewmodel;

import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class h implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f74231a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f74232b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f74233c;

    public /* synthetic */ h(k kVar, boolean z10, String str) {
        this.f74231a = kVar;
        this.f74232b = z10;
        this.f74233c = str;
    }

    public final void accept(Object obj) {
        this.f74231a.k0(this.f74232b, this.f74233c, (b) obj);
    }
}
