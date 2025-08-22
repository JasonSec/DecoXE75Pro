package androidx.appsearch.localstorage;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appsearch.app.AppSearchResult;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.app.a;
import androidx.appsearch.app.c;
import androidx.appsearch.app.d;
import androidx.appsearch.app.g;
import androidx.appsearch.app.h;
import androidx.appsearch.app.i;
import androidx.appsearch.app.l;
import androidx.appsearch.app.m;
import androidx.appsearch.app.n;
import androidx.appsearch.app.p;
import androidx.appsearch.app.s;
import androidx.appsearch.app.t;
import androidx.appsearch.app.u;
import androidx.appsearch.app.v;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.localstorage.stats.RemoveStats;
import androidx.appsearch.localstorage.stats.a;
import androidx.appsearch.localstorage.stats.d;
import androidx.core.util.r;
import com.google.android.icing.proto.PersistType;
import e3.a;
import i.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

class f0 implements c {

    /* renamed from: i  reason: collision with root package name */
    private static final String f2009i = "AppSearchSessionImpl";

    /* renamed from: a  reason: collision with root package name */
    private final b f2010a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f2011b;

    /* renamed from: c  reason: collision with root package name */
    private final d f2012c;

    /* renamed from: d  reason: collision with root package name */
    private final String f2013d;

    /* renamed from: e  reason: collision with root package name */
    private final String f2014e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f2015f = false;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f2016g = false;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final c f2017h;

    f0(@NonNull b bVar, @NonNull Executor executor, @NonNull d dVar, @NonNull String str, @NonNull String str2, @Nullable c cVar) {
        this.f2010a = (b) r.l(bVar);
        this.f2011b = (Executor) r.l(executor);
        this.f2012c = (d) r.l(dVar);
        this.f2013d = str;
        this.f2014e = (String) r.l(str2);
        this.f2017h = cVar;
    }

    private void A() {
        this.f2011b.execute(new t(this));
    }

    private void B(int i10) {
        this.f2011b.execute(new b0(this, i10));
    }

