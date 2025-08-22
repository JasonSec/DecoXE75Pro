package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

final class d extends SchedulerConfig.b {

    /* renamed from: a  reason: collision with root package name */
    private final long f21261a;

    /* renamed from: b  reason: collision with root package name */
    private final long f21262b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<SchedulerConfig.Flag> f21263c;

    static final class b extends SchedulerConfig.b.a {

        /* renamed from: a  reason: collision with root package name */
        private Long f21264a;

        /* renamed from: b  reason: collision with root package name */
        private Long f21265b;

        /* renamed from: c  reason: collision with root package name */
        private Set<SchedulerConfig.Flag> f21266c;

        b() {
        }

        public SchedulerConfig.b a() {
            String str = "";
            if (this.f21264a == null) {
                str = str + " delta";
            }
            if (this.f21265b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f21266c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new d(this.f21264a.longValue(), this.f21265b.longValue(), this.f21266c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public SchedulerConfig.b.a b(long j10) {
            this.f21264a = Long.valueOf(j10);
            return this;
        }

        public SchedulerConfig.b.a c(Set<SchedulerConfig.Flag> set) {
            if (set != null) {
                this.f21266c = set;
                return this;
            }
            throw new NullPointerException("Null flags");
        }

        public SchedulerConfig.b.a d(long j10) {
            this.f21265b = Long.valueOf(j10);
            return this;
        }
    }

    private d(long j10, long j11, Set<SchedulerConfig.Flag> set) {
        this.f21261a = j10;
        this.f21262b = j11;
        this.f21263c = set;
    }

    /* access modifiers changed from: package-private */
    public long b() {
        return this.f21261a;
    }

    /* access modifiers changed from: package-private */
    public Set<SchedulerConfig.Flag> c() {
        return this.f21263c;
    }

    /* access modifiers changed from: package-private */
    public long d() {
        return this.f21262b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.b)) {
            return false;
        }
        SchedulerConfig.b bVar = (SchedulerConfig.b) obj;
        return this.f21261a == bVar.b() && this.f21262b == bVar.d() && this.f21263c.equals(bVar.c());
    }

    public int hashCode() {
        long j10 = this.f21261a;
        long j11 = this.f21262b;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f21263c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f21261a + ", maxAllowedDelay=" + this.f21262b + ", flags=" + this.f21263c + "}";
    }
}
