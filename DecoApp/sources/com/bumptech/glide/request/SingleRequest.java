package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.d;
import com.bumptech.glide.e;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.request.target.o;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.request.transition.g;
import com.bumptech.glide.util.n;
import com.bumptech.glide.util.pool.b;
import com.bumptech.glide.util.pool.c;
import java.util.List;
import java.util.concurrent.Executor;

public final class SingleRequest<R> implements e, o, i {
    private static final String E = "GlideRequest";
    private static final String F = "Glide";
    private static final boolean G = Log.isLoggable(E, 2);
    @GuardedBy("requestLock")
    private int A;
    @GuardedBy("requestLock")
    private int B;
    @GuardedBy("requestLock")
    private boolean C;
    @Nullable
    private RuntimeException D;

    /* renamed from: a  reason: collision with root package name */
    private int f19634a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f19635b;

    /* renamed from: c  reason: collision with root package name */
    private final c f19636c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f19637d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final g<R> f19638e;

    /* renamed from: f  reason: collision with root package name */
    private final RequestCoordinator f19639f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f19640g;

    /* renamed from: h  reason: collision with root package name */
    private final e f19641h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final Object f19642i;

    /* renamed from: j  reason: collision with root package name */
    private final Class<R> f19643j;

    /* renamed from: k  reason: collision with root package name */
    private final a<?> f19644k;

    /* renamed from: l  reason: collision with root package name */
    private final int f19645l;

    /* renamed from: m  reason: collision with root package name */
    private final int f19646m;

    /* renamed from: n  reason: collision with root package name */
    private final Priority f19647n;

    /* renamed from: o  reason: collision with root package name */
    private final p<R> f19648o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private final List<g<R>> f19649p;

    /* renamed from: q  reason: collision with root package name */
    private final g<? super R> f19650q;

    /* renamed from: r  reason: collision with root package name */
    private final Executor f19651r;
    @GuardedBy("requestLock")

    /* renamed from: s  reason: collision with root package name */
    private s<R> f19652s;
    @GuardedBy("requestLock")

    /* renamed from: t  reason: collision with root package name */
    private i.d f19653t;
    @GuardedBy("requestLock")

    /* renamed from: u  reason: collision with root package name */
    private long f19654u;

    /* renamed from: v  reason: collision with root package name */
    private volatile i f19655v;
    @GuardedBy("requestLock")

