package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import t2.a;

public class v {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f21324a;

    /* renamed from: b  reason: collision with root package name */
    private final d f21325b;

    /* renamed from: c  reason: collision with root package name */
    private final x f21326c;

    /* renamed from: d  reason: collision with root package name */
    private final a f21327d;

    @Inject
    v(Executor executor, d dVar, x xVar, a aVar) {
        this.f21324a = executor;
        this.f21325b = dVar;
        this.f21326c = xVar;
        this.f21327d = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d() {
        for (r a10 : this.f21325b.r0()) {
            this.f21326c.a(a10, 1);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f21327d.c(new t(this));
    }

    public void c() {
        this.f21324a.execute(new u(this));
    }
}
