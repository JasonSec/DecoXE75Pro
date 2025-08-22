package com.tplink.libtpinappmessaging.core.repository;

import io.reactivex.b0;
import io.reactivex.c0;

public final /* synthetic */ class t0 implements c0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55527a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55528b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f55529c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f55530d;

    public /* synthetic */ t0(IAMRepository iAMRepository, String str, String str2, boolean z10) {
        this.f55527a = iAMRepository;
        this.f55528b = str;
        this.f55529c = str2;
        this.f55530d = z10;
    }

    public final void subscribe(b0 b0Var) {
        this.f55527a.U4(this.f55528b, this.f55529c, this.f55530d, b0Var);
    }
}
