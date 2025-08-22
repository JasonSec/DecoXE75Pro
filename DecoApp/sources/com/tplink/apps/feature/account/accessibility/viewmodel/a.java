package com.tplink.apps.feature.account.accessibility.viewmodel;

import androidx.lifecycle.m0;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<AccessibilitySettingsViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f29855a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<d4.a> f29856b;

    public a(sl.a<m0> aVar, sl.a<d4.a> aVar2) {
        this.f29855a = aVar;
        this.f29856b = aVar2;
    }

    public static a a(sl.a<m0> aVar, sl.a<d4.a> aVar2) {
        return new a(aVar, aVar2);
    }

    public static AccessibilitySettingsViewModel c(m0 m0Var, d4.a aVar) {
        return new AccessibilitySettingsViewModel(m0Var, aVar);
    }

    /* renamed from: b */
    public AccessibilitySettingsViewModel get() {
        return c(this.f29855a.get(), this.f29856b.get());
    }
}
