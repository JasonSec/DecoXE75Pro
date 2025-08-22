package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.e;
import sl.a;

public final class o0 implements e<n0> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21388a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21389b;

    /* renamed from: c  reason: collision with root package name */
    private final a<e> f21390c;

    /* renamed from: d  reason: collision with root package name */
    private final a<u0> f21391d;

    /* renamed from: e  reason: collision with root package name */
    private final a<String> f21392e;

    public o0(a<com.google.android.datatransport.runtime.time.a> aVar, a<com.google.android.datatransport.runtime.time.a> aVar2, a<e> aVar3, a<u0> aVar4, a<String> aVar5) {
        this.f21388a = aVar;
        this.f21389b = aVar2;
        this.f21390c = aVar3;
        this.f21391d = aVar4;
        this.f21392e = aVar5;
    }

    public static o0 a(a<com.google.android.datatransport.runtime.time.a> aVar, a<com.google.android.datatransport.runtime.time.a> aVar2, a<e> aVar3, a<u0> aVar4, a<String> aVar5) {
        return new o0(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static n0 c(com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, Object obj, Object obj2, a<String> aVar3) {
        return new n0(aVar, aVar2, (e) obj, (u0) obj2, aVar3);
    }

    /* renamed from: b */
    public n0 get() {
        return c(this.f21388a.get(), this.f21389b.get(), this.f21390c.get(), this.f21391d.get(), this.f21392e);
    }
}