    private <T> a<T> C(Callable<T> callable) {
        return b.b(this.f2011b, callable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(int i10) {
        androidx.appsearch.localstorage.stats.a a10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        a.C0018a aVar = null;
        try {
            if (this.f2017h != null) {
                aVar = new a.C0018a();
            }
            this.f2010a.m(i10, aVar);
            if (aVar != null) {
                a10 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                if (this.f2017h == null || a10.f() <= 0) {
                    return;
                }
                this.f2017h.f(a10);
            }
        } catch (AppSearchException e10) {
            Log.w(f2009i, "Error occurred when check for optimize", e10);
            if (aVar != null) {
                a10 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                if (this.f2017h == null || a10.f() <= 0) {
                }
            }
        } catch (Throwable th2) {
            if (aVar != null) {
                androidx.appsearch.localstorage.stats.a a11 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                if (this.f2017h != null && a11.f() > 0) {
                    this.f2017h.f(a11);
                }
            }
            throw th2;
        }
    }

    private u D0(@NonNull t tVar, @NonNull Map<String, List<l>> map, d.a aVar) throws AppSearchException {
        u w22 = this.f2010a.w2(this.f2013d, this.f2014e, new ArrayList(tVar.b()), (j.a) null, new ArrayList(tVar.c()), map, tVar.g(), tVar.f(), aVar);
        if (!tVar.g()) {
            k.d.a(w22.b(), w22.c());
        }
        this.f2015f = true;
        return w22;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() {
        androidx.appsearch.localstorage.stats.a a10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        a.C0018a aVar = null;
        try {
            if (this.f2017h != null) {
                aVar = new a.C0018a();
            }
            this.f2010a.q(aVar);
            if (aVar != null) {
                a10 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                if (this.f2017h == null || a10.f() <= 0) {
                    return;
                }
                this.f2017h.f(a10);
            }
        } catch (AppSearchException e10) {
            Log.w(f2009i, "Error occurred when check for optimize", e10);
            if (aVar != null) {
                a10 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                if (this.f2017h == null || a10.f() <= 0) {
                }
            }
        } catch (Throwable th2) {
            if (aVar != null) {
                androidx.appsearch.localstorage.stats.a a11 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                if (this.f2017h != null && a11.f() > 0) {
                    this.f2017h.f(a11);
                }
            }
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object I() throws Exception {
        this.f2010a.E0(PersistType.Code.FULL);
        this.f2016g = true;
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ androidx.appsearch.app.a M(h hVar) throws Exception {
        a.C0016a aVar = new a.C0016a();
        Map<String, List<String>> d10 = hVar.d();
        for (String next : hVar.a()) {
            try {
                aVar.e(next, this.f2010a.D(this.f2013d, this.f2014e, hVar.b(), next, d10));
            } catch (Throwable th2) {
                aVar.d(next, AppSearchResult.h(th2));
            }
        }
        return aVar.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Set N() throws Exception {
        return new androidx.collection.c(this.f2010a.F(this.f2013d, this.f2014e));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ i O() throws Exception {
        return this.f2010a.P(this.f2013d, this.f2014e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ v P() throws Exception {
        return this.f2010a.U(this.f2013d, this.f2014e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ androidx.appsearch.app.a R(m mVar) throws Exception {
        a.C0016a aVar = new a.C0016a();
        for (int i10 = 0; i10 < mVar.a().size(); i10++) {
            g gVar = mVar.a().get(i10);
            try {
                this.f2010a.a1(this.f2013d, this.f2014e, gVar, this.f2017h);
                aVar.e(gVar.g(), null);
            } catch (Throwable th2) {
                aVar.d(gVar.g(), AppSearchResult.h(th2));
            }
        }
        this.f2010a.E0(PersistType.Code.LITE);
        this.f2015f = true;
        return aVar.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ androidx.appsearch.app.a U(n nVar) throws Exception {
        c cVar;
        a.C0016a aVar = new a.C0016a();
        for (String next : nVar.a()) {
            RemoveStats.a aVar2 = this.f2017h != null ? new RemoveStats.a(this.f2013d, this.f2014e) : null;
            try {
                this.f2010a.v1(this.f2013d, this.f2014e, nVar.b(), next, aVar2);
                aVar.e(next, null);
                cVar = this.f2017h;
                if (cVar == null) {
                }
            } catch (Throwable th2) {
                c cVar2 = this.f2017h;
                if (cVar2 != null) {
                    cVar2.b(aVar2.a());
                }
                throw th2;
            }
            cVar.b(aVar2.a());
        }
        this.f2010a.E0(PersistType.Code.LITE);
        this.f2015f = true;
        return aVar.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void b0(String str, SearchSpec searchSpec) throws Exception {
        RemoveStats.a aVar = this.f2017h != null ? new RemoveStats.a(this.f2013d, this.f2014e) : null;
        this.f2010a.x1(this.f2013d, this.f2014e, str, searchSpec, aVar);
        this.f2010a.E0(PersistType.Code.LITE);
        this.f2015f = true;
        c cVar = this.f2017h;
        if (cVar != null) {
            cVar.b(aVar.a());
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void d0(p pVar) throws Exception {
        this.f2010a.L1(this.f2013d, this.f2014e, pVar.b(), pVar.a(), pVar.c(), false);
        this.f2015f = true;
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void l0() throws Exception {
        this.f2010a.E0(PersistType.Code.FULL);
        return null;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0173 A[Catch:{ all -> 0x01b3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ androidx.appsearch.app.u x0(androidx.appsearch.app.t r25) throws java.lang.Exception {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            long r2 = android.os.SystemClock.elapsedRealtime()
            java.util.Map r4 = r25.e()
            androidx.collection.a r15 = new androidx.collection.a
            r15.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x0019:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x003a
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            java.lang.Object r5 = r5.getValue()
            java.util.Collection r5 = (java.util.Collection) r5
            r7.<init>(r5)
            r15.put(r6, r7)
            goto L_0x0019
        L_0x003a:
            androidx.appsearch.localstorage.c r4 = r1.f2017h
            r16 = 0
            if (r4 == 0) goto L_0x004a
            androidx.appsearch.localstorage.stats.d$a r4 = new androidx.appsearch.localstorage.stats.d$a
            java.lang.String r5 = r1.f2013d
            java.lang.String r6 = r1.f2014e
            r4.<init>(r5, r6)
            goto L_0x004c
        L_0x004a:
            r4 = r16
        L_0x004c:
            java.util.Map r5 = r25.a()
            int r6 = r5.size()
            if (r6 != 0) goto L_0x006f
            androidx.appsearch.app.u r0 = r1.D0(r0, r15, r4)
            if (r4 == 0) goto L_0x006e
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r2
            int r2 = (int) r5
            r4.i(r2)
            androidx.appsearch.localstorage.c r2 = r1.f2017h
            androidx.appsearch.localstorage.stats.d r3 = r4.a()
            r2.e(r3)
        L_0x006e:
            return r0
        L_0x006f:
            androidx.appsearch.localstorage.b r6 = r1.f2010a
            java.lang.String r7 = r1.f2013d
            java.lang.String r8 = r1.f2014e
            androidx.appsearch.app.i r6 = r6.P(r7, r8)
            int r14 = r6.c()
            int r13 = r25.f()
            java.util.Set r6 = r6.b()
            java.util.Map r12 = k.d.c(r6, r5, r14, r13)
            int r5 = r12.size()
            if (r5 != 0) goto L_0x00a8
            androidx.appsearch.app.u r0 = r1.D0(r0, r15, r4)
            if (r4 == 0) goto L_0x00a7
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r2
            int r2 = (int) r5
            r4.i(r2)
            androidx.appsearch.localstorage.c r2 = r1.f2017h
            androidx.appsearch.localstorage.stats.d r3 = r4.a()
            r2.e(r3)
        L_0x00a7:
            return r0
        L_0x00a8:
            long r17 = android.os.SystemClock.elapsedRealtime()
            androidx.appsearch.localstorage.b r5 = r1.f2010a
            java.lang.String r6 = r1.f2013d
            java.lang.String r7 = r1.f2014e
            java.util.ArrayList r8 = new java.util.ArrayList
            java.util.Set r9 = r25.b()
            r8.<init>(r9)
            r9 = 0
            java.util.ArrayList r10 = new java.util.ArrayList
            java.util.Set r11 = r25.c()
            r10.<init>(r11)
            r19 = 0
            int r20 = r25.f()
            r11 = r15
            r21 = r12
            r12 = r19
            r22 = r13
            r13 = r20
            r0 = r14
            r14 = r4
            androidx.appsearch.app.u r5 = r5.w2(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            long r19 = android.os.SystemClock.elapsedRealtime()
            boolean r6 = r25.g()
            if (r6 != 0) goto L_0x00eb
            java.util.Set r6 = r21.keySet()
            k.d.b(r5, r6)
        L_0x00eb:
            if (r4 == 0) goto L_0x00f2
            androidx.appsearch.localstorage.stats.c$a r16 = new androidx.appsearch.localstorage.stats.c$a
            r16.<init>()
        L_0x00f2:
            r14 = r16
            androidx.appsearch.localstorage.e r13 = new androidx.appsearch.localstorage.e
            androidx.appsearch.localstorage.b r6 = r1.f2010a
            java.lang.String r7 = r1.f2013d
            java.lang.String r8 = r1.f2014e
            java.util.Set r9 = r25.b()
            r13.<init>(r6, r7, r8, r9)
            r12 = r21
            r6 = r22
            r13.a(r12, r0, r6, r14)     // Catch:{ all -> 0x01b9 }
            long r21 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01b9 }
            java.util.Set r0 = r5.c()     // Catch:{ all -> 0x01b9 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x01b9 }
            if (r0 == 0) goto L_0x012d
            java.util.Set r0 = r5.b()     // Catch:{ all -> 0x0128 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0128 }
            if (r0 != 0) goto L_0x0123
            goto L_0x012d
        L_0x0123:
            r15 = r12
            r23 = r13
            r0 = r14
            goto L_0x0158
        L_0x0128:
            r0 = move-exception
            r2 = r0
            r8 = r13
            goto L_0x01bc
        L_0x012d:
            androidx.appsearch.localstorage.b r5 = r1.f2010a     // Catch:{ all -> 0x01b9 }
            java.lang.String r6 = r1.f2013d     // Catch:{ all -> 0x01b9 }
            java.lang.String r7 = r1.f2014e     // Catch:{ all -> 0x01b9 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x01b9 }
            java.util.Set r0 = r25.b()     // Catch:{ all -> 0x01b9 }
            r8.<init>(r0)     // Catch:{ all -> 0x01b9 }
            r9 = 0
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x01b9 }
            java.util.Set r0 = r25.c()     // Catch:{ all -> 0x01b9 }
            r10.<init>(r0)     // Catch:{ all -> 0x01b9 }
            r0 = 1
            int r16 = r25.f()     // Catch:{ all -> 0x01b9 }
            r11 = r15
            r15 = r12
            r12 = r0
            r23 = r13
            r13 = r16
            r0 = r14
            r14 = r4
            androidx.appsearch.app.u r5 = r5.w2(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x01b5 }
        L_0x0158:
            androidx.appsearch.app.u$a r5 = r5.f()     // Catch:{ all -> 0x01b5 }
            java.util.Set r6 = r15.keySet()     // Catch:{ all -> 0x01b5 }
            androidx.appsearch.app.u$a r5 = r5.f(r6)     // Catch:{ all -> 0x01b5 }
            r6 = 1
            r1.f2015f = r6     // Catch:{ all -> 0x01b5 }
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01b5 }
            r8 = r23
            androidx.appsearch.app.u r5 = r8.c(r5, r0)     // Catch:{ all -> 0x01b3 }
            if (r0 == 0) goto L_0x01af
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01b3 }
            long r11 = r9 - r6
            int r11 = (int) r11     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.c$a r11 = r0.f(r11)     // Catch:{ all -> 0x01b3 }
            long r12 = r17 - r2
            int r12 = (int) r12     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.c$a r11 = r11.c(r12)     // Catch:{ all -> 0x01b3 }
            long r12 = r19 - r17
            int r12 = (int) r12     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.c$a r11 = r11.b(r12)     // Catch:{ all -> 0x01b3 }
            long r12 = r21 - r19
            int r12 = (int) r12     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.c$a r11 = r11.e(r12)     // Catch:{ all -> 0x01b3 }
            long r6 = r6 - r21
            int r6 = (int) r6     // Catch:{ all -> 0x01b3 }
            r11.h(r6)     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.c r0 = r0.a()     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.d$a r0 = r4.g(r0)     // Catch:{ all -> 0x01b3 }
            long r9 = r9 - r2
            int r2 = (int) r9     // Catch:{ all -> 0x01b3 }
            r0.i(r2)     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.c r0 = r1.f2017h     // Catch:{ all -> 0x01b3 }
            androidx.appsearch.localstorage.stats.d r2 = r4.a()     // Catch:{ all -> 0x01b3 }
            r0.e(r2)     // Catch:{ all -> 0x01b3 }
        L_0x01af:
            r8.close()
            return r5
        L_0x01b3:
            r0 = move-exception
            goto L_0x01bb
        L_0x01b5:
            r0 = move-exception
            r8 = r23
            goto L_0x01bb
        L_0x01b9:
            r0 = move-exception
            r8 = r13
        L_0x01bb:
            r2 = r0
        L_0x01bc:
            r8.close()     // Catch:{ all -> 0x01c0 }
            goto L_0x01c5
        L_0x01c0:
            r0 = move-exception
            r3 = r0
            r2.addSuppressed(r3)
        L_0x01c5:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appsearch.localstorage.f0.x0(androidx.appsearch.app.t):androidx.appsearch.app.u");
    }

    @NonNull
    public s E(@NonNull String str, @NonNull SearchSpec searchSpec) {
        r.l(str);
        r.l(searchSpec);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        return new r(this.f2010a, this.f2011b, this.f2013d, this.f2014e, str, searchSpec, this.f2017h);
    }

    @NonNull
    public e3.a<androidx.appsearch.app.a<String, Void>> O2(@NonNull n nVar) {
        r.l(nVar);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        e3.a<androidx.appsearch.app.a<String, Void>> C = C(new x(this, nVar));
        B(nVar.a().size());
        return C;
    }

    @NonNull
    public e3.a<v> W0() {
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        return C(new v(this));
    }

    @NonNull
    public e3.a<androidx.appsearch.app.a<String, g>> X0(@NonNull h hVar) {
        r.l(hVar);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        return C(new y(this, hVar));
    }

    @NonNull
    public e3.a<Void> Y0() {
        return C(new c0(this));
    }

    public void close() {
        if (this.f2015f && !this.f2016g) {
            b.b(this.f2011b, new u(this));
        }
    }

    @NonNull
    public e3.a<Void> f2(@NonNull p pVar) {
        r.l(pVar);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        return C(new s(this, pVar));
    }

    @NonNull
    public e3.a<i> getSchema() {
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        return C(new z(this));
    }

    @NonNull
    public e3.a<u> j1(@NonNull t tVar) {
        r.l(tVar);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        e3.a<u> C = C(new w(this, tVar));
        A();
        return C;
    }

    @NonNull
    public androidx.appsearch.app.d k() {
        return this.f2012c;
    }

    @NonNull
    public e3.a<Set<String>> m2() {
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        return C(new e0(this));
    }

    @NonNull
    public e3.a<androidx.appsearch.app.a<String, Void>> n1(@NonNull m mVar) {
        r.l(mVar);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        e3.a<androidx.appsearch.app.a<String, Void>> C = C(new d0(this, mVar));
        B(mVar.a().size());
        return C;
    }

    @NonNull
    public e3.a<Void> p1(@NonNull String str, @NonNull SearchSpec searchSpec) {
        r.l(str);
        r.l(searchSpec);
        r.o(!this.f2016g, "AppSearchSession has already been closed");
        e3.a<Void> C = C(new a0(this, str, searchSpec));
        A();
        return C;
    }
}
