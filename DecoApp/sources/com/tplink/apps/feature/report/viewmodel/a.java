package com.tplink.apps.feature.report.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.report.repository.k;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class a implements e<HomecareAviraReportSettingViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<m0> f39006a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<k> f39007b;

    public a(sl.a<m0> aVar, sl.a<k> aVar2) {
        this.f39006a = aVar;
        this.f39007b = aVar2;
    }

    public static a a(sl.a<m0> aVar, sl.a<k> aVar2) {
        return new a(aVar, aVar2);
    }

    public static HomecareAviraReportSettingViewModel c(m0 m0Var, k kVar) {
        return new HomecareAviraReportSettingViewModel(m0Var, kVar);
    }

    /* renamed from: b */
    public HomecareAviraReportSettingViewModel get() {
        return c(this.f39006a.get(), this.f39007b.get());
    }
}
