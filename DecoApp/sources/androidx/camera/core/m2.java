package androidx.camera.core;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.o;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@RequiresApi(21)
class m2 implements f1 {

    /* renamed from: v  reason: collision with root package name */
    private static final String f4640v = "ProcessingImageReader";

    /* renamed from: w  reason: collision with root package name */
    private static final int f4641w = 64000;

    /* renamed from: a  reason: collision with root package name */
    final Object f4642a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private f1.a f4643b = new a();

    /* renamed from: c  reason: collision with root package name */
    private f1.a f4644c = new b();

    /* renamed from: d  reason: collision with root package name */
    private androidx.camera.core.impl.utils.futures.c<List<q1>> f4645d = new c();
    @GuardedBy("mLock")

    /* renamed from: e  reason: collision with root package name */
    boolean f4646e = false;
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    boolean f4647f = false;
    @GuardedBy("mLock")

    /* renamed from: g  reason: collision with root package name */
    final f1 f4648g;
    @GuardedBy("mLock")

    /* renamed from: h  reason: collision with root package name */
    final f1 f4649h;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    f1.a f4650i;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    Executor f4651j;
    @GuardedBy("mLock")

    /* renamed from: k  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f4652k;
    @GuardedBy("mLock")

    /* renamed from: l  reason: collision with root package name */
    private e3.a<Void> f4653l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    final Executor f4654m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    final k0 f4655n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private final e3.a<Void> f4656o;

    /* renamed from: p  reason: collision with root package name */
    private String f4657p = new String();
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    z2 f4658q = new z2(Collections.emptyList(), this.f4657p);

    /* renamed from: r  reason: collision with root package name */
    private final List<Integer> f4659r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private e3.a<List<q1>> f4660s = androidx.camera.core.impl.utils.futures.f.h(new ArrayList());
    @GuardedBy("mLock")

    /* renamed from: t  reason: collision with root package name */
    f f4661t;
    @GuardedBy("mLock")

    /* renamed from: u  reason: collision with root package name */
    Executor f4662u;

    class a implements f1.a {
        a() {
        }

        public void a(@NonNull f1 f1Var) {
            m2.this.p(f1Var);
        }
    }

    class b implements f1.a {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(f1.a aVar) {
            aVar.a(m2.this);
        }

