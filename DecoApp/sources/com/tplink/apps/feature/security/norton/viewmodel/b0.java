package com.tplink.apps.feature.security.norton.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.security.norton.repository.d;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class b0 implements e<PortCheckerViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39979a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d> f39980b;

    /* renamed from: c  reason: collision with root package name */
    private final a<q4.a> f39981c;

    public b0(a<m0> aVar, a<d> aVar2, a<q4.a> aVar3) {
        this.f39979a = aVar;
        this.f39980b = aVar2;
        this.f39981c = aVar3;
    }

    public static b0 a(a<m0> aVar, a<d> aVar2, a<q4.a> aVar3) {
        return new b0(aVar, aVar2, aVar3);
    }

    public static PortCheckerViewModel c(m0 m0Var, d dVar, q4.a aVar) {
        return new PortCheckerViewModel(m0Var, dVar, aVar);
    }

    /* renamed from: b */
    public PortCheckerViewModel get() {
        return c(this.f39979a.get(), this.f39980b.get(), this.f39981c.get());
    }
}
