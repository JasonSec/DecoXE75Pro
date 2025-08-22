package com.tplink.apps.feature.lan.ip.dhcp.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class h implements e<DHCPServerViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f32014a;

    /* renamed from: b  reason: collision with root package name */
    private final a<p5.a> f32015b;

    public h(a<m0> aVar, a<p5.a> aVar2) {
        this.f32014a = aVar;
        this.f32015b = aVar2;
    }

    public static h a(a<m0> aVar, a<p5.a> aVar2) {
        return new h(aVar, aVar2);
    }

    public static DHCPServerViewModel c(m0 m0Var, p5.a aVar) {
        return new DHCPServerViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public DHCPServerViewModel get() {
        return c(this.f32014a.get(), this.f32015b.get());
    }
}
