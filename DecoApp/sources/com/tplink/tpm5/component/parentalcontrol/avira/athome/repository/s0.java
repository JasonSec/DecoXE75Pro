package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult;
import ol.o;

public final /* synthetic */ class s0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75453a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75454b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f75455c;

    public /* synthetic */ s0(u0 u0Var, Context context, boolean z10) {
        this.f75453a = u0Var;
        this.f75454b = context;
        this.f75455c = z10;
    }

    public final Object apply(Object obj) {
        return this.f75453a.u2(this.f75454b, this.f75455c, (DpiAppBlockResult) obj);
    }
}
