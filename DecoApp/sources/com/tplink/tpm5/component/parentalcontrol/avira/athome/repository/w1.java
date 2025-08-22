package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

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
public final class w1 implements e<TopoAtHomeRepository> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f75494a;

    /* renamed from: b  reason: collision with root package name */
    private final a<c> f75495b;

    /* renamed from: c  reason: collision with root package name */
    private final a<g> f75496c;

    /* renamed from: d  reason: collision with root package name */
    private final a<u> f75497d;

    /* renamed from: e  reason: collision with root package name */
    private final a<o> f75498e;

    public w1(a<Context> aVar, a<c> aVar2, a<g> aVar3, a<u> aVar4, a<o> aVar5) {
        this.f75494a = aVar;
        this.f75495b = aVar2;
        this.f75496c = aVar3;
        this.f75497d = aVar4;
        this.f75498e = aVar5;
    }

    public static w1 a(a<Context> aVar, a<c> aVar2, a<g> aVar3, a<u> aVar4, a<o> aVar5) {
        return new w1(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static TopoAtHomeRepository c(Context context, c cVar, g gVar, u uVar, o oVar) {
        return new TopoAtHomeRepository(context, cVar, gVar, uVar, oVar);
    }

    /* renamed from: b */
    public TopoAtHomeRepository get() {
        return c(this.f75494a.get(), this.f75495b.get(), this.f75496c.get(), this.f75497d.get(), this.f75498e.get());
    }
}
