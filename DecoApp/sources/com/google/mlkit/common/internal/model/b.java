package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.internal.model.c;

final class b extends c.b {

    /* renamed from: a  reason: collision with root package name */
    private final long f26304a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26305b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f26306c;

    b(long j10, String str, boolean z10) {
        this.f26304a = j10;
        this.f26305b = str;
        this.f26306c = z10;
    }

    @KeepForSdk
    public String a() {
        return this.f26305b;
    }

    @KeepForSdk
    public long b() {
        return this.f26304a;
    }

    @KeepForSdk
    public boolean c() {
        return this.f26306c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c.b) {
            c.b bVar = (c.b) obj;
            return this.f26304a == bVar.b() && this.f26305b.equals(bVar.a()) && this.f26306c == bVar.c();
        }
    }

    public final int hashCode() {
        long j10 = this.f26304a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f26305b.hashCode()) * 1000003) ^ (true != this.f26306c ? 1237 : 1231);
    }

    public final String toString() {
        long j10 = this.f26304a;
        String str = this.f26305b;
        boolean z10 = this.f26306c;
        return "ModelLoggingInfo{size=" + j10 + ", hash=" + str + ", manifestModel=" + z10 + "}";
    }
}
