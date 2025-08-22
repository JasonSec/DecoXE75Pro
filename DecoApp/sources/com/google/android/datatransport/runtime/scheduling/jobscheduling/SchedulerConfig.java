package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import androidx.annotation.RequiresApi;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.d;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@AutoValue
public abstract class SchedulerConfig {

    /* renamed from: a  reason: collision with root package name */
    private static final long f21243a = 86400000;

    /* renamed from: b  reason: collision with root package name */
    private static final long f21244b = 30000;

    /* renamed from: c  reason: collision with root package name */
    private static final long f21245c = 1000;

    /* renamed from: d  reason: collision with root package name */
    private static final long f21246d = 10000;

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private com.google.android.datatransport.runtime.time.a f21247a;

        /* renamed from: b  reason: collision with root package name */
        private Map<Priority, b> f21248b = new HashMap();

        public a a(Priority priority, b bVar) {
            this.f21248b.put(priority, bVar);
            return this;
        }

        public SchedulerConfig b() {
            if (this.f21247a == null) {
                throw new NullPointerException("missing required property: clock");
            } else if (this.f21248b.keySet().size() >= Priority.values().length) {
                Map<Priority, b> map = this.f21248b;
                this.f21248b = new HashMap();
                return SchedulerConfig.d(this.f21247a, map);
            } else {
                throw new IllegalStateException("Not all priorities have been configured");
            }
        }

        public a c(com.google.android.datatransport.runtime.time.a aVar) {
            this.f21247a = aVar;
            return this;
        }
    }

    @AutoValue
    public static abstract class b {

        @AutoValue.Builder
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j10);

            public abstract a c(Set<Flag> set);

            public abstract a d(long j10);
        }

        public static a a() {
            return new d.b().c(Collections.emptySet());
        }

        /* access modifiers changed from: package-private */
        public abstract long b();

        /* access modifiers changed from: package-private */
        public abstract Set<Flag> c();

        /* access modifiers changed from: package-private */
        public abstract long d();
    }

    private long a(int i10, long j10) {
        int i11 = i10 - 1;
        return (long) (Math.pow(3.0d, (double) i11) * ((double) j10) * Math.max(1.0d, Math.log(10000.0d) / Math.log((double) ((j10 > 1 ? j10 : 2) * ((long) i11)))));
    }

    public static a b() {
        return new a();
    }

    static SchedulerConfig d(com.google.android.datatransport.runtime.time.a aVar, Map<Priority, b> map) {
        return new c(aVar, map);
    }

    public static SchedulerConfig f(com.google.android.datatransport.runtime.time.a aVar) {
        return b().a(Priority.DEFAULT, b.a().b(30000).d(f21243a).a()).a(Priority.HIGHEST, b.a().b(1000).d(f21243a).a()).a(Priority.VERY_LOW, b.a().b(f21243a).d(f21243a).c(j(Flag.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static <T> Set<T> j(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    @RequiresApi(api = 21)
    private void k(JobInfo.Builder builder, Set<Flag> set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    @RequiresApi(api = 21)
    public JobInfo.Builder c(JobInfo.Builder builder, Priority priority, long j10, int i10) {
        builder.setMinimumLatency(h(priority, j10, i10));
        k(builder, i().get(priority).c());
        return builder;
    }

    /* access modifiers changed from: package-private */
    public abstract com.google.android.datatransport.runtime.time.a e();

    public Set<Flag> g(Priority priority) {
        return i().get(priority).c();
    }

    public long h(Priority priority, long j10, int i10) {
        long a10 = j10 - e().a();
        b bVar = i().get(priority);
        return Math.min(Math.max(a(i10, bVar.b()), a10), bVar.d());
    }

    /* access modifiers changed from: package-private */
    public abstract Map<Priority, b> i();
}
