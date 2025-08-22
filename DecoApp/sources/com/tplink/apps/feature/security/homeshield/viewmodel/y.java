package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.data.security.homeshield.repository.n0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class y implements e<AntivirusScanScaffoldViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39602a;

    /* renamed from: b  reason: collision with root package name */
    private final a<l0> f39603b;

    /* renamed from: c  reason: collision with root package name */
    private final a<q4.a> f39604c;

    /* renamed from: d  reason: collision with root package name */
    private final a<n0> f39605d;

    public y(a<m0> aVar, a<l0> aVar2, a<q4.a> aVar3, a<n0> aVar4) {
        this.f39602a = aVar;
        this.f39603b = aVar2;
        this.f39604c = aVar3;
        this.f39605d = aVar4;
    }

    public static y a(a<m0> aVar, a<l0> aVar2, a<q4.a> aVar3, a<n0> aVar4) {
        return new y(aVar, aVar2, aVar3, aVar4);
    }

    public static AntivirusScanScaffoldViewModel c(m0 m0Var, l0 l0Var, q4.a aVar, n0 n0Var) {
        return new AntivirusScanScaffoldViewModel(m0Var, l0Var, aVar, n0Var);
    }

    /* renamed from: b */
    public AntivirusScanScaffoldViewModel get() {
        return c(this.f39602a.get(), this.f39603b.get(), this.f39604c.get(), this.f39605d.get());
    }
}
