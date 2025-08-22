package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.AppBlockParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AppBlockResult;
import ol.g;

public final /* synthetic */ class d0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75372a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f75373b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBlockParams f75374c;

    public /* synthetic */ d0(u0 u0Var, Context context, AppBlockParams appBlockParams) {
        this.f75372a = u0Var;
        this.f75373b = context;
        this.f75374c = appBlockParams;
    }

    public final void accept(Object obj) {
        this.f75372a.G1(this.f75373b, this.f75374c, (AppBlockResult) obj);
    }
}
