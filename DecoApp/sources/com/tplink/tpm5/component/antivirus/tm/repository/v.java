package com.tplink.tpm5.component.antivirus.tm.repository;

import android.content.Context;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import ol.g;

public final /* synthetic */ class v implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f59944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f59945b;

    public /* synthetic */ v(w wVar, Context context) {
        this.f59944a = wVar;
        this.f59945b = context;
    }

    public final void accept(Object obj) {
        this.f59944a.m0(this.f59945b, (CategoryOrRuleListResult) obj);
    }
}
