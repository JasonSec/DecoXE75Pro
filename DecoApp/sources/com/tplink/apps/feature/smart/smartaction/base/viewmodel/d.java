package com.tplink.apps.feature.smart.smartaction.base.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class d implements e<SmartClientViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42575a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42576b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42577c;

    public d(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        this.f42575a = aVar;
        this.f42576b = aVar2;
        this.f42577c = aVar3;
    }

    public static d a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3) {
        return new d(aVar, aVar2, aVar3);
    }

    public static SmartClientViewModel c(m0 m0Var, k5.a aVar, b bVar) {
        return new SmartClientViewModel(m0Var, aVar, bVar);
    }

    /* renamed from: b */
    public SmartClientViewModel get() {
        return c(this.f42575a.get(), this.f42576b.get(), this.f42577c.get());
    }
}
