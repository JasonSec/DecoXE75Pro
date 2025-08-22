package com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel;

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
public final class p implements e<SmartShortcutViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42823a;

    /* renamed from: b  reason: collision with root package name */
    private final a<b> f42824b;

    /* renamed from: c  reason: collision with root package name */
    private final a<k5.b> f42825c;

    public p(a<m0> aVar, a<b> aVar2, a<k5.b> aVar3) {
        this.f42823a = aVar;
        this.f42824b = aVar2;
        this.f42825c = aVar3;
    }

    public static p a(a<m0> aVar, a<b> aVar2, a<k5.b> aVar3) {
        return new p(aVar, aVar2, aVar3);
    }

    public static SmartShortcutViewModel c(m0 m0Var, b bVar, k5.b bVar2) {
        return new SmartShortcutViewModel(m0Var, bVar, bVar2);
    }

    /* renamed from: b */
    public SmartShortcutViewModel get() {
        return c(this.f42823a.get(), this.f42824b.get(), this.f42825c.get());
    }
}
