package com.tplink.tpm5.component.parentalcontrol.avira;

import ae.g;
import ae.o;
import android.content.Context;
import com.tplink.apps.data.parentalcontrols.athome.repository.f0;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import lb.u;

@ScopeMetadata("dagger.hilt.android.scopes.ViewModelScoped")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class a implements e<f0> {

    /* renamed from: a  reason: collision with root package name */
    private final sl.a<Context> f75321a;

    /* renamed from: b  reason: collision with root package name */
    private final sl.a<c> f75322b;

    /* renamed from: c  reason: collision with root package name */
    private final sl.a<g> f75323c;

    /* renamed from: d  reason: collision with root package name */
    private final sl.a<u> f75324d;

    /* renamed from: e  reason: collision with root package name */
    private final sl.a<o> f75325e;

    public a(sl.a<Context> aVar, sl.a<c> aVar2, sl.a<g> aVar3, sl.a<u> aVar4, sl.a<o> aVar5) {
        this.f75321a = aVar;
        this.f75322b = aVar2;
        this.f75323c = aVar3;
        this.f75324d = aVar4;
        this.f75325e = aVar5;
    }

    public static a a(sl.a<Context> aVar, sl.a<c> aVar2, sl.a<g> aVar3, sl.a<u> aVar4, sl.a<o> aVar5) {
        return new a(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static f0 c(Context context, c cVar, g gVar, u uVar, o oVar) {
        return (f0) j.f(ParentalControlModule.f75320a.a(context, cVar, gVar, uVar, oVar));
    }

    /* renamed from: b */
    public f0 get() {
        return c(this.f75321a.get(), this.f75322b.get(), this.f75323c.get(), this.f75324d.get(), this.f75325e.get());
    }
}
