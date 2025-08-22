package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.scheduling.persistence.c;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import java.util.concurrent.Executor;
import sl.a;

public final class s implements e<r> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f21313a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.backends.e> f21314b;

    /* renamed from: c  reason: collision with root package name */
    private final a<d> f21315c;

    /* renamed from: d  reason: collision with root package name */
    private final a<x> f21316d;

    /* renamed from: e  reason: collision with root package name */
    private final a<Executor> f21317e;

    /* renamed from: f  reason: collision with root package name */
    private final a<t2.a> f21318f;

    /* renamed from: g  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21319g;

    /* renamed from: h  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21320h;

    /* renamed from: i  reason: collision with root package name */
    private final a<c> f21321i;

    public s(a<Context> aVar, a<com.google.android.datatransport.runtime.backends.e> aVar2, a<d> aVar3, a<x> aVar4, a<Executor> aVar5, a<t2.a> aVar6, a<com.google.android.datatransport.runtime.time.a> aVar7, a<com.google.android.datatransport.runtime.time.a> aVar8, a<c> aVar9) {
        this.f21313a = aVar;
        this.f21314b = aVar2;
        this.f21315c = aVar3;
        this.f21316d = aVar4;
        this.f21317e = aVar5;
        this.f21318f = aVar6;
        this.f21319g = aVar7;
        this.f21320h = aVar8;
        this.f21321i = aVar9;
    }

    public static s a(a<Context> aVar, a<com.google.android.datatransport.runtime.backends.e> aVar2, a<d> aVar3, a<x> aVar4, a<Executor> aVar5, a<t2.a> aVar6, a<com.google.android.datatransport.runtime.time.a> aVar7, a<com.google.android.datatransport.runtime.time.a> aVar8, a<c> aVar9) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static r c(Context context, com.google.android.datatransport.runtime.backends.e eVar, d dVar, x xVar, Executor executor, t2.a aVar, com.google.android.datatransport.runtime.time.a aVar2, com.google.android.datatransport.runtime.time.a aVar3, c cVar) {
        return new r(context, eVar, dVar, xVar, executor, aVar, aVar2, aVar3, cVar);
    }

    /* renamed from: b */
    public r get() {
        return c(this.f21313a.get(), this.f21314b.get(), this.f21315c.get(), this.f21316d.get(), this.f21317e.get(), this.f21318f.get(), this.f21319g.get(), this.f21320h.get(), this.f21321i.get());
    }
}
