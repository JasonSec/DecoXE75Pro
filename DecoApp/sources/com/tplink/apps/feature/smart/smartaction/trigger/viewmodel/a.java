package com.tplink.apps.feature.smart.smartaction.trigger.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<SmartTriggerViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f42934a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<b> f42935b;

    /* renamed from: c  reason: collision with root package name */
    private final sl.a<k5.a> f42936c;

    /* renamed from: d  reason: collision with root package name */
    private final sl.a<p6.a> f42937d;

    public a(sl.a<m0> aVar, sl.a<b> aVar2, sl.a<k5.a> aVar3, sl.a<p6.a> aVar4) {
        this.f42934a = aVar;
        this.f42935b = aVar2;
        this.f42936c = aVar3;
        this.f42937d = aVar4;
    }

    public static a a(sl.a<m0> aVar, sl.a<b> aVar2, sl.a<k5.a> aVar3, sl.a<p6.a> aVar4) {
        return new a(aVar, aVar2, aVar3, aVar4);
    }

    public static SmartTriggerViewModel c(m0 m0Var, b bVar, k5.a aVar, p6.a aVar2) {
        return new SmartTriggerViewModel(m0Var, bVar, aVar, aVar2);
    }

    /* renamed from: b */
    public SmartTriggerViewModel get() {
        return c(this.f42934a.get(), this.f42935b.get(), this.f42936c.get(), this.f42937d.get());
    }
}
