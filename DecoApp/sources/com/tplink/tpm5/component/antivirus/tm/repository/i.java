package com.tplink.tpm5.component.antivirus.tm.repository;

import android.content.Context;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import ol.g;

public final /* synthetic */ class i implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f59925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f59926b;

    public /* synthetic */ i(w wVar, Context context) {
        this.f59925a = wVar;
        this.f59926b = context;
    }

    public final void accept(Object obj) {
        this.f59925a.q0(this.f59926b, (CategoryOrRuleListResult) obj);
    }
}
