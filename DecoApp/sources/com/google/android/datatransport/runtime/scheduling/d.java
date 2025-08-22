package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import java.util.concurrent.Executor;
import sl.a;

public final class d implements e<c> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Executor> f21233a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.backends.e> f21234b;

    /* renamed from: c  reason: collision with root package name */
    private final a<x> f21235c;

    /* renamed from: d  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.scheduling.persistence.d> f21236d;

    /* renamed from: e  reason: collision with root package name */
    private final a<t2.a> f21237e;

    public d(a<Executor> aVar, a<com.google.android.datatransport.runtime.backends.e> aVar2, a<x> aVar3, a<com.google.android.datatransport.runtime.scheduling.persistence.d> aVar4, a<t2.a> aVar5) {
        this.f21233a = aVar;
        this.f21234b = aVar2;
        this.f21235c = aVar3;
        this.f21236d = aVar4;
        this.f21237e = aVar5;
    }

    public static d a(a<Executor> aVar, a<com.google.android.datatransport.runtime.backends.e> aVar2, a<x> aVar3, a<com.google.android.datatransport.runtime.scheduling.persistence.d> aVar4, a<t2.a> aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, x xVar, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, t2.a aVar) {
        return new c(executor, eVar, xVar, dVar, aVar);
    }

    /* renamed from: b */
    public c get() {
        return c(this.f21233a.get(), this.f21234b.get(), this.f21235c.get(), this.f21236d.get(), this.f21237e.get());
    }
}
