package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

final class c implements com.bumptech.glide.load.c {

    /* renamed from: c  reason: collision with root package name */
    private final com.bumptech.glide.load.c f18827c;

    /* renamed from: d  reason: collision with root package name */
    private final com.bumptech.glide.load.c f18828d;

    c(com.bumptech.glide.load.c cVar, com.bumptech.glide.load.c cVar2) {
        this.f18827c = cVar;
        this.f18828d = cVar2;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f18827c.b(messageDigest);
        this.f18828d.b(messageDigest);
    }

    /* access modifiers changed from: package-private */
    public com.bumptech.glide.load.c c() {
        return this.f18827c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f18827c.equals(cVar.f18827c) && this.f18828d.equals(cVar.f18828d);
    }

    public int hashCode() {
        return (this.f18827c.hashCode() * 31) + this.f18828d.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f18827c + ", signature=" + this.f18828d + '}';
    }
}
