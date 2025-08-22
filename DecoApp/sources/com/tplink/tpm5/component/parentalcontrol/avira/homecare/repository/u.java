package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareAppBlockResult;
import ol.o;

public final /* synthetic */ class u implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75635a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75636b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f75637c;

    public /* synthetic */ u(n0 n0Var, Context context, boolean z10) {
        this.f75635a = n0Var;
        this.f75636b = context;
        this.f75637c = z10;
    }

    public final Object apply(Object obj) {
        return this.f75635a.K1(this.f75636b, this.f75637c, (HomeCareAppBlockResult) obj);
    }
}