    /* renamed from: w  reason: collision with root package name */
    private Status f19656w;
    @GuardedBy("requestLock")
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private Drawable f19657x;
    @GuardedBy("requestLock")
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private Drawable f19658y;
    @GuardedBy("requestLock")
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private Drawable f19659z;

    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, e eVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, a<?> aVar, int i10, int i11, Priority priority, p<R> pVar, @Nullable g<R> gVar, @Nullable List<g<R>> list, RequestCoordinator requestCoordinator, i iVar, g<? super R> gVar2, Executor executor) {
        this.f19635b = G ? String.valueOf(super.hashCode()) : null;
        this.f19636c = c.a();
        this.f19637d = obj;
        this.f19640g = context;
        this.f19641h = eVar;
        this.f19642i = obj2;
        this.f19643j = cls;
        this.f19644k = aVar;
        this.f19645l = i10;
        this.f19646m = i11;
        this.f19647n = priority;
        this.f19648o = pVar;
        this.f19638e = gVar;
        this.f19649p = list;
        this.f19639f = requestCoordinator;
        this.f19655v = iVar;
        this.f19650q = gVar2;
        this.f19651r = executor;
        this.f19656w = Status.PENDING;
        if (this.D == null && eVar.g().b(d.C0204d.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00ab A[Catch:{ all -> 0x00c0 }] */
    @androidx.annotation.GuardedBy("requestLock")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(com.bumptech.glide.load.engine.s<R> r10, R r11, com.bumptech.glide.load.DataSource r12, boolean r13) {
        /*
            r9 = this;
            boolean r13 = r9.s()
            com.bumptech.glide.request.SingleRequest$Status r0 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE
            r9.f19656w = r0
            r9.f19652s = r10
            com.bumptech.glide.e r10 = r9.f19641h
            int r10 = r10.h()
            r0 = 3
            if (r10 > r0) goto L_0x006b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = "Finished loading "
            r10.append(r0)
            java.lang.Class r0 = r11.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r10.append(r0)
            java.lang.String r0 = " from "
            r10.append(r0)
            r10.append(r12)
            java.lang.String r0 = " for "
            r10.append(r0)
            java.lang.Object r0 = r9.f19642i
            r10.append(r0)
            java.lang.String r0 = " with size ["
            r10.append(r0)
            int r0 = r9.A
            r10.append(r0)
            java.lang.String r0 = "x"
            r10.append(r0)
            int r0 = r9.B
            r10.append(r0)
            java.lang.String r0 = "] in "
            r10.append(r0)
            long r0 = r9.f19654u
            double r0 = com.bumptech.glide.util.i.a(r0)
            r10.append(r0)
            java.lang.String r0 = " ms"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "Glide"
            android.util.Log.d(r0, r10)
        L_0x006b:
            r9.x()
            r10 = 1
            r9.C = r10
            r6 = 0
            java.util.List<com.bumptech.glide.request.g<R>> r0 = r9.f19649p     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x0094
            java.util.Iterator r7 = r0.iterator()     // Catch:{ all -> 0x00c0 }
            r8 = r6
        L_0x007b:
            boolean r0 = r7.hasNext()     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x0095
            java.lang.Object r0 = r7.next()     // Catch:{ all -> 0x00c0 }
            com.bumptech.glide.request.g r0 = (com.bumptech.glide.request.g) r0     // Catch:{ all -> 0x00c0 }
            java.lang.Object r2 = r9.f19642i     // Catch:{ all -> 0x00c0 }
            com.bumptech.glide.request.target.p<R> r3 = r9.f19648o     // Catch:{ all -> 0x00c0 }
            r1 = r11
            r4 = r12
            r5 = r13
            boolean r0 = r0.c(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00c0 }
            r8 = r8 | r0
            goto L_0x007b
        L_0x0094:
            r8 = r6
        L_0x0095:
            com.bumptech.glide.request.g<R> r0 = r9.f19638e     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x00a7
            java.lang.Object r2 = r9.f19642i     // Catch:{ all -> 0x00c0 }
            com.bumptech.glide.request.target.p<R> r3 = r9.f19648o     // Catch:{ all -> 0x00c0 }
            r1 = r11
            r4 = r12
            r5 = r13
            boolean r0 = r0.c(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00c0 }
            if (r0 == 0) goto L_0x00a7
            goto L_0x00a8
        L_0x00a7:
            r10 = r6
        L_0x00a8:
            r10 = r10 | r8
            if (r10 != 0) goto L_0x00b6
            com.bumptech.glide.request.transition.g<? super R> r10 = r9.f19650q     // Catch:{ all -> 0x00c0 }
            com.bumptech.glide.request.transition.f r10 = r10.a(r12, r13)     // Catch:{ all -> 0x00c0 }
            com.bumptech.glide.request.target.p<R> r12 = r9.f19648o     // Catch:{ all -> 0x00c0 }
            r12.k(r11, r10)     // Catch:{ all -> 0x00c0 }
        L_0x00b6:
            r9.C = r6
            java.lang.String r10 = "GlideRequest"
            int r11 = r9.f19634a
            com.bumptech.glide.util.pool.b.g(r10, r11)
            return
        L_0x00c0:
            r10 = move-exception
            r9.C = r6
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.A(com.bumptech.glide.load.engine.s, java.lang.Object, com.bumptech.glide.load.DataSource, boolean):void");
    }

    @GuardedBy("requestLock")
    private void B() {
        if (l()) {
            Drawable q10 = this.f19642i == null ? q() : null;
            if (q10 == null) {
                q10 = p();
            }
            if (q10 == null) {
                q10 = r();
            }
            this.f19648o.n(q10);
        }
    }

    @GuardedBy("requestLock")
    private void j() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @GuardedBy("requestLock")
    private boolean k() {
        RequestCoordinator requestCoordinator = this.f19639f;
        return requestCoordinator == null || requestCoordinator.j(this);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f19639f;
        return requestCoordinator == null || requestCoordinator.b(this);
    }

    @GuardedBy("requestLock")
    private boolean m() {
        RequestCoordinator requestCoordinator = this.f19639f;
        return requestCoordinator == null || requestCoordinator.c(this);
    }

    @GuardedBy("requestLock")
    private void n() {
        j();
        this.f19636c.c();
        this.f19648o.a(this);
        i.d dVar = this.f19653t;
        if (dVar != null) {
            dVar.a();
            this.f19653t = null;
        }
    }

    private void o(Object obj) {
        List<g<R>> list = this.f19649p;
        if (list != null) {
            for (g next : list) {
                if (next instanceof c) {
                    ((c) next).a(obj);
                }
            }
        }
    }

    @GuardedBy("requestLock")
    private Drawable p() {
        if (this.f19657x == null) {
            Drawable I = this.f19644k.I();
            this.f19657x = I;
            if (I == null && this.f19644k.H() > 0) {
                this.f19657x = t(this.f19644k.H());
            }
        }
        return this.f19657x;
    }

    @GuardedBy("requestLock")
    private Drawable q() {
        if (this.f19659z == null) {
            Drawable J = this.f19644k.J();
            this.f19659z = J;
            if (J == null && this.f19644k.K() > 0) {
                this.f19659z = t(this.f19644k.K());
            }
        }
        return this.f19659z;
    }

    @GuardedBy("requestLock")
    private Drawable r() {
        if (this.f19658y == null) {
            Drawable P = this.f19644k.P();
            this.f19658y = P;
            if (P == null && this.f19644k.Q() > 0) {
                this.f19658y = t(this.f19644k.Q());
            }
        }
        return this.f19658y;
    }

    @GuardedBy("requestLock")
    private boolean s() {
        RequestCoordinator requestCoordinator = this.f19639f;
        return requestCoordinator == null || !requestCoordinator.getRoot().a();
    }

    @GuardedBy("requestLock")
    private Drawable t(@DrawableRes int i10) {
        return com.bumptech.glide.load.resource.drawable.g.a(this.f19640g, i10, this.f19644k.V() != null ? this.f19644k.V() : this.f19640g.getTheme());
    }

    private void u(String str) {
        Log.v(E, str + " this: " + this.f19635b);
    }

    private static int v(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * ((float) i10));
    }

    @GuardedBy("requestLock")
    private void w() {
        RequestCoordinator requestCoordinator = this.f19639f;
        if (requestCoordinator != null) {
            requestCoordinator.e(this);
        }
    }

    @GuardedBy("requestLock")
    private void x() {
        RequestCoordinator requestCoordinator = this.f19639f;
        if (requestCoordinator != null) {
            requestCoordinator.g(this);
        }
    }

    public static <R> SingleRequest<R> y(Context context, e eVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i10, int i11, Priority priority, p<R> pVar, g<R> gVar, @Nullable List<g<R>> list, RequestCoordinator requestCoordinator, i iVar, g<? super R> gVar2, Executor executor) {
        return new SingleRequest(context, eVar, obj, obj2, cls, aVar, i10, i11, priority, pVar, gVar, list, requestCoordinator, iVar, gVar2, executor);
    }

    /* JADX INFO: finally extract failed */
    private void z(GlideException glideException, int i10) {
        boolean z10;
        this.f19636c.c();
        synchronized (this.f19637d) {
            glideException.setOrigin(this.D);
            int h10 = this.f19641h.h();
            if (h10 <= i10) {
                Log.w(F, "Load failed for [" + this.f19642i + "] with dimensions [" + this.A + "x" + this.B + "]", glideException);
                if (h10 <= 4) {
                    glideException.logRootCauses(F);
                }
            }
            this.f19653t = null;
            this.f19656w = Status.FAILED;
            w();
            boolean z11 = true;
            this.C = true;
            try {
                List<g<R>> list = this.f19649p;
                if (list != null) {
                    z10 = false;
                    for (g<R> b10 : list) {
                        z10 |= b10.b(glideException, this.f19642i, this.f19648o, s());
                    }
                } else {
                    z10 = false;
                }
                g<R> gVar = this.f19638e;
                if (gVar == null || !gVar.b(glideException, this.f19642i, this.f19648o, s())) {
                    z11 = false;
                }
                if (!z10 && !z11) {
                    B();
                }
                this.C = false;
                b.g(E, this.f19634a);
            } catch (Throwable th2) {
                this.C = false;
                throw th2;
            }
        }
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f19637d) {
            z10 = this.f19656w == Status.COMPLETE;
        }
        return z10;
    }

    public void b(s<?> sVar, DataSource dataSource, boolean z10) {
        this.f19636c.c();
        s<?> sVar2 = null;
        try {
            synchronized (this.f19637d) {
                try {
                    this.f19653t = null;
                    if (sVar == null) {
                        c(new GlideException("Expected to receive a Resource<R> with an object of " + this.f19643j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = sVar.get();
                    if (obj != null) {
                        if (this.f19643j.isAssignableFrom(obj.getClass())) {
                            if (!m()) {
                                try {
                                    this.f19652s = null;
                                    this.f19656w = Status.COMPLETE;
                                    b.g(E, this.f19634a);
                                    this.f19655v.l(sVar);
                                    return;
                                } catch (Throwable th2) {
                                    sVar2 = sVar;
                                    th = th2;
                                    throw th;
                                }
                            } else {
                                A(sVar, obj, dataSource, z10);
                                return;
                            }
                        }
                    }
                    this.f19652s = null;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Expected to receive an object of ");
                    sb2.append(this.f19643j);
                    sb2.append(" but instead got ");
                    sb2.append(obj != null ? obj.getClass() : "");
                    sb2.append("{");
                    sb2.append(obj);
                    sb2.append("} inside Resource{");
                    sb2.append(sVar);
                    sb2.append("}.");
                    sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                    c(new GlideException(sb2.toString()));
                    this.f19655v.l(sVar);
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
        } catch (Throwable th4) {
            if (sVar2 != null) {
                this.f19655v.l(sVar2);
            }
            throw th4;
        }
    }

    public void c(GlideException glideException) {
        z(glideException, 5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0038, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003a, code lost:
        r5.f19655v.l(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f19637d
            monitor-enter(r0)
            r5.j()     // Catch:{ all -> 0x0040 }
            com.bumptech.glide.util.pool.c r1 = r5.f19636c     // Catch:{ all -> 0x0040 }
            r1.c()     // Catch:{ all -> 0x0040 }
            com.bumptech.glide.request.SingleRequest$Status r1 = r5.f19656w     // Catch:{ all -> 0x0040 }
            com.bumptech.glide.request.SingleRequest$Status r2 = com.bumptech.glide.request.SingleRequest.Status.CLEARED     // Catch:{ all -> 0x0040 }
            if (r1 != r2) goto L_0x0013
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return
        L_0x0013:
            r5.n()     // Catch:{ all -> 0x0040 }
            com.bumptech.glide.load.engine.s<R> r1 = r5.f19652s     // Catch:{ all -> 0x0040 }
            r3 = 0
            if (r1 == 0) goto L_0x001e
            r5.f19652s = r3     // Catch:{ all -> 0x0040 }
            goto L_0x001f
        L_0x001e:
            r1 = r3
        L_0x001f:
            boolean r3 = r5.k()     // Catch:{ all -> 0x0040 }
            if (r3 == 0) goto L_0x002e
            com.bumptech.glide.request.target.p<R> r3 = r5.f19648o     // Catch:{ all -> 0x0040 }
            android.graphics.drawable.Drawable r4 = r5.r()     // Catch:{ all -> 0x0040 }
            r3.j(r4)     // Catch:{ all -> 0x0040 }
        L_0x002e:
            java.lang.String r3 = "GlideRequest"
            int r4 = r5.f19634a     // Catch:{ all -> 0x0040 }
            com.bumptech.glide.util.pool.b.g(r3, r4)     // Catch:{ all -> 0x0040 }
            r5.f19656w = r2     // Catch:{ all -> 0x0040 }
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            if (r1 == 0) goto L_0x003f
            com.bumptech.glide.load.engine.i r0 = r5.f19655v
            r0.l(r1)
        L_0x003f:
            return
        L_0x0040:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.clear():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00aa, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f19637d
            monitor-enter(r0)
            r5.j()     // Catch:{ all -> 0x00b3 }
            com.bumptech.glide.util.pool.c r1 = r5.f19636c     // Catch:{ all -> 0x00b3 }
            r1.c()     // Catch:{ all -> 0x00b3 }
            long r1 = com.bumptech.glide.util.i.b()     // Catch:{ all -> 0x00b3 }
            r5.f19654u = r1     // Catch:{ all -> 0x00b3 }
            java.lang.Object r1 = r5.f19642i     // Catch:{ all -> 0x00b3 }
            if (r1 != 0) goto L_0x003c
            int r1 = r5.f19645l     // Catch:{ all -> 0x00b3 }
            int r2 = r5.f19646m     // Catch:{ all -> 0x00b3 }
            boolean r1 = com.bumptech.glide.util.n.w(r1, r2)     // Catch:{ all -> 0x00b3 }
            if (r1 == 0) goto L_0x0027
            int r1 = r5.f19645l     // Catch:{ all -> 0x00b3 }
            r5.A = r1     // Catch:{ all -> 0x00b3 }
            int r1 = r5.f19646m     // Catch:{ all -> 0x00b3 }
            r5.B = r1     // Catch:{ all -> 0x00b3 }
        L_0x0027:
            android.graphics.drawable.Drawable r1 = r5.q()     // Catch:{ all -> 0x00b3 }
            if (r1 != 0) goto L_0x002f
            r1 = 5
            goto L_0x0030
        L_0x002f:
            r1 = 3
        L_0x0030:
            com.bumptech.glide.load.engine.GlideException r2 = new com.bumptech.glide.load.engine.GlideException     // Catch:{ all -> 0x00b3 }
            java.lang.String r3 = "Received null model"
            r2.<init>(r3)     // Catch:{ all -> 0x00b3 }
            r5.z(r2, r1)     // Catch:{ all -> 0x00b3 }
            monitor-exit(r0)     // Catch:{ all -> 0x00b3 }
            return
        L_0x003c:
            com.bumptech.glide.request.SingleRequest$Status r2 = r5.f19656w     // Catch:{ all -> 0x00b3 }
            com.bumptech.glide.request.SingleRequest$Status r3 = com.bumptech.glide.request.SingleRequest.Status.RUNNING     // Catch:{ all -> 0x00b3 }
            if (r2 == r3) goto L_0x00ab
            com.bumptech.glide.request.SingleRequest$Status r4 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE     // Catch:{ all -> 0x00b3 }
            if (r2 != r4) goto L_0x0050
            com.bumptech.glide.load.engine.s<R> r1 = r5.f19652s     // Catch:{ all -> 0x00b3 }
            com.bumptech.glide.load.DataSource r2 = com.bumptech.glide.load.DataSource.MEMORY_CACHE     // Catch:{ all -> 0x00b3 }
            r3 = 0
            r5.b(r1, r2, r3)     // Catch:{ all -> 0x00b3 }
            monitor-exit(r0)     // Catch:{ all -> 0x00b3 }
            return
        L_0x0050:
            r5.o(r1)     // Catch:{ all -> 0x00b3 }
            java.lang.String r1 = "GlideRequest"
            int r1 = com.bumptech.glide.util.pool.b.b(r1)     // Catch:{ all -> 0x00b3 }
            r5.f19634a = r1     // Catch:{ all -> 0x00b3 }
            com.bumptech.glide.request.SingleRequest$Status r1 = com.bumptech.glide.request.SingleRequest.Status.WAITING_FOR_SIZE     // Catch:{ all -> 0x00b3 }
            r5.f19656w = r1     // Catch:{ all -> 0x00b3 }
            int r2 = r5.f19645l     // Catch:{ all -> 0x00b3 }
            int r4 = r5.f19646m     // Catch:{ all -> 0x00b3 }
            boolean r2 = com.bumptech.glide.util.n.w(r2, r4)     // Catch:{ all -> 0x00b3 }
            if (r2 == 0) goto L_0x0071
            int r2 = r5.f19645l     // Catch:{ all -> 0x00b3 }
            int r4 = r5.f19646m     // Catch:{ all -> 0x00b3 }
            r5.e(r2, r4)     // Catch:{ all -> 0x00b3 }
            goto L_0x0076
        L_0x0071:
            com.bumptech.glide.request.target.p<R> r2 = r5.f19648o     // Catch:{ all -> 0x00b3 }
            r2.q(r5)     // Catch:{ all -> 0x00b3 }
        L_0x0076:
            com.bumptech.glide.request.SingleRequest$Status r2 = r5.f19656w     // Catch:{ all -> 0x00b3 }
            if (r2 == r3) goto L_0x007c
            if (r2 != r1) goto L_0x008b
        L_0x007c:
            boolean r1 = r5.l()     // Catch:{ all -> 0x00b3 }
            if (r1 == 0) goto L_0x008b
            com.bumptech.glide.request.target.p<R> r1 = r5.f19648o     // Catch:{ all -> 0x00b3 }
            android.graphics.drawable.Drawable r2 = r5.r()     // Catch:{ all -> 0x00b3 }
            r1.h(r2)     // Catch:{ all -> 0x00b3 }
        L_0x008b:
            boolean r1 = G     // Catch:{ all -> 0x00b3 }
            if (r1 == 0) goto L_0x00a9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b3 }
            r1.<init>()     // Catch:{ all -> 0x00b3 }
            java.lang.String r2 = "finished run method in "
            r1.append(r2)     // Catch:{ all -> 0x00b3 }
            long r2 = r5.f19654u     // Catch:{ all -> 0x00b3 }
            double r2 = com.bumptech.glide.util.i.a(r2)     // Catch:{ all -> 0x00b3 }
            r1.append(r2)     // Catch:{ all -> 0x00b3 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00b3 }
            r5.u(r1)     // Catch:{ all -> 0x00b3 }
        L_0x00a9:
            monitor-exit(r0)     // Catch:{ all -> 0x00b3 }
            return
        L_0x00ab:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x00b3 }
            java.lang.String r2 = "Cannot restart a running request"
            r1.<init>(r2)     // Catch:{ all -> 0x00b3 }
            throw r1     // Catch:{ all -> 0x00b3 }
        L_0x00b3:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00b3 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.d():void");
    }

    public void e(int i10, int i11) {
        Object obj;
        this.f19636c.c();
        Object obj2 = this.f19637d;
        synchronized (obj2) {
            try {
                boolean z10 = G;
                if (z10) {
                    u("Got onSizeReady in " + com.bumptech.glide.util.i.a(this.f19654u));
                }
                if (this.f19656w == Status.WAITING_FOR_SIZE) {
                    Status status = Status.RUNNING;
                    this.f19656w = status;
                    float U = this.f19644k.U();
                    this.A = v(i10, U);
                    this.B = v(i11, U);
                    if (z10) {
                        u("finished setup for calling load in " + com.bumptech.glide.util.i.a(this.f19654u));
                    }
                    Status status2 = status;
                    boolean z11 = z10;
                    Status status3 = status2;
                    obj = obj2;
                    try {
                        this.f19653t = this.f19655v.g(this.f19641h, this.f19642i, this.f19644k.T(), this.A, this.B, this.f19644k.S(), this.f19643j, this.f19647n, this.f19644k.G(), this.f19644k.W(), this.f19644k.l0(), this.f19644k.g0(), this.f19644k.M(), this.f19644k.e0(), this.f19644k.Y(), this.f19644k.X(), this.f19644k.L(), this, this.f19651r);
                        if (this.f19656w != status3) {
                            this.f19653t = null;
                        }
                        if (z11) {
                            u("finished onSizeReady in " + com.bumptech.glide.util.i.a(this.f19654u));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
                throw th;
            }
        }
    }

    public boolean f() {
        boolean z10;
        synchronized (this.f19637d) {
            z10 = this.f19656w == Status.CLEARED;
        }
        return z10;
    }

    public Object g() {
        this.f19636c.c();
        return this.f19637d;
    }

    public boolean h() {
        boolean z10;
        synchronized (this.f19637d) {
            z10 = this.f19656w == Status.COMPLETE;
        }
        return z10;
    }

    public boolean i(e eVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        Priority priority;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        Priority priority2;
        int size2;
        e eVar2 = eVar;
        if (!(eVar2 instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f19637d) {
            i10 = this.f19645l;
            i11 = this.f19646m;
            obj = this.f19642i;
            cls = this.f19643j;
            aVar = this.f19644k;
            priority = this.f19647n;
            List<g<R>> list = this.f19649p;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) eVar2;
        synchronized (singleRequest.f19637d) {
            i12 = singleRequest.f19645l;
            i13 = singleRequest.f19646m;
            obj2 = singleRequest.f19642i;
            cls2 = singleRequest.f19643j;
            aVar2 = singleRequest.f19644k;
            priority2 = singleRequest.f19647n;
            List<g<R>> list2 = singleRequest.f19649p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i10 == i12 && i11 == i13 && n.c(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    public boolean isRunning() {
        boolean z10;
        synchronized (this.f19637d) {
            Status status = this.f19656w;
            if (status != Status.RUNNING) {
                if (status != Status.WAITING_FOR_SIZE) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public void pause() {
        synchronized (this.f19637d) {
            if (isRunning()) {
                clear();
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f19637d) {
            obj = this.f19642i;
            cls = this.f19643j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
