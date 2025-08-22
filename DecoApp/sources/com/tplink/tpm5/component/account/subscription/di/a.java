package com.tplink.tpm5.component.account.subscription.di;

import android.content.Context;
import com.tplink.apps.data.subscription.repository.p;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class a implements e<p> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Context> f59032a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f59033b;

    public a(sl.a<Context> aVar, sl.a<c> aVar2) {
        this.f59032a = aVar;
        this.f59033b = aVar2;
    }

    public static a a(sl.a<Context> aVar, sl.a<c> aVar2) {
        return new a(aVar, aVar2);
    }

    public static p c(Context context, c cVar) {
        return (p) j.f(SubscriptionModule.f59031a.a(context, cVar));
    }

    /* renamed from: b */
    public p get() {
        return c(this.f59032a.get(), this.f59033b.get());
    }
}
