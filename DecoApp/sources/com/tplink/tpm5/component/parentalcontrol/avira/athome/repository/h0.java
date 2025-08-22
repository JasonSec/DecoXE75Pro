package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.DpiAppBlockParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult;
import ol.g;

public final /* synthetic */ class h0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75393a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75394b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DpiAppBlockParams f75395c;

    public /* synthetic */ h0(u0 u0Var, Context context, DpiAppBlockParams dpiAppBlockParams) {
        this.f75393a = u0Var;
        this.f75394b = context;
        this.f75395c = dpiAppBlockParams;
    }

    public final void accept(Object obj) {
        this.f75393a.J1(this.f75394b, this.f75395c, (DpiAppBlockResult) obj);
    }
}
