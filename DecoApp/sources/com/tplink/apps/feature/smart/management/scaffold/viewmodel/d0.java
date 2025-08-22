package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import p6.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d0 implements e<SmartShortcutMainViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f40676a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f40677b;

    /* renamed from: c  reason: collision with root package name */
    private final a<k5.a> f40678c;

    /* renamed from: d  reason: collision with root package name */
    private final a<k5.b> f40679d;

    public d0(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<k5.b> aVar4) {
        this.f40676a = aVar;
        this.f40677b = aVar2;
        this.f40678c = aVar3;
        this.f40679d = aVar4;
    }

    public static d0 a(a<m0> aVar, a<b> aVar2, a<k5.a> aVar3, a<k5.b> aVar4) {
        return new d0(aVar, aVar2, aVar3, aVar4);
    }

    public static SmartShortcutMainViewModel c(m0 m0Var, b bVar, k5.a aVar, k5.b bVar2) {
        return new SmartShortcutMainViewModel(m0Var, bVar, aVar, bVar2);
    }

    /* renamed from: b */
    public SmartShortcutMainViewModel get() {
        return c(this.f40676a.get(), this.f40677b.get(), this.f40678c.get(), this.f40679d.get());
    }
}
