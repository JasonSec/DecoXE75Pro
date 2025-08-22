package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.q;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.util.i;
import com.bumptech.glide.util.pool.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class DecodeJob<R> implements e.a, Runnable, Comparable<DecodeJob<?>>, a.f {
    private static final String G = "DecodeJob";
    private DataSource A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile e C;
    private volatile boolean D;
    private volatile boolean E;
    private boolean F;

    /* renamed from: a  reason: collision with root package name */
    private final f<R> f18703a = new f<>();

    /* renamed from: b  reason: collision with root package name */
    private final List<Throwable> f18704b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final com.bumptech.glide.util.pool.c f18705c = com.bumptech.glide.util.pool.c.a();

    /* renamed from: d  reason: collision with root package name */
    private final e f18706d;

    /* renamed from: e  reason: collision with root package name */
    private final q.a<DecodeJob<?>> f18707e;

    /* renamed from: f  reason: collision with root package name */
    private final d<?> f18708f = new d<>();

    /* renamed from: g  reason: collision with root package name */
    private final f f18709g = new f();

    /* renamed from: h  reason: collision with root package name */
    private com.bumptech.glide.e f18710h;

    /* renamed from: i  reason: collision with root package name */
    private com.bumptech.glide.load.c f18711i;

    /* renamed from: j  reason: collision with root package name */
    private Priority f18712j;

    /* renamed from: k  reason: collision with root package name */
    private l f18713k;

    /* renamed from: l  reason: collision with root package name */
    private int f18714l;

    /* renamed from: m  reason: collision with root package name */
    private int f18715m;

    /* renamed from: n  reason: collision with root package name */
    private h f18716n;

    /* renamed from: o  reason: collision with root package name */
    private com.bumptech.glide.load.f f18717o;

    /* renamed from: p  reason: collision with root package name */
    private b<R> f18718p;

    /* renamed from: q  reason: collision with root package name */
    private int f18719q;

    /* renamed from: r  reason: collision with root package name */
    private Stage f18720r;

    /* renamed from: s  reason: collision with root package name */
    private RunReason f18721s;

    /* renamed from: t  reason: collision with root package name */
    private long f18722t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f18723u;

    /* renamed from: v  reason: collision with root package name */
    private Object f18724v;

    /* renamed from: w  reason: collision with root package name */
    private Thread f18725w;

    /* renamed from: x  reason: collision with root package name */
    private com.bumptech.glide.load.c f18726x;

    /* renamed from: y  reason: collision with root package name */
    private com.bumptech.glide.load.c f18727y;

    /* renamed from: z  reason: collision with root package name */
    private Object f18728z;

    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18729a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f18730b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f18731c;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|1|2|3|(2:5|6)|7|9|10|11|12|13|15|16|17|18|19|20|21|23|24|25|26|27|28|30) */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x006a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0074 */
        static {
            /*
                com.bumptech.glide.load.EncodeStrategy[] r0 = com.bumptech.glide.load.EncodeStrategy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18731c = r0
                r1 = 1
                com.bumptech.glide.load.EncodeStrategy r2 = com.bumptech.glide.load.EncodeStrategy.SOURCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f18731c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bumptech.glide.load.EncodeStrategy r3 = com.bumptech.glide.load.EncodeStrategy.TRANSFORMED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.bumptech.glide.load.engine.DecodeJob$Stage[] r2 = com.bumptech.glide.load.engine.DecodeJob.Stage.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f18730b = r2
                com.bumptech.glide.load.engine.DecodeJob$Stage r3 = com.bumptech.glide.load.engine.DecodeJob.Stage.RESOURCE_CACHE     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r2 = f18730b     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.bumptech.glide.load.engine.DecodeJob$Stage r3 = com.bumptech.glide.load.engine.DecodeJob.Stage.DATA_CACHE     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                r2 = 3
                int[] r3 = f18730b     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.bumptech.glide.load.engine.DecodeJob$Stage r4 = com.bumptech.glide.load.engine.DecodeJob.Stage.SOURCE     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r3 = f18730b     // Catch:{ NoSuchFieldError -> 0x004e }
                com.bumptech.glide.load.engine.DecodeJob$Stage r4 = com.bumptech.glide.load.engine.DecodeJob.Stage.FINISHED     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r3 = f18730b     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.bumptech.glide.load.engine.DecodeJob$Stage r4 = com.bumptech.glide.load.engine.DecodeJob.Stage.INITIALIZE     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r5 = 5
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                com.bumptech.glide.load.engine.DecodeJob$RunReason[] r3 = com.bumptech.glide.load.engine.DecodeJob.RunReason.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f18729a = r3
                com.bumptech.glide.load.engine.DecodeJob$RunReason r4 = com.bumptech.glide.load.engine.DecodeJob.RunReason.INITIALIZE     // Catch:{ NoSuchFieldError -> 0x006a }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x006a }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x006a }
            L_0x006a:
                int[] r1 = f18729a     // Catch:{ NoSuchFieldError -> 0x0074 }
                com.bumptech.glide.load.engine.DecodeJob$RunReason r3 = com.bumptech.glide.load.engine.DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE     // Catch:{ NoSuchFieldError -> 0x0074 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0074 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0074 }
            L_0x0074:
                int[] r0 = f18729a     // Catch:{ NoSuchFieldError -> 0x007e }
                com.bumptech.glide.load.engine.DecodeJob$RunReason r1 = com.bumptech.glide.load.engine.DecodeJob.RunReason.DECODE_DATA     // Catch:{ NoSuchFieldError -> 0x007e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007e }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007e }
            L_0x007e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodeJob.a.<clinit>():void");
        }
    }

    interface b<R> {
        void b(s<R> sVar, DataSource dataSource, boolean z10);

        void c(GlideException glideException);

        void d(DecodeJob<?> decodeJob);
    }

    private final class c<Z> implements g.a<Z> {

        /* renamed from: a  reason: collision with root package name */
        private final DataSource f18732a;

        c(DataSource dataSource) {
            this.f18732a = dataSource;
        }

        @NonNull
        public s<Z> a(@NonNull s<Z> sVar) {
            return DecodeJob.this.B(this.f18732a, sVar);
        }
    }

    private static class d<Z> {

        /* renamed from: a  reason: collision with root package name */
        private com.bumptech.glide.load.c f18734a;

        /* renamed from: b  reason: collision with root package name */
        private h<Z> f18735b;

        /* renamed from: c  reason: collision with root package name */
        private r<Z> f18736c;

        d() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f18734a = null;
            this.f18735b = null;
            this.f18736c = null;
        }

        /* access modifiers changed from: package-private */
        public void b(e eVar, com.bumptech.glide.load.f fVar) {
            com.bumptech.glide.util.pool.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f18734a, new d(this.f18735b, this.f18736c, fVar));
            } finally {
                this.f18736c.h();
                com.bumptech.glide.util.pool.b.f();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            return this.f18736c != null;
        }

        /* access modifiers changed from: package-private */
        public <X> void d(com.bumptech.glide.load.c cVar, h<X> hVar, r<X> rVar) {
            this.f18734a = cVar;
            this.f18735b = hVar;
            this.f18736c = rVar;
        }
    }

    interface e {
        com.bumptech.glide.load.engine.cache.a a();
    }

    private static class f {

        /* renamed from: a  reason: collision with root package name */
        private boolean f18737a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f18738b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f18739c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f18739c || z10 || this.f18738b) && this.f18737a;
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean b() {
            this.f18738b = true;
            return a(false);
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean c() {
            this.f18739c = true;
            return a(false);
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean d(boolean z10) {
            this.f18737a = true;
            return a(z10);
        }

        /* access modifiers changed from: package-private */
        public synchronized void e() {
            this.f18738b = false;
            this.f18737a = false;
            this.f18739c = false;
        }
    }

    DecodeJob(e eVar, q.a<DecodeJob<?>> aVar) {
        this.f18706d = eVar;
        this.f18707e = aVar;
    }

    private void A() {
        if (this.f18709g.c()) {
            D();
        }
    }

    private void D() {
        this.f18709g.e();
        this.f18708f.a();
        this.f18703a.a();
        this.D = false;
        this.f18710h = null;
        this.f18711i = null;
        this.f18717o = null;
        this.f18712j = null;
        this.f18713k = null;
        this.f18718p = null;
        this.f18720r = null;
        this.C = null;
        this.f18725w = null;
        this.f18726x = null;
        this.f18728z = null;
        this.A = null;
        this.B = null;
        this.f18722t = 0;
        this.E = false;
        this.f18724v = null;
        this.f18704b.clear();
        this.f18707e.a(this);
    }

    private void E(RunReason runReason) {
        this.f18721s = runReason;
        this.f18718p.d(this);
    }

    private void F() {
        this.f18725w = Thread.currentThread();
        this.f18722t = i.b();
        boolean z10 = false;
        while (!this.E && this.C != null && !(z10 = this.C.b())) {
            this.f18720r = q(this.f18720r);
            this.C = p();
            if (this.f18720r == Stage.SOURCE) {
                E(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f18720r == Stage.FINISHED || this.E) && !z10) {
            y();
        }
    }

    private <Data, ResourceType> s<R> G(Data data, DataSource dataSource, q<Data, ResourceType, R> qVar) throws GlideException {
        com.bumptech.glide.load.f r10 = r(dataSource);
        com.bumptech.glide.load.data.e l10 = this.f18710h.i().l(data);
        try {
            return qVar.b(l10, r10, this.f18714l, this.f18715m, new c(dataSource));
        } finally {
            l10.b();
        }
    }

    private void H() {
        int i10 = a.f18729a[this.f18721s.ordinal()];
        if (i10 == 1) {
            this.f18720r = q(Stage.INITIALIZE);
            this.C = p();
        } else if (i10 != 2) {
            if (i10 == 3) {
                m();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f18721s);
        }
        F();
    }

    private void I() {
        Throwable th2;
        this.f18705c.c();
        if (this.D) {
            if (this.f18704b.isEmpty()) {
                th2 = null;
            } else {
                List<Throwable> list = this.f18704b;
                th2 = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th2);
        }
        this.D = true;
    }

    private <Data> s<R> k(com.bumptech.glide.load.data.d<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long b10 = i.b();
            s<R> l10 = l(data, dataSource);
            if (Log.isLoggable(G, 2)) {
                u("Decoded result " + l10, b10);
            }
            return l10;
        } finally {
            dVar.b();
        }
    }

    private <Data> s<R> l(Data data, DataSource dataSource) throws GlideException {
        return G(data, dataSource, this.f18703a.h(data.getClass()));
    }

    private void m() {
        s<R> sVar;
        if (Log.isLoggable(G, 2)) {
            long j10 = this.f18722t;
            v("Retrieved data", j10, "data: " + this.f18728z + ", cache key: " + this.f18726x + ", fetcher: " + this.B);
        }
        try {
            sVar = k(this.B, this.f18728z, this.A);
        } catch (GlideException e10) {
            e10.setLoggingDetails(this.f18727y, this.A);
            this.f18704b.add(e10);
            sVar = null;
        }
        if (sVar != null) {
            x(sVar, this.A, this.F);
        } else {
            F();
        }
    }

    private e p() {
        int i10 = a.f18730b[this.f18720r.ordinal()];
        if (i10 == 1) {
            return new t(this.f18703a, this);
        }
        if (i10 == 2) {
            return new b(this.f18703a, this);
        }
        if (i10 == 3) {
            return new w(this.f18703a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f18720r);
    }

    private Stage q(Stage stage) {
        int i10 = a.f18730b[stage.ordinal()];
        if (i10 == 1) {
            return this.f18716n.a() ? Stage.DATA_CACHE : q(Stage.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f18723u ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return Stage.FINISHED;
        }
        if (i10 == 5) {
            return this.f18716n.b() ? Stage.RESOURCE_CACHE : q(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    @NonNull
    private com.bumptech.glide.load.f r(DataSource dataSource) {
        com.bumptech.glide.load.f fVar = this.f18717o;
        if (Build.VERSION.SDK_INT < 26) {
            return fVar;
        }
        boolean z10 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f18703a.x();
        com.bumptech.glide.load.e eVar = u.f19402k;
        Boolean bool = (Boolean) fVar.c(eVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return fVar;
        }
        com.bumptech.glide.load.f fVar2 = new com.bumptech.glide.load.f();
        fVar2.d(this.f18717o);
        fVar2.f(eVar, Boolean.valueOf(z10));
        return fVar2;
    }

    private int s() {
        return this.f18712j.ordinal();
    }

    private void u(String str, long j10) {
        v(str, j10, (String) null);
    }

    private void v(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(i.a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f18713k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v(G, sb2.toString());
    }

    private void w(s<R> sVar, DataSource dataSource, boolean z10) {
        I();
        this.f18718p.b(sVar, dataSource, z10);
    }

    private void x(s<R> sVar, DataSource dataSource, boolean z10) {
        r<R> rVar;
        r<R> rVar2;
        com.bumptech.glide.util.pool.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (sVar instanceof o) {
                ((o) sVar).b();
            }
            if (this.f18708f.c()) {
                r<R> f10 = r.f(sVar);
                rVar2 = f10;
                rVar = f10;
            } else {
                rVar2 = null;
                rVar = sVar;
            }
            w(rVar, dataSource, z10);
            this.f18720r = Stage.ENCODE;
            if (this.f18708f.c()) {
                this.f18708f.b(this.f18706d, this.f18717o);
            }
            if (rVar2 != null) {
                rVar2.h();
            }
            z();
            com.bumptech.glide.util.pool.b.f();
        } catch (Throwable th2) {
            com.bumptech.glide.util.pool.b.f();
            throw th2;
        }
    }

    private void y() {
        I();
        this.f18718p.c(new GlideException("Failed to load resource", (List<Throwable>) new ArrayList(this.f18704b)));
        A();
    }

    private void z() {
        if (this.f18709g.b()) {
            D();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: com.bumptech.glide.load.engine.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: com.bumptech.glide.load.engine.u} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: com.bumptech.glide.load.engine.u} */
    /* JADX WARNING: type inference failed for: r12v5, types: [com.bumptech.glide.load.c] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Z> com.bumptech.glide.load.engine.s<Z> B(com.bumptech.glide.load.DataSource r12, @androidx.annotation.NonNull com.bumptech.glide.load.engine.s<Z> r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r13.get()
            java.lang.Class r8 = r0.getClass()
            com.bumptech.glide.load.DataSource r0 = com.bumptech.glide.load.DataSource.RESOURCE_DISK_CACHE
            r1 = 0
            if (r12 == r0) goto L_0x0020
            com.bumptech.glide.load.engine.f<R> r0 = r11.f18703a
            com.bumptech.glide.load.i r0 = r0.s(r8)
            com.bumptech.glide.e r2 = r11.f18710h
            int r3 = r11.f18714l
            int r4 = r11.f18715m
            com.bumptech.glide.load.engine.s r2 = r0.a(r2, r13, r3, r4)
            r7 = r0
            r0 = r2
            goto L_0x0022
        L_0x0020:
            r0 = r13
            r7 = r1
        L_0x0022:
            boolean r2 = r13.equals(r0)
            if (r2 != 0) goto L_0x002b
            r13.c()
        L_0x002b:
            com.bumptech.glide.load.engine.f<R> r13 = r11.f18703a
            boolean r13 = r13.w(r0)
            if (r13 == 0) goto L_0x0040
            com.bumptech.glide.load.engine.f<R> r13 = r11.f18703a
            com.bumptech.glide.load.h r1 = r13.n(r0)
            com.bumptech.glide.load.f r13 = r11.f18717o
            com.bumptech.glide.load.EncodeStrategy r13 = r1.b(r13)
            goto L_0x0042
        L_0x0040:
            com.bumptech.glide.load.EncodeStrategy r13 = com.bumptech.glide.load.EncodeStrategy.NONE
        L_0x0042:
            r10 = r1
            com.bumptech.glide.load.engine.f<R> r1 = r11.f18703a
            com.bumptech.glide.load.c r2 = r11.f18726x
            boolean r1 = r1.y(r2)
            r2 = 1
            r1 = r1 ^ r2
            com.bumptech.glide.load.engine.h r3 = r11.f18716n
            boolean r12 = r3.d(r1, r12, r13)
            if (r12 == 0) goto L_0x00b3
            if (r10 == 0) goto L_0x00a5
            int[] r12 = com.bumptech.glide.load.engine.DecodeJob.a.f18731c
            int r1 = r13.ordinal()
            r12 = r12[r1]
            if (r12 == r2) goto L_0x0092
            r1 = 2
            if (r12 != r1) goto L_0x007b
            com.bumptech.glide.load.engine.u r12 = new com.bumptech.glide.load.engine.u
            com.bumptech.glide.load.engine.f<R> r13 = r11.f18703a
            com.bumptech.glide.load.engine.bitmap_recycle.b r2 = r13.b()
            com.bumptech.glide.load.c r3 = r11.f18726x
            com.bumptech.glide.load.c r4 = r11.f18711i
            int r5 = r11.f18714l
            int r6 = r11.f18715m
            com.bumptech.glide.load.f r9 = r11.f18717o
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x009b
        L_0x007b:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown strategy: "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r12.<init>(r13)
            throw r12
        L_0x0092:
            com.bumptech.glide.load.engine.c r12 = new com.bumptech.glide.load.engine.c
            com.bumptech.glide.load.c r13 = r11.f18726x
            com.bumptech.glide.load.c r1 = r11.f18711i
            r12.<init>(r13, r1)
        L_0x009b:
            com.bumptech.glide.load.engine.r r0 = com.bumptech.glide.load.engine.r.f(r0)
            com.bumptech.glide.load.engine.DecodeJob$d<?> r13 = r11.f18708f
            r13.d(r12, r10, r0)
            goto L_0x00b3
        L_0x00a5:
            com.bumptech.glide.Registry$NoResultEncoderAvailableException r12 = new com.bumptech.glide.Registry$NoResultEncoderAvailableException
            java.lang.Object r13 = r0.get()
            java.lang.Class r13 = r13.getClass()
            r12.<init>(r13)
            throw r12
        L_0x00b3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DecodeJob.B(com.bumptech.glide.load.DataSource, com.bumptech.glide.load.engine.s):com.bumptech.glide.load.engine.s");
    }

    /* access modifiers changed from: package-private */
    public void C(boolean z10) {
        if (this.f18709g.d(z10)) {
            D();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J() {
        Stage q10 = q(Stage.INITIALIZE);
        return q10 == Stage.RESOURCE_CACHE || q10 == Stage.DATA_CACHE;
    }

    public void a(com.bumptech.glide.load.c cVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", (Throwable) exc);
        glideException.setLoggingDetails(cVar, dataSource, dVar.a());
        this.f18704b.add(glideException);
        if (Thread.currentThread() != this.f18725w) {
            E(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            F();
        }
    }

    public void c() {
        E(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    @NonNull
    public com.bumptech.glide.util.pool.c e() {
        return this.f18705c;
    }

    public void g(com.bumptech.glide.load.c cVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, com.bumptech.glide.load.c cVar2) {
        this.f18726x = cVar;
        this.f18728z = obj;
        this.B = dVar;
        this.A = dataSource;
        this.f18727y = cVar2;
        boolean z10 = false;
        if (cVar != this.f18703a.c().get(0)) {
            z10 = true;
        }
        this.F = z10;
        if (Thread.currentThread() != this.f18725w) {
            E(RunReason.DECODE_DATA);
            return;
        }
        com.bumptech.glide.util.pool.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            m();
        } finally {
            com.bumptech.glide.util.pool.b.f();
        }
    }

    public void h() {
        this.E = true;
        e eVar = this.C;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    /* renamed from: j */
    public int compareTo(@NonNull DecodeJob<?> decodeJob) {
        int s10 = s() - decodeJob.s();
        return s10 == 0 ? this.f18719q - decodeJob.f18719q : s10;
    }

    public void run() {
        com.bumptech.glide.util.pool.b.d("DecodeJob#run(reason=%s, model=%s)", this.f18721s, this.f18724v);
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            if (this.E) {
                y();
                if (dVar != null) {
                    dVar.b();
                }
                com.bumptech.glide.util.pool.b.f();
                return;
            }
            H();
            if (dVar != null) {
                dVar.b();
            }
            com.bumptech.glide.util.pool.b.f();
        } catch (CallbackException e10) {
            throw e10;
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            com.bumptech.glide.util.pool.b.f();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public DecodeJob<R> t(com.bumptech.glide.e eVar, Object obj, l lVar, com.bumptech.glide.load.c cVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, h hVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z10, boolean z11, boolean z12, com.bumptech.glide.load.f fVar, b<R> bVar, int i12) {
        this.f18703a.v(eVar, obj, cVar, i10, i11, hVar, cls, cls2, priority, fVar, map, z10, z11, this.f18706d);
        this.f18710h = eVar;
        this.f18711i = cVar;
        this.f18712j = priority;
        this.f18713k = lVar;
        this.f18714l = i10;
        this.f18715m = i11;
        this.f18716n = hVar;
        this.f18723u = z12;
        this.f18717o = fVar;
        this.f18718p = bVar;
        this.f18719q = i12;
        this.f18721s = RunReason.INITIALIZE;
        this.f18724v = obj;
        return this;
    }
}
