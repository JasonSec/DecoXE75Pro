package com.google.android.datatransport.cct.internal;

final class h extends m {

    /* renamed from: b  reason: collision with root package name */
    private final long f21051b;

    h(long j10) {
        this.f21051b = j10;
    }

    public long c() {
        return this.f21051b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return this.f21051b == ((m) obj).c();
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f21051b;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f21051b + "}";
    }
}
