package com.google.android.datatransport.runtime;

import com.google.android.datatransport.c;
import com.google.android.datatransport.d;
import com.google.android.datatransport.f;
import com.google.android.datatransport.g;
import com.google.android.datatransport.i;

final class u<T> implements g<T> {

    /* renamed from: a  reason: collision with root package name */
    private final r f21437a;

    /* renamed from: b  reason: collision with root package name */
    private final String f21438b;

    /* renamed from: c  reason: collision with root package name */
    private final c f21439c;

    /* renamed from: d  reason: collision with root package name */
    private final f<T, byte[]> f21440d;

    /* renamed from: e  reason: collision with root package name */
    private final v f21441e;

    u(r rVar, String str, c cVar, f<T, byte[]> fVar, v vVar) {
        this.f21437a = rVar;
        this.f21438b = str;
        this.f21439c = cVar;
        this.f21440d = fVar;
        this.f21441e = vVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(Exception exc) {
    }

    public void a(d<T> dVar, i iVar) {
        this.f21441e.a(q.a().f(this.f21437a).c(dVar).g(this.f21438b).e(this.f21440d).b(this.f21439c).a(), iVar);
    }

    public void b(d<T> dVar) {
        a(dVar, new t());
    }

    /* access modifiers changed from: package-private */
    public r d() {
        return this.f21437a;
    }
}
