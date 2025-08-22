package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;

final class b extends k {

    /* renamed from: a  reason: collision with root package name */
    private final long f21342a;

    /* renamed from: b  reason: collision with root package name */
    private final r f21343b;

    /* renamed from: c  reason: collision with root package name */
    private final j f21344c;

    b(long j10, r rVar, j jVar) {
        this.f21342a = j10;
        if (rVar != null) {
            this.f21343b = rVar;
            if (jVar != null) {
                this.f21344c = jVar;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    public j b() {
        return this.f21344c;
    }

    public long c() {
        return this.f21342a;
    }

    public r d() {
        return this.f21343b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f21342a == kVar.c() && this.f21343b.equals(kVar.d()) && this.f21344c.equals(kVar.b());
    }

    public int hashCode() {
        long j10 = this.f21342a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f21343b.hashCode()) * 1000003) ^ this.f21344c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f21342a + ", transportContext=" + this.f21343b + ", event=" + this.f21344c + "}";
    }
}
