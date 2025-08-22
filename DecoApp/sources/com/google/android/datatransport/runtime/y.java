package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.r;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.v;
import sl.a;

public final class y implements e<w> {

    /* renamed from: a  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21447a;

    /* renamed from: b  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.time.a> f21448b;

    /* renamed from: c  reason: collision with root package name */
    private final a<com.google.android.datatransport.runtime.scheduling.e> f21449c;

    /* renamed from: d  reason: collision with root package name */
    private final a<r> f21450d;

    /* renamed from: e  reason: collision with root package name */
    private final a<v> f21451e;

    public y(a<com.google.android.datatransport.runtime.time.a> aVar, a<com.google.android.datatransport.runtime.time.a> aVar2, a<com.google.android.datatransport.runtime.scheduling.e> aVar3, a<r> aVar4, a<v> aVar5) {
        this.f21447a = aVar;
        this.f21448b = aVar2;
        this.f21449c = aVar3;
        this.f21450d = aVar4;
        this.f21451e = aVar5;
    }

    public static y a(a<com.google.android.datatransport.runtime.time.a> aVar, a<com.google.android.datatransport.runtime.time.a> aVar2, a<com.google.android.datatransport.runtime.scheduling.e> aVar3, a<r> aVar4, a<v> aVar5) {
        return new y(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static w c(com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, com.google.android.datatransport.runtime.scheduling.e eVar, r rVar, v vVar) {
        return new w(aVar, aVar2, eVar, rVar, vVar);
    }

    /* renamed from: b */
    public w get() {
        return c(this.f21447a.get(), this.f21448b.get(), this.f21449c.get(), this.f21450d.get(), this.f21451e.get());
    }
}
