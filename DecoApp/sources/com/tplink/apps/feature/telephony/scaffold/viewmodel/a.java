package com.tplink.apps.feature.telephony.scaffold.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<TelephonyViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f43183a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<t6.a> f43184b;

    public a(sl.a<m0> aVar, sl.a<t6.a> aVar2) {
        this.f43183a = aVar;
        this.f43184b = aVar2;
    }

    public static a a(sl.a<m0> aVar, sl.a<t6.a> aVar2) {
        return new a(aVar, aVar2);
    }

    public static TelephonyViewModel c(m0 m0Var, t6.a aVar) {
        return new TelephonyViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public TelephonyViewModel get() {
        return c(this.f43183a.get(), this.f43184b.get());
    }
}
