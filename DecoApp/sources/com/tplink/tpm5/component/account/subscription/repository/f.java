package com.tplink.tpm5.component.account.subscription.repository;

import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class f implements e<TopoSubscriptionRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f59046a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f59047b;

    public f(a<Context> aVar, a<c> aVar2) {
        this.f59046a = aVar;
        this.f59047b = aVar2;
    }

    public static f a(a<Context> aVar, a<c> aVar2) {
        return new f(aVar, aVar2);
    }

    public static TopoSubscriptionRepository c(Context context, c cVar) {
        return new TopoSubscriptionRepository(context, cVar);
    }

    /* renamed from: b */
    public TopoSubscriptionRepository get() {
        return c(this.f59046a.get(), this.f59047b.get());
    }
}
