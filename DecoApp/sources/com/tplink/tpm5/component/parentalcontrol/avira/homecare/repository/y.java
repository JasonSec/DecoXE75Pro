package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareAppBlockParams;
import ol.g;

public final /* synthetic */ class y implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75649b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HomeCareAppBlockParams f75650c;

    public /* synthetic */ y(n0 n0Var, Context context, HomeCareAppBlockParams homeCareAppBlockParams) {
        this.f75648a = n0Var;
        this.f75649b = context;
        this.f75650c = homeCareAppBlockParams;
    }

    public final void accept(Object obj) {
        this.f75648a.f1(this.f75649b, this.f75650c, (Throwable) obj);
    }
}
