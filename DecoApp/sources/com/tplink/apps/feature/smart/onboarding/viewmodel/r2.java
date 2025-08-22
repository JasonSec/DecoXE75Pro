package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.f;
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
public final class r2 implements e<IoTDeviceTssAddViewModel> {

    /* renamed from: a  reason: collision with root package name */
    private final a<m0> f42193a;

    /* renamed from: b  reason: collision with root package name */
    private final a<k5.a> f42194b;

    /* renamed from: c  reason: collision with root package name */
    private final a<b> f42195c;

    /* renamed from: d  reason: collision with root package name */
    private final a<h> f42196d;

    /* renamed from: e  reason: collision with root package name */
    private final a<c> f42197e;

    /* renamed from: f  reason: collision with root package name */
    private final a<f> f42198f;

    public r2(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<h> aVar4, a<c> aVar5, a<f> aVar6) {
        this.f42193a = aVar;
        this.f42194b = aVar2;
        this.f42195c = aVar3;
        this.f42196d = aVar4;
        this.f42197e = aVar5;
        this.f42198f = aVar6;
    }

    public static r2 a(a<m0> aVar, a<k5.a> aVar2, a<b> aVar3, a<h> aVar4, a<c> aVar5, a<f> aVar6) {
        return new r2(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static IoTDeviceTssAddViewModel c(m0 m0Var, k5.a aVar, b bVar, h hVar, c cVar, f fVar) {
        return new IoTDeviceTssAddViewModel(m0Var, aVar, bVar, hVar, cVar, fVar);
    }

    /* renamed from: b */
    public IoTDeviceTssAddViewModel get() {
        return c(this.f42193a.get(), this.f42194b.get(), this.f42195c.get(), this.f42196d.get(), this.f42197e.get(), this.f42198f.get());
    }
}
