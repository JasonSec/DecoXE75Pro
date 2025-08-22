package com.tplink.apps.feature.security.norton.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.security.norton.repository.b;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class f implements e<MacAddressLookupViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39987a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f39988b;

    public f(a<m0> aVar, a<b> aVar2) {
        this.f39987a = aVar;
        this.f39988b = aVar2;
    }

    public static f a(a<m0> aVar, a<b> aVar2) {
        return new f(aVar, aVar2);
    }

    public static MacAddressLookupViewModel c(m0 m0Var, b bVar) {
        return new MacAddressLookupViewModel(m0Var, bVar);
    }

    /* renamed from: b */
    public MacAddressLookupViewModel get() {
        return c(this.f39987a.get(), this.f39988b.get());
    }
}
