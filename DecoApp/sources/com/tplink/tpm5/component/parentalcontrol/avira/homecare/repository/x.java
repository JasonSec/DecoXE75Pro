package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareAppBlockParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareAppBlockResult;
import ol.g;

public final /* synthetic */ class x implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f75644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75645b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HomeCareAppBlockParams f75646c;

    public /* synthetic */ x(n0 n0Var, Context context, HomeCareAppBlockParams homeCareAppBlockParams) {
        this.f75644a = n0Var;
        this.f75645b = context;
        this.f75646c = homeCareAppBlockParams;
    }

    public final void accept(Object obj) {
        this.f75644a.e1(this.f75645b, this.f75646c, (HomeCareAppBlockResult) obj);
    }
}
