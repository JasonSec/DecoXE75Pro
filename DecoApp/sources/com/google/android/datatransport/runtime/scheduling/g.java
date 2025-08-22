package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.dagger.internal.k;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import sl.a;

public final class g implements e<SchedulerConfig> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21238a;

    public g(a<com.google.android.datatransport.runtime.time.a> aVar) {
        this.f21238a = aVar;
    }

    public static SchedulerConfig a(com.google.android.datatransport.runtime.time.a aVar) {
        return (SchedulerConfig) k.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(a<com.google.android.datatransport.runtime.time.a> aVar) {
        return new g(aVar);
    }

    /* renamed from: c */
    public SchedulerConfig get() {
        return a(this.f21238a.get());
    }
}
