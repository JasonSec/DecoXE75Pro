package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;

final class b extends BackendResponse {

    /* renamed from: a  reason: collision with root package name */
    private final BackendResponse.Status f21096a;

    /* renamed from: b  reason: collision with root package name */
    private final long f21097b;

    b(BackendResponse.Status status, long j10) {
        if (status != null) {
            this.f21096a = status;
            this.f21097b = j10;
            return;
        }
        throw new NullPointerException("Null status");
    }

    public long b() {
        return this.f21097b;
    }

    public BackendResponse.Status c() {
        return this.f21096a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f21096a.equals(backendResponse.c()) && this.f21097b == backendResponse.b();
    }

    public int hashCode() {
        long j10 = this.f21097b;
        return ((this.f21096a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f21096a + ", nextRequestWaitMillis=" + this.f21097b + "}";
    }
}
