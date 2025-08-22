package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AppBlockResult;
import ol.o;

public final /* synthetic */ class y implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75506a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75507b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f75508c;

    public /* synthetic */ y(u0 u0Var, Context context, boolean z10) {
        this.f75506a = u0Var;
        this.f75507b = context;
        this.f75508c = z10;
    }

    public final Object apply(Object obj) {
        return this.f75506a.r2(this.f75507b, this.f75508c, (AppBlockResult) obj);
    }
}