        public void a(@NonNull f1 f1Var) {
            f1.a aVar;
            Executor executor;
            synchronized (m2.this.f4642a) {
                m2 m2Var = m2.this;
                aVar = m2Var.f4650i;
                executor = m2Var.f4651j;
                m2Var.f4658q.e();
                m2.this.v();
            }
            if (aVar == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new n2(this, aVar));
            } else {
                aVar.a(m2.this);
            }
        }
    }

    class c implements androidx.camera.core.impl.utils.futures.c<List<q1>> {
        c() {
        }

        public void a(@NonNull Throwable th2) {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
            r0.f4655n.e(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
            r5 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
            monitor-enter(r4.f4665a.f4642a);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
            r4.f4665a.f4658q.e();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
            r3.execute(new androidx.camera.core.o2(r2, r5));
         */
        /* renamed from: d */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onSuccess(@androidx.annotation.Nullable java.util.List<androidx.camera.core.q1> r5) {
            /*
                r4 = this;
                androidx.camera.core.m2 r5 = androidx.camera.core.m2.this
                java.lang.Object r5 = r5.f4642a
                monitor-enter(r5)
                androidx.camera.core.m2 r0 = androidx.camera.core.m2.this     // Catch:{ all -> 0x004c }
                boolean r1 = r0.f4646e     // Catch:{ all -> 0x004c }
                if (r1 == 0) goto L_0x000d
                monitor-exit(r5)     // Catch:{ all -> 0x004c }
                return
            L_0x000d:
                r1 = 1
                r0.f4647f = r1     // Catch:{ all -> 0x004c }
                androidx.camera.core.z2 r1 = r0.f4658q     // Catch:{ all -> 0x004c }
                androidx.camera.core.m2$f r2 = r0.f4661t     // Catch:{ all -> 0x004c }
                java.util.concurrent.Executor r3 = r0.f4662u     // Catch:{ all -> 0x004c }
                monitor-exit(r5)     // Catch:{ all -> 0x004c }
                androidx.camera.core.impl.k0 r5 = r0.f4655n     // Catch:{ Exception -> 0x001d }
                r5.e(r1)     // Catch:{ Exception -> 0x001d }
                goto L_0x0037
            L_0x001d:
                r5 = move-exception
                androidx.camera.core.m2 r0 = androidx.camera.core.m2.this
                java.lang.Object r0 = r0.f4642a
                monitor-enter(r0)
                androidx.camera.core.m2 r1 = androidx.camera.core.m2.this     // Catch:{ all -> 0x0049 }
                androidx.camera.core.z2 r1 = r1.f4658q     // Catch:{ all -> 0x0049 }
                r1.e()     // Catch:{ all -> 0x0049 }
                if (r2 == 0) goto L_0x0036
                if (r3 == 0) goto L_0x0036
                androidx.camera.core.o2 r1 = new androidx.camera.core.o2     // Catch:{ all -> 0x0049 }
                r1.<init>(r2, r5)     // Catch:{ all -> 0x0049 }
                r3.execute(r1)     // Catch:{ all -> 0x0049 }
            L_0x0036:
                monitor-exit(r0)     // Catch:{ all -> 0x0049 }
            L_0x0037:
                androidx.camera.core.m2 r5 = androidx.camera.core.m2.this
                java.lang.Object r5 = r5.f4642a
                monitor-enter(r5)
                androidx.camera.core.m2 r0 = androidx.camera.core.m2.this     // Catch:{ all -> 0x0046 }
                r1 = 0
                r0.f4647f = r1     // Catch:{ all -> 0x0046 }
                monitor-exit(r5)     // Catch:{ all -> 0x0046 }
                r0.l()
                return
            L_0x0046:
                r0 = move-exception
                monitor-exit(r5)     // Catch:{ all -> 0x0046 }
                throw r0
            L_0x0049:
                r5 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0049 }
                throw r5
            L_0x004c:
                r0 = move-exception
                monitor-exit(r5)     // Catch:{ all -> 0x004c }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.m2.c.onSuccess(java.util.List):void");
        }
    }

    class d extends o {
        d() {
        }
    }

    static final class e {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        protected final f1 f4667a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        protected final i0 f4668b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        protected final k0 f4669c;

        /* renamed from: d  reason: collision with root package name */
        protected int f4670d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        protected Executor f4671e;

        e(int i10, int i11, int i12, int i13, @NonNull i0 i0Var, @NonNull k0 k0Var) {
            this(new b2(i10, i11, i12, i13), i0Var, k0Var);
        }

        e(@NonNull f1 f1Var, @NonNull i0 i0Var, @NonNull k0 k0Var) {
            this.f4671e = Executors.newSingleThreadExecutor();
            this.f4667a = f1Var;
            this.f4668b = i0Var;
            this.f4669c = k0Var;
            this.f4670d = f1Var.d();
        }

        /* access modifiers changed from: package-private */
        public m2 a() {
            return new m2(this);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public e b(int i10) {
            this.f4670d = i10;
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public e c(@NonNull Executor executor) {
            this.f4671e = executor;
            return this;
        }
    }

    interface f {
        void a(@Nullable String str, @Nullable Throwable th2);
    }

    m2(@NonNull e eVar) {
        if (eVar.f4667a.f() >= eVar.f4668b.c().size()) {
            f1 f1Var = eVar.f4667a;
            this.f4648g = f1Var;
            int width = f1Var.getWidth();
            int height = f1Var.getHeight();
            int i10 = eVar.f4670d;
            if (i10 == 256) {
                width = ((int) (((float) (width * height)) * 1.5f)) + 64000;
                height = 1;
            }
            d dVar = new d(ImageReader.newInstance(width, height, i10, f1Var.f()));
            this.f4649h = dVar;
            this.f4654m = eVar.f4671e;
            k0 k0Var = eVar.f4669c;
            this.f4655n = k0Var;
            k0Var.a(dVar.c(), eVar.f4670d);
            k0Var.c(new Size(f1Var.getWidth(), f1Var.getHeight()));
            this.f4656o = k0Var.b();
            t(eVar.f4668b);
            return;
        }
        throw new IllegalArgumentException("MetadataImageReader is smaller than CaptureBundle.");
    }

    private void k() {
        synchronized (this.f4642a) {
            if (!this.f4660s.isDone()) {
                this.f4660s.cancel(true);
            }
            this.f4658q.e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(CallbackToFutureAdapter.a aVar) {
        k();
        if (aVar != null) {
            aVar.c(null);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void r(Void voidR) {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s(CallbackToFutureAdapter.a aVar) throws Exception {
        synchronized (this.f4642a) {
            this.f4652k = aVar;
        }
        return "ProcessingImageReader-close";
    }

    @Nullable
    public q1 b() {
        q1 b10;
        synchronized (this.f4642a) {
            b10 = this.f4649h.b();
        }
        return b10;
    }

    @Nullable
    public Surface c() {
        Surface c10;
        synchronized (this.f4642a) {
            c10 = this.f4648g.c();
        }
        return c10;
    }

    public void close() {
        synchronized (this.f4642a) {
            if (!this.f4646e) {
                this.f4648g.e();
                this.f4649h.e();
                this.f4646e = true;
                this.f4655n.close();
                l();
            }
        }
    }

    public int d() {
        int d10;
        synchronized (this.f4642a) {
            d10 = this.f4649h.d();
        }
        return d10;
    }

    public void e() {
        synchronized (this.f4642a) {
            this.f4650i = null;
            this.f4651j = null;
            this.f4648g.e();
            this.f4649h.e();
            if (!this.f4647f) {
                this.f4658q.d();
            }
        }
    }

    public int f() {
        int f10;
        synchronized (this.f4642a) {
            f10 = this.f4648g.f();
        }
        return f10;
    }

    public void g(@NonNull f1.a aVar, @NonNull Executor executor) {
        synchronized (this.f4642a) {
            this.f4650i = (f1.a) r.l(aVar);
            this.f4651j = (Executor) r.l(executor);
            this.f4648g.g(this.f4643b, executor);
            this.f4649h.g(this.f4644c, executor);
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.f4642a) {
            height = this.f4648g.getHeight();
        }
        return height;
    }

    public int getWidth() {
        int width;
        synchronized (this.f4642a) {
            width = this.f4648g.getWidth();
        }
        return width;
    }

    @Nullable
    public q1 h() {
        q1 h10;
        synchronized (this.f4642a) {
            h10 = this.f4649h.h();
        }
        return h10;
    }

    /* access modifiers changed from: package-private */
    public void l() {
        boolean z10;
        boolean z11;
        CallbackToFutureAdapter.a<Void> aVar;
        synchronized (this.f4642a) {
            z10 = this.f4646e;
            z11 = this.f4647f;
            aVar = this.f4652k;
            if (z10 && !z11) {
                this.f4648g.close();
                this.f4658q.d();
                this.f4649h.close();
            }
        }
        if (z10 && !z11) {
            this.f4656o.addListener(new l2(this, aVar), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public o m() {
        synchronized (this.f4642a) {
            f1 f1Var = this.f4648g;
            if (f1Var instanceof b2) {
                o n10 = ((b2) f1Var).n();
                return n10;
            }
            d dVar = new d();
            return dVar;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> n() {
        e3.a<Void> aVar;
        synchronized (this.f4642a) {
            if (!this.f4646e || this.f4647f) {
                if (this.f4653l == null) {
                    this.f4653l = CallbackToFutureAdapter.a(new k2(this));
                }
                aVar = androidx.camera.core.impl.utils.futures.f.j(this.f4653l);
            } else {
                aVar = androidx.camera.core.impl.utils.futures.f.o(this.f4656o, new j2(), androidx.camera.core.impl.utils.executor.a.a());
            }
        }
        return aVar;
    }

    @NonNull
    public String o() {
        return this.f4657p;
    }

    /* access modifiers changed from: package-private */
    public void p(f1 f1Var) {
        synchronized (this.f4642a) {
            if (!this.f4646e) {
                try {
                    q1 h10 = f1Var.h();
                    if (h10 != null) {
                        Integer num = (Integer) h10.e3().b().d(this.f4657p);
                        if (!this.f4659r.contains(num)) {
                            y1.p(f4640v, "ImageProxyBundle does not contain this id: " + num);
                            h10.close();
                        } else {
                            this.f4658q.c(h10);
                        }
                    }
                } catch (IllegalStateException e10) {
                    y1.d(f4640v, "Failed to acquire latest image.", e10);
                }
                return;
            }
            return;
        }
    }

    public void t(@NonNull i0 i0Var) {
        synchronized (this.f4642a) {
            if (!this.f4646e) {
                k();
                if (i0Var.c() != null) {
                    if (this.f4648g.f() >= i0Var.c().size()) {
                        this.f4659r.clear();
                        for (l0 next : i0Var.c()) {
                            if (next != null) {
                                this.f4659r.add(Integer.valueOf(next.getId()));
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("CaptureBundle is larger than InputImageReader.");
                    }
                }
                String num = Integer.toString(i0Var.hashCode());
                this.f4657p = num;
                this.f4658q = new z2(this.f4659r, num);
                v();
            }
        }
    }

    public void u(@NonNull Executor executor, @NonNull f fVar) {
        synchronized (this.f4642a) {
            this.f4662u = executor;
            this.f4661t = fVar;
        }
    }

    /* access modifiers changed from: package-private */
    @GuardedBy("mLock")
    public void v() {
        ArrayList arrayList = new ArrayList();
        for (Integer intValue : this.f4659r) {
            arrayList.add(this.f4658q.b(intValue.intValue()));
        }
        this.f4660s = androidx.camera.core.impl.utils.futures.f.c(arrayList);
        androidx.camera.core.impl.utils.futures.f.b(androidx.camera.core.impl.utils.futures.f.c(arrayList), this.f4645d, this.f4654m);
    }
}
