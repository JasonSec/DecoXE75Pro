package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.a;
import java.util.Map;

final class c extends SchedulerConfig {

    /* renamed from: e  reason: collision with root package name */
    private final a f21259e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Priority, SchedulerConfig.b> f21260f;

    c(a aVar, Map<Priority, SchedulerConfig.b> map) {
        if (aVar != null) {
            this.f21259e = aVar;
            if (map != null) {
                this.f21260f = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    /* access modifiers changed from: package-private */
    public a e() {
        return this.f21259e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f21259e.equals(schedulerConfig.e()) && this.f21260f.equals(schedulerConfig.i());
    }

    public int hashCode() {
        return ((this.f21259e.hashCode() ^ 1000003) * 1000003) ^ this.f21260f.hashCode();
    }

    /* access modifiers changed from: package-private */
    public Map<Priority, SchedulerConfig.b> i() {
        return this.f21260f;
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f21259e + ", values=" + this.f21260f + "}";
    }
}
