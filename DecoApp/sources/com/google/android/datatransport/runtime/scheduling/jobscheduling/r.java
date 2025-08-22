package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.e;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.backends.m;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.i;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.scheduling.persistence.c;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import com.google.android.datatransport.runtime.scheduling.persistence.k;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import t2.a;

public class r {

    /* renamed from: j  reason: collision with root package name */
    private static final String f21302j = "Uploader";

    /* renamed from: k  reason: collision with root package name */
    private static final String f21303k = "GDT_CLIENT_METRICS";

    /* renamed from: a  reason: collision with root package name */
    private final Context f21304a;

    /* renamed from: b  reason: collision with root package name */
    private final e f21305b;

    /* renamed from: c  reason: collision with root package name */
    private final d f21306c;

    /* renamed from: d  reason: collision with root package name */
    private final x f21307d;

    /* renamed from: e  reason: collision with root package name */
    private final Executor f21308e;

    /* renamed from: f  reason: collision with root package name */
    private final a f21309f;

    /* renamed from: g  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f21310g;

    /* renamed from: h  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f21311h;

    /* renamed from: i  reason: collision with root package name */
    private final c f21312i;

    @Inject
    public r(Context context, e eVar, d dVar, x xVar, Executor executor, a aVar, @WallTime com.google.android.datatransport.runtime.time.a aVar2, @Monotonic com.google.android.datatransport.runtime.time.a aVar3, c cVar) {
        this.f21304a = context;
        this.f21305b = eVar;
        this.f21306c = dVar;
        this.f21307d = xVar;
        this.f21308e = executor;
        this.f21309f = aVar;
        this.f21310g = aVar2;
        this.f21311h = aVar3;
        this.f21312i = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean l(com.google.android.datatransport.runtime.r rVar) {
        return Boolean.valueOf(this.f21306c.w1(rVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Iterable m(com.google.android.datatransport.runtime.r rVar) {
        return this.f21306c.n2(rVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, com.google.android.datatransport.runtime.r rVar, long j10) {
        this.f21306c.E1(iterable);
        this.f21306c.n0(rVar, this.f21310g.a() + j10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.f21306c.Y(iterable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.f21312i.a();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f21312i.g((long) ((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object r(com.google.android.datatransport.runtime.r rVar, long j10) {
        this.f21306c.n0(rVar, this.f21310g.a() + j10);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s(com.google.android.datatransport.runtime.r rVar, int i10) {
        this.f21307d.a(rVar, i10 + 1);
        return null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:6|7) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        r6.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0034, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
        r3.f21307d.a(r4, r5 + 1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0026 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void t(com.google.android.datatransport.runtime.r r4, int r5, java.lang.Runnable r6) {
        /*
            r3 = this;
            t2.a r0 = r3.f21309f     // Catch:{ SynchronizationException -> 0x0026 }
            com.google.android.datatransport.runtime.scheduling.persistence.d r1 = r3.f21306c     // Catch:{ SynchronizationException -> 0x0026 }
            java.util.Objects.requireNonNull(r1)     // Catch:{ SynchronizationException -> 0x0026 }
            com.google.android.datatransport.runtime.scheduling.jobscheduling.j r2 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.j     // Catch:{ SynchronizationException -> 0x0026 }
            r2.<init>(r1)     // Catch:{ SynchronizationException -> 0x0026 }
            r0.c(r2)     // Catch:{ SynchronizationException -> 0x0026 }
            boolean r0 = r3.k()     // Catch:{ SynchronizationException -> 0x0026 }
            if (r0 != 0) goto L_0x0020
            t2.a r0 = r3.f21309f     // Catch:{ SynchronizationException -> 0x0026 }
            com.google.android.datatransport.runtime.scheduling.jobscheduling.k r1 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.k     // Catch:{ SynchronizationException -> 0x0026 }
            r1.<init>(r3, r4, r5)     // Catch:{ SynchronizationException -> 0x0026 }
            r0.c(r1)     // Catch:{ SynchronizationException -> 0x0026 }
            goto L_0x002d
        L_0x0020:
            r3.u(r4, r5)     // Catch:{ SynchronizationException -> 0x0026 }
            goto L_0x002d
        L_0x0024:
            r4 = move-exception
            goto L_0x0031
        L_0x0026:
            com.google.android.datatransport.runtime.scheduling.jobscheduling.x r0 = r3.f21307d     // Catch:{ all -> 0x0024 }
            int r5 = r5 + 1
            r0.a(r4, r5)     // Catch:{ all -> 0x0024 }
        L_0x002d:
            r6.run()
            return
        L_0x0031:
            r6.run()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.scheduling.jobscheduling.r.t(com.google.android.datatransport.runtime.r, int, java.lang.Runnable):void");
    }

    @VisibleForTesting
    public j j(m mVar) {
        a aVar = this.f21309f;
        c cVar = this.f21312i;
        Objects.requireNonNull(cVar);
        return mVar.a(j.a().i(this.f21310g.a()).k(this.f21311h.a()).j(f21303k).h(new i(com.google.android.datatransport.c.b("proto"), ((com.google.android.datatransport.runtime.firebase.transport.a) aVar.c(new g(cVar))).i())).d());
    }

    /* access modifiers changed from: package-private */
    public boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f21304a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public BackendResponse u(com.google.android.datatransport.runtime.r rVar, int i10) {
        BackendResponse b10;
        m mVar = this.f21305b.get(rVar.b());
        long j10 = 0;
        BackendResponse e10 = BackendResponse.e(0);
        while (true) {
            long j11 = j10;
            while (((Boolean) this.f21309f.c(new l(this, rVar))).booleanValue()) {
                Iterable<k> iterable = (Iterable) this.f21309f.c(new m(this, rVar));
                if (!iterable.iterator().hasNext()) {
                    return e10;
                }
                if (mVar == null) {
                    r2.a.c(f21302j, "Unknown backend for %s, deleting event batch for it...", rVar);
                    b10 = BackendResponse.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (k b11 : iterable) {
                        arrayList.add(b11.b());
                    }
                    if (rVar.e()) {
                        arrayList.add(j(mVar));
                    }
                    b10 = mVar.b(g.a().b(arrayList).c(rVar.c()).a());
                }
                e10 = b10;
                if (e10.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f21309f.c(new n(this, iterable, rVar, j11));
                    this.f21307d.b(rVar, i10 + 1, true);
                    return e10;
                }
                this.f21309f.c(new o(this, iterable));
                if (e10.c() == BackendResponse.Status.OK) {
                    j10 = Math.max(j11, e10.b());
                    if (rVar.e()) {
                        this.f21309f.c(new p(this));
                    }
                } else if (e10.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                    HashMap hashMap = new HashMap();
                    for (k b12 : iterable) {
                        String l10 = b12.b().l();
                        hashMap.put(l10, !hashMap.containsKey(l10) ? 1 : Integer.valueOf(((Integer) hashMap.get(l10)).intValue() + 1));
                    }
                    this.f21309f.c(new q(this, hashMap));
                }
            }
            this.f21309f.c(new h(this, rVar, j11));
            return e10;
        }
    }

    public void v(com.google.android.datatransport.runtime.r rVar, int i10, Runnable runnable) {
        this.f21308e.execute(new i(this, rVar, i10, runnable));
    }
}
