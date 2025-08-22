package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.dagger.internal.k;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import sl.a;

public final class i implements e<x> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Context> f21239a;

    /* renamed from: b  reason: collision with root package name */
    private final a<d> f21240b;

    /* renamed from: c  reason: collision with root package name */
    private final a<SchedulerConfig> f21241c;

    /* renamed from: d  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21242d;

    public i(a<Context> aVar, a<d> aVar2, a<SchedulerConfig> aVar3, a<com.google.android.datatransport.runtime.time.a> aVar4) {
        this.f21239a = aVar;
        this.f21240b = aVar2;
        this.f21241c = aVar3;
        this.f21242d = aVar4;
    }

    public static i a(a<Context> aVar, a<d> aVar2, a<SchedulerConfig> aVar3, a<com.google.android.datatransport.runtime.time.a> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static x c(Context context, d dVar, SchedulerConfig schedulerConfig, com.google.android.datatransport.runtime.time.a aVar) {
        return (x) k.c(h.b(context, dVar, schedulerConfig, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* renamed from: b */
    public x get() {
        return c(this.f21239a.get(), this.f21240b.get(), this.f21241c.get(), this.f21242d.get());
    }
}
