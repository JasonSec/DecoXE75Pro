package com.tplink.tpm5.component.parentalcontrol.avira;

import ae.g;
import ae.o;
import android.content.Context;
import com.tplink.apps.data.parentalcontrols.athome.repository.g0;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import lb.u;
import sl.a;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class b implements e<g0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f75513a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f75514b;

    /* renamed from: c  reason: collision with root package name */
    private final a<g> f75515c;

    /* renamed from: d  reason: collision with root package name */
    private final a<u> f75516d;

    /* renamed from: e  reason: collision with root package name */
    private final a<o> f75517e;

    public b(a<Context> aVar, a<c> aVar2, a<g> aVar3, a<u> aVar4, a<o> aVar5) {
        this.f75513a = aVar;
        this.f75514b = aVar2;
        this.f75515c = aVar3;
        this.f75516d = aVar4;
        this.f75517e = aVar5;
    }

    public static b a(a<Context> aVar, a<c> aVar2, a<g> aVar3, a<u> aVar4, a<o> aVar5) {
        return new b(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static g0 c(Context context, c cVar, g gVar, u uVar, o oVar) {
        return (g0) j.f(ParentalControlModule.f75320a.b(context, cVar, gVar, uVar, oVar));
    }

    /* renamed from: b */
    public g0 get() {
        return c(this.f75513a.get(), this.f75514b.get(), this.f75515c.get(), this.f75516d.get(), this.f75517e.get());
    }
}
