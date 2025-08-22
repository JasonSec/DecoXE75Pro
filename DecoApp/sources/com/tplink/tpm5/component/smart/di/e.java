package com.tplink.tpm5.component.smart.di;

import ae.j;
import android.content.Context;
import com.tplink.apps.data.iot.onboarding.repository.d0;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class e implements dagger.internal.e<d0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f79121a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f79122b;

    /* renamed from: c  reason: collision with root package name */
    private final a<j> f79123c;

    public e(a<Context> aVar, a<c> aVar2, a<j> aVar3) {
        this.f79121a = aVar;
        this.f79122b = aVar2;
        this.f79123c = aVar3;
    }

    public static e a(a<Context> aVar, a<c> aVar2, a<j> aVar3) {
        return new e(aVar, aVar2, aVar3);
    }

    public static d0 c(Context context, c cVar, j jVar) {
        return (d0) dagger.internal.j.f(SmartModule.f79114a.d(context, cVar, jVar));
    }

    /* renamed from: b */
    public d0 get() {
        return c(this.f79121a.get(), this.f79122b.get(), this.f79123c.get());
    }
}
