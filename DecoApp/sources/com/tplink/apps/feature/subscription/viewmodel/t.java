package com.tplink.apps.feature.subscription.viewmodel;

import android.app.Application;
import androidx.lifecycle.m0;
import com.tplink.apps.data.subscription.repository.p;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class t implements e<BillingViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Application> f43166a;

    /* renamed from: b  reason: collision with root package name */
    private final a<m0> f43167b;

    /* renamed from: c  reason: collision with root package name */
    private final a<p> f43168c;

    public t(a<Application> aVar, a<m0> aVar2, a<p> aVar3) {
        this.f43166a = aVar;
        this.f43167b = aVar2;
        this.f43168c = aVar3;
    }

    public static t a(a<Application> aVar, a<m0> aVar2, a<p> aVar3) {
        return new t(aVar, aVar2, aVar3);
    }

    public static BillingViewModel c(Application application, m0 m0Var, p pVar) {
        return new BillingViewModel(application, m0Var, pVar);
    }

    /* renamed from: b */
    public BillingViewModel get() {
        return c(this.f43166a.get(), this.f43167b.get(), this.f43168c.get());
    }
}
