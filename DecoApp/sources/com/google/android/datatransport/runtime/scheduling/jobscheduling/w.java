package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import java.util.concurrent.Executor;
import sl.a;

public final class w implements e<v> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Executor> f21328a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d> f21329b;

    /* renamed from: c  reason: collision with root package name */
    private final a<x> f21330c;

    /* renamed from: d  reason: collision with root package name */
    private final a<t2.a> f21331d;

    public w(a<Executor> aVar, a<d> aVar2, a<x> aVar3, a<t2.a> aVar4) {
        this.f21328a = aVar;
        this.f21329b = aVar2;
        this.f21330c = aVar3;
        this.f21331d = aVar4;
    }

    public static w a(a<Executor> aVar, a<d> aVar2, a<x> aVar3, a<t2.a> aVar4) {
        return new w(aVar, aVar2, aVar3, aVar4);
    }

    public static v c(Executor executor, d dVar, x xVar, t2.a aVar) {
        return new v(executor, dVar, xVar, aVar);
    }

    /* renamed from: b */
    public v get() {
        return c(this.f21328a.get(), this.f21329b.get(), this.f21330c.get(), this.f21331d.get());
    }
}
