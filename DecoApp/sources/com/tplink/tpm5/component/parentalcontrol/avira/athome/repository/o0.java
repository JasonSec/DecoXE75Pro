package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.DpiAppBlockParams;
import ol.g;

public final /* synthetic */ class o0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75428a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75429b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DpiAppBlockParams f75430c;

    public /* synthetic */ o0(u0 u0Var, Context context, DpiAppBlockParams dpiAppBlockParams) {
        this.f75428a = u0Var;
        this.f75429b = context;
        this.f75430c = dpiAppBlockParams;
    }

    public final void accept(Object obj) {
        this.f75428a.K1(this.f75429b, this.f75430c, (Throwable) obj);
    }
}
