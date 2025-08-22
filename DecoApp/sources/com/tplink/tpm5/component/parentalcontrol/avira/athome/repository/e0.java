package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.AppBlockParams;
import ol.g;

public final /* synthetic */ class e0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75378a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75379b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBlockParams f75380c;

    public /* synthetic */ e0(u0 u0Var, Context context, AppBlockParams appBlockParams) {
        this.f75378a = u0Var;
        this.f75379b = context;
        this.f75380c = appBlockParams;
    }

    public final void accept(Object obj) {
        this.f75378a.H1(this.f75379b, this.f75380c, (Throwable) obj);
    }
}
