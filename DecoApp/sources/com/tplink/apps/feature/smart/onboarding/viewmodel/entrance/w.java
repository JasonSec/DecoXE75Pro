package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.h;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import k5.b;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class w implements e<IoTTPLinkDeviceCategoryViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42076a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42077b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42078c;

    /* renamed from: d  reason: collision with root package name */
    private final a<h> f42079d;

    /* renamed from: e  reason: collision with root package name */
    private final a<c> f42080e;

    public w(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<h> aVar4, a<c> aVar5) {
        this.f42076a = aVar;
        this.f42077b = aVar2;
        this.f42078c = aVar3;
        this.f42079d = aVar4;
        this.f42080e = aVar5;
    }

    public static w a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<h> aVar4, a<c> aVar5) {
        return new w(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static IoTTPLinkDeviceCategoryViewModel c(m0 m0Var, k5.a aVar, b bVar, h hVar, c cVar) {
        return new IoTTPLinkDeviceCategoryViewModel(m0Var, aVar, bVar, hVar, cVar);
    }

    /* renamed from: b */
    public IoTTPLinkDeviceCategoryViewModel get() {
        return c(this.f42076a.get(), this.f42077b.get(), this.f42078c.get(), this.f42079d.get(), this.f42080e.get());
    }
}
