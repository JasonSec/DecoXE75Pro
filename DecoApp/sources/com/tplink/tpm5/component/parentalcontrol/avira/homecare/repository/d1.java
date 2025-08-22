package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import ae.g;
import ae.o;
import android.content.Context;
import com.tplink.libtpnetwork.mesh.context.c;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import lb.u;
import sl.a;

@ScopeMetadata
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
public final class d1 implements e<TopoHomeCareParentControlRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f75560a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f75561b;

    /* renamed from: c  reason: collision with root package name */
    private final a<g> f75562c;

    /* renamed from: d  reason: collision with root package name */
    private final a<u> f75563d;

    /* renamed from: e  reason: collision with root package name */
    private final a<o> f75564e;

    public d1(a<Context> aVar, a<c> aVar2, a<g> aVar3, a<u> aVar4, a<o> aVar5) {
        this.f75560a = aVar;
        this.f75561b = aVar2;
        this.f75562c = aVar3;
        this.f75563d = aVar4;
        this.f75564e = aVar5;
    }

    public static d1 a(a<Context> aVar, a<c> aVar2, a<g> aVar3, a<u> aVar4, a<o> aVar5) {
        return new d1(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static TopoHomeCareParentControlRepository c(Context context, c cVar, g gVar, u uVar, o oVar) {
        return new TopoHomeCareParentControlRepository(context, cVar, gVar, uVar, oVar);
    }

    /* renamed from: b */
    public TopoHomeCareParentControlRepository get() {
        return c(this.f75560a.get(), this.f75561b.get(), this.f75562c.get(), this.f75563d.get(), this.f75564e.get());
    }
}
