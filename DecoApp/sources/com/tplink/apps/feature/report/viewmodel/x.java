package com.tplink.apps.feature.report.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.report.repository.k;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class x implements e<HomecareAviraReportViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f39029a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k> f39030b;

    /* renamed from: c  reason: collision with root package name */
    private final a<q4.a> f39031c;

    public x(a<m0> aVar, a<k> aVar2, a<q4.a> aVar3) {
        this.f39029a = aVar;
        this.f39030b = aVar2;
        this.f39031c = aVar3;
    }

    public static x a(a<m0> aVar, a<k> aVar2, a<q4.a> aVar3) {
        return new x(aVar, aVar2, aVar3);
    }

    public static HomecareAviraReportViewModel c(m0 m0Var, k kVar, q4.a aVar) {
        return new HomecareAviraReportViewModel(m0Var, kVar, aVar);
    }

    /* renamed from: b */
    public HomecareAviraReportViewModel get() {
        return c(this.f39029a.get(), this.f39030b.get(), this.f39031c.get());
    }
}
