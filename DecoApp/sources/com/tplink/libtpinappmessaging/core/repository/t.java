package com.tplink.libtpinappmessaging.core.repository;

import io.reactivex.b0;
import io.reactivex.c0;

public final /* synthetic */ class t implements c0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IAMRepository f55523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55524b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f55525c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f55526d;

    public /* synthetic */ t(IAMRepository iAMRepository, String str, String str2, int i10) {
        this.f55523a = iAMRepository;
        this.f55524b = str;
        this.f55525c = str2;
        this.f55526d = i10;
    }

    public final void subscribe(b0 b0Var) {
        this.f55523a.P4(this.f55524b, this.f55525c, this.f55526d, b0Var);
    }
}
