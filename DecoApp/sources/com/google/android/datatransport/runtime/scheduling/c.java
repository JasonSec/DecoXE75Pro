package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.i;
import com.google.android.datatransport.runtime.backends.e;
import com.google.android.datatransport.runtime.backends.m;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import com.google.android.datatransport.runtime.w;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import t2.a;

public class c implements e {

    /* renamed from: f  reason: collision with root package name */
    private static final Logger f21227f = Logger.getLogger(w.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final x f21228a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f21229b;

    /* renamed from: c  reason: collision with root package name */
    private final e f21230c;

    /* renamed from: d  reason: collision with root package name */
    private final d f21231d;

    /* renamed from: e  reason: collision with root package name */
    private final a f21232e;

    @Inject
    public c(Executor executor, e eVar, x xVar, d dVar, a aVar) {
        this.f21229b = executor;
        this.f21230c = eVar;
        this.f21228a = xVar;
        this.f21231d = dVar;
        this.f21232e = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d(r rVar, j jVar) {
        this.f21231d.A3(rVar, jVar);
        this.f21228a.a(rVar, 1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(r rVar, i iVar, j jVar) {
        try {
            m mVar = this.f21230c.get(rVar.b());
            if (mVar == null) {
                String format = String.format("Transport backend '%s' is not registered", new Object[]{rVar.b()});
                f21227f.warning(format);
                iVar.a(new IllegalArgumentException(format));
                return;
            }
            this.f21232e.c(new a(this, rVar, mVar.a(jVar)));
            iVar.a((Exception) null);
        } catch (Exception e10) {
            Logger logger = f21227f;
            logger.warning("Error scheduling event " + e10.getMessage());
            iVar.a(e10);
        }
    }

    public void a(r rVar, j jVar, i iVar) {
        this.f21229b.execute(new b(this, rVar, iVar, jVar));
    }
}
