package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.internal.http2.f;
import okio.ByteString;
import okio.o;

public final class e implements Closeable {
    static final int A = 1;
    static final int B = 2;
    static final int C = 3;
    static final long D = 1000000000;
    /* access modifiers changed from: private */
    public static final ExecutorService E = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.internal.c.H("OkHttp Http2Connection", true));
    static final /* synthetic */ boolean F = false;

    /* renamed from: z  reason: collision with root package name */
    static final int f93797z = 16777216;

    /* renamed from: a  reason: collision with root package name */
    final boolean f93798a;

    /* renamed from: b  reason: collision with root package name */
    final j f93799b;

    /* renamed from: c  reason: collision with root package name */
    final Map<Integer, g> f93800c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    final String f93801d;

    /* renamed from: e  reason: collision with root package name */
    int f93802e;

    /* renamed from: f  reason: collision with root package name */
    int f93803f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f93804g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final ScheduledExecutorService f93805h;

    /* renamed from: i  reason: collision with root package name */
    private final ExecutorService f93806i;

    /* renamed from: j  reason: collision with root package name */
    final j f93807j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f93808k = 0;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f93809l = 0;

    /* renamed from: m  reason: collision with root package name */
    private long f93810m = 0;

    /* renamed from: n  reason: collision with root package name */
    private long f93811n = 0;

    /* renamed from: o  reason: collision with root package name */
    private long f93812o = 0;

    /* renamed from: p  reason: collision with root package name */
    private long f93813p = 0;

    /* renamed from: q  reason: collision with root package name */
    private long f93814q = 0;

    /* renamed from: r  reason: collision with root package name */
    long f93815r = 0;

    /* renamed from: s  reason: collision with root package name */
    long f93816s;

    /* renamed from: t  reason: collision with root package name */
    k f93817t = new k();

    /* renamed from: u  reason: collision with root package name */
    final k f93818u;

    /* renamed from: v  reason: collision with root package name */
    final Socket f93819v;

    /* renamed from: w  reason: collision with root package name */
    final h f93820w;

    /* renamed from: x  reason: collision with root package name */
    final l f93821x;

    /* renamed from: y  reason: collision with root package name */
    final Set<Integer> f93822y;

    class a extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93823b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ErrorCode f93824c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i10, ErrorCode errorCode) {
            super(str, objArr);
            this.f93823b = i10;
            this.f93824c = errorCode;
        }

        public void l() {
            try {
                e.this.X1(this.f93823b, this.f93824c);
            } catch (IOException unused) {
                e.this.A();
            }
        }
    }

    class b extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93826b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f93827c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i10, long j10) {
            super(str, objArr);
            this.f93826b = i10;
            this.f93827c = j10;
        }

        public void l() {
            try {
                e.this.f93820w.C(this.f93826b, this.f93827c);
            } catch (IOException unused) {
                e.this.A();
            }
        }
    }

    class c extends okhttp3.internal.b {
        c(String str, Object... objArr) {
            super(str, objArr);
        }

        public void l() {
            e.this.H1(false, 2, 0);
        }
    }

    class d extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93830b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f93831c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i10, List list) {
            super(str, objArr);
            this.f93830b = i10;
            this.f93831c = list;
        }

        public void l() {
            if (e.this.f93807j.b(this.f93830b, this.f93831c)) {
                try {
                    e.this.f93820w.y(this.f93830b, ErrorCode.CANCEL);
                    synchronized (e.this) {
                        e.this.f93822y.remove(Integer.valueOf(this.f93830b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: okhttp3.internal.http2.e$e  reason: collision with other inner class name */
    class C0596e extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93833b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f93834c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f93835d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0596e(String str, Object[] objArr, int i10, List list, boolean z10) {
            super(str, objArr);
            this.f93833b = i10;
            this.f93834c = list;
            this.f93835d = z10;
        }

        public void l() {
            boolean c10 = e.this.f93807j.c(this.f93833b, this.f93834c, this.f93835d);
            if (c10) {
                try {
                    e.this.f93820w.y(this.f93833b, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (c10 || this.f93835d) {
                synchronized (e.this) {
                    e.this.f93822y.remove(Integer.valueOf(this.f93833b));
                }
            }
        }
    }

    class f extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93837b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ okio.c f93838c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f93839d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f93840e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i10, okio.c cVar, int i11, boolean z10) {
            super(str, objArr);
            this.f93837b = i10;
            this.f93838c = cVar;
            this.f93839d = i11;
            this.f93840e = z10;
        }

        public void l() {
            try {
                boolean d10 = e.this.f93807j.d(this.f93837b, this.f93838c, this.f93839d, this.f93840e);
                if (d10) {
                    e.this.f93820w.y(this.f93837b, ErrorCode.CANCEL);
                }
                if (d10 || this.f93840e) {
                    synchronized (e.this) {
                        e.this.f93822y.remove(Integer.valueOf(this.f93837b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    class g extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f93842b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ErrorCode f93843c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str, Object[] objArr, int i10, ErrorCode errorCode) {
            super(str, objArr);
            this.f93842b = i10;
            this.f93843c = errorCode;
        }

        public void l() {
            e.this.f93807j.a(this.f93842b, this.f93843c);
            synchronized (e.this) {
                e.this.f93822y.remove(Integer.valueOf(this.f93842b));
            }
        }
    }

    public static class h {

        /* renamed from: a  reason: collision with root package name */
        Socket f93845a;

        /* renamed from: b  reason: collision with root package name */
        String f93846b;

        /* renamed from: c  reason: collision with root package name */
        okio.e f93847c;

        /* renamed from: d  reason: collision with root package name */
        okio.d f93848d;

        /* renamed from: e  reason: collision with root package name */
        j f93849e = j.f93854a;

        /* renamed from: f  reason: collision with root package name */
        j f93850f = j.f93919a;

        /* renamed from: g  reason: collision with root package name */
        boolean f93851g;

        /* renamed from: h  reason: collision with root package name */
        int f93852h;

        public h(boolean z10) {
            this.f93851g = z10;
        }

        public e a() {
            return new e(this);
        }

        public h b(j jVar) {
            this.f93849e = jVar;
            return this;
        }

        public h c(int i10) {
            this.f93852h = i10;
            return this;
        }

        public h d(j jVar) {
            this.f93850f = jVar;
            return this;
        }

        public h e(Socket socket) throws IOException {
            return f(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), o.d(o.n(socket)), o.c(o.i(socket)));
        }

        public h f(Socket socket, String str, okio.e eVar, okio.d dVar) {
            this.f93845a = socket;
            this.f93846b = str;
            this.f93847c = eVar;
            this.f93848d = dVar;
            return this;
        }
    }

    final class i extends okhttp3.internal.b {
        i() {
            super("OkHttp %s ping", e.this.f93801d);
        }

        public void l() {
            boolean z10;
            synchronized (e.this) {
                if (e.this.f93809l < e.this.f93808k) {
                    z10 = true;
                } else {
                    e.h(e.this);
                    z10 = false;
                }
            }
            e eVar = e.this;
            if (z10) {
                eVar.A();
            } else {
                eVar.H1(false, 1, 0);
            }
        }
    }

    public static abstract class j {

        /* renamed from: a  reason: collision with root package name */
        public static final j f93854a = new a();

        class a extends j {
            a() {
            }

            public void e(g gVar) throws IOException {
                gVar.f(ErrorCode.REFUSED_STREAM);
            }
        }

        public void d(e eVar) {
        }

        public abstract void e(g gVar) throws IOException;
    }

    final class k extends okhttp3.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final boolean f93855b;

        /* renamed from: c  reason: collision with root package name */
        final int f93856c;

        /* renamed from: d  reason: collision with root package name */
        final int f93857d;

        k(boolean z10, int i10, int i11) {
            super("OkHttp %s ping %08x%08x", e.this.f93801d, Integer.valueOf(i10), Integer.valueOf(i11));
            this.f93855b = z10;
            this.f93856c = i10;
            this.f93857d = i11;
        }

        public void l() {
            e.this.H1(this.f93855b, this.f93856c, this.f93857d);
        }
    }

    class l extends okhttp3.internal.b implements f.b {

        /* renamed from: b  reason: collision with root package name */
        final f f93859b;

        class a extends okhttp3.internal.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ g f93861b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, g gVar) {
                super(str, objArr);
                this.f93861b = gVar;
            }

            public void l() {
                try {
                    e.this.f93799b.e(this.f93861b);
                } catch (IOException e10) {
                    okhttp3.internal.platform.k m10 = okhttp3.internal.platform.k.m();
                    m10.u(4, "Http2Connection.Listener failure for " + e.this.f93801d, e10);
                    try {
                        this.f93861b.f(ErrorCode.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        class b extends okhttp3.internal.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f93863b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ k f93864c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(String str, Object[] objArr, boolean z10, k kVar) {
                super(str, objArr);
                this.f93863b = z10;
                this.f93864c = kVar;
            }

            public void l() {
                l.this.m(this.f93863b, this.f93864c);
            }
        }

        class c extends okhttp3.internal.b {
            c(String str, Object... objArr) {
                super(str, objArr);
            }

            public void l() {
                e eVar = e.this;
                eVar.f93799b.d(eVar);
            }
        }

        l(f fVar) {
            super("OkHttp %s", e.this.f93801d);
            this.f93859b = fVar;
        }

        public void a(boolean z10, k kVar) {
            try {
                e.this.f93805h.execute(new b("OkHttp %s ACK Settings", new Object[]{e.this.f93801d}, z10, kVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0072, code lost:
            r0.s(r13);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0075, code lost:
            if (r10 == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0077, code lost:
            r0.r();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(boolean r10, int r11, int r12, java.util.List<okhttp3.internal.http2.a> r13) {
            /*
                r9 = this;
                okhttp3.internal.http2.e r12 = okhttp3.internal.http2.e.this
                boolean r12 = r12.l0(r11)
                if (r12 == 0) goto L_0x000e
                okhttp3.internal.http2.e r12 = okhttp3.internal.http2.e.this
                r12.R(r11, r13, r10)
                return
            L_0x000e:
                okhttp3.internal.http2.e r12 = okhttp3.internal.http2.e.this
                monitor-enter(r12)
                okhttp3.internal.http2.e r0 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x007b }
                okhttp3.internal.http2.g r0 = r0.C(r11)     // Catch:{ all -> 0x007b }
                if (r0 != 0) goto L_0x0071
                okhttp3.internal.http2.e r0 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x007b }
                boolean r0 = r0.f93804g     // Catch:{ all -> 0x007b }
                if (r0 == 0) goto L_0x0023
                monitor-exit(r12)     // Catch:{ all -> 0x007b }
                return
            L_0x0023:
                okhttp3.internal.http2.e r0 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x007b }
                int r1 = r0.f93802e     // Catch:{ all -> 0x007b }
                if (r11 > r1) goto L_0x002b
                monitor-exit(r12)     // Catch:{ all -> 0x007b }
                return
            L_0x002b:
                int r1 = r11 % 2
                int r0 = r0.f93803f     // Catch:{ all -> 0x007b }
                r2 = 2
                int r0 = r0 % r2
                if (r1 != r0) goto L_0x0035
                monitor-exit(r12)     // Catch:{ all -> 0x007b }
                return
            L_0x0035:
                okhttp3.u r8 = okhttp3.internal.c.I(r13)     // Catch:{ all -> 0x007b }
                okhttp3.internal.http2.g r13 = new okhttp3.internal.http2.g     // Catch:{ all -> 0x007b }
                okhttp3.internal.http2.e r5 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x007b }
                r6 = 0
                r3 = r13
                r4 = r11
                r7 = r10
                r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x007b }
                okhttp3.internal.http2.e r10 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x007b }
                r10.f93802e = r11     // Catch:{ all -> 0x007b }
                java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r10 = r10.f93800c     // Catch:{ all -> 0x007b }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x007b }
                r10.put(r0, r13)     // Catch:{ all -> 0x007b }
                java.util.concurrent.ExecutorService r10 = okhttp3.internal.http2.e.E     // Catch:{ all -> 0x007b }
                okhttp3.internal.http2.e$l$a r0 = new okhttp3.internal.http2.e$l$a     // Catch:{ all -> 0x007b }
                java.lang.String r1 = "OkHttp %s stream %d"
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x007b }
                okhttp3.internal.http2.e r3 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x007b }
                java.lang.String r3 = r3.f93801d     // Catch:{ all -> 0x007b }
                r4 = 0
                r2[r4] = r3     // Catch:{ all -> 0x007b }
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x007b }
                r3 = 1
                r2[r3] = r11     // Catch:{ all -> 0x007b }
                r0.<init>(r1, r2, r13)     // Catch:{ all -> 0x007b }
                r10.execute(r0)     // Catch:{ all -> 0x007b }
                monitor-exit(r12)     // Catch:{ all -> 0x007b }
                return
            L_0x0071:
                monitor-exit(r12)     // Catch:{ all -> 0x007b }
                r0.s(r13)
                if (r10 == 0) goto L_0x007a
                r0.r()
            L_0x007a:
                return
            L_0x007b:
                r10 = move-exception
                monitor-exit(r12)     // Catch:{ all -> 0x007b }
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.l.b(boolean, int, int, java.util.List):void");
        }

        public void c(int i10, long j10) {
            e eVar = e.this;
            if (i10 == 0) {
                synchronized (eVar) {
                    e eVar2 = e.this;
                    eVar2.f93816s += j10;
                    eVar2.notifyAll();
                }
                return;
            }
            g C = eVar.C(i10);
            if (C != null) {
                synchronized (C) {
                    C.c(j10);
                }
            }
        }

        public void d(int i10, String str, ByteString byteString, String str2, int i11, long j10) {
        }

        public void e(int i10, int i11, List<a> list) {
            e.this.U(i11, list);
        }

        public void f() {
        }

        public void g(boolean z10, int i10, okio.e eVar, int i11) throws IOException {
            if (e.this.l0(i10)) {
                e.this.O(i10, eVar, i11, z10);
                return;
            }
            g C = e.this.C(i10);
            if (C == null) {
                e.this.j2(i10, ErrorCode.PROTOCOL_ERROR);
                long j10 = (long) i11;
                e.this.l1(j10);
                eVar.skip(j10);
                return;
            }
            C.q(eVar, i11);
            if (z10) {
                C.r();
            }
        }

        public void h(boolean z10, int i10, int i11) {
            if (z10) {
                synchronized (e.this) {
                    if (i10 == 1) {
                        try {
                            e.e(e.this);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } else if (i10 == 2) {
                        e.r(e.this);
                    } else if (i10 == 3) {
                        e.x(e.this);
                        e.this.notifyAll();
                    }
                }
                return;
            }
            try {
                e.this.f93805h.execute(new k(true, i10, i11));
            } catch (RejectedExecutionException unused) {
            }
        }

        public void i(int i10, int i11, int i12, boolean z10) {
        }

        public void j(int i10, ErrorCode errorCode) {
            if (e.this.l0(i10)) {
                e.this.b0(i10, errorCode);
                return;
            }
            g x02 = e.this.x0(i10);
            if (x02 != null) {
                x02.t(errorCode);
            }
        }

        public void k(int i10, ErrorCode errorCode, ByteString byteString) {
            g[] gVarArr;
            byteString.size();
            synchronized (e.this) {
                gVarArr = (g[]) e.this.f93800c.values().toArray(new g[e.this.f93800c.size()]);
                boolean unused = e.this.f93804g = true;
            }
            for (g gVar : gVarArr) {
                if (gVar.k() > i10 && gVar.n()) {
                    gVar.t(ErrorCode.REFUSED_STREAM);
                    e.this.x0(gVar.k());
                }
            }
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r0 = okhttp3.internal.http2.ErrorCode.PROTOCOL_ERROR;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
            r4.f93860c.z(r0, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x002c, code lost:
            r2 = th;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x001f */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void l() {
            /*
                r4 = this;
                okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.INTERNAL_ERROR
                okhttp3.internal.http2.f r1 = r4.f93859b     // Catch:{ IOException -> 0x001e, all -> 0x001b }
                r1.e(r4)     // Catch:{ IOException -> 0x001e, all -> 0x001b }
            L_0x0007:
                okhttp3.internal.http2.f r1 = r4.f93859b     // Catch:{ IOException -> 0x001e, all -> 0x001b }
                r2 = 0
                boolean r1 = r1.c(r2, r4)     // Catch:{ IOException -> 0x001e, all -> 0x001b }
                if (r1 == 0) goto L_0x0011
                goto L_0x0007
            L_0x0011:
                okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.NO_ERROR     // Catch:{ IOException -> 0x001e, all -> 0x001b }
                okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.CANCEL     // Catch:{ IOException -> 0x001f }
                okhttp3.internal.http2.e r2 = okhttp3.internal.http2.e.this     // Catch:{ IOException -> 0x0026 }
                r2.z(r1, r0)     // Catch:{ IOException -> 0x0026 }
                goto L_0x0026
            L_0x001b:
                r2 = move-exception
                r1 = r0
                goto L_0x002d
            L_0x001e:
                r1 = r0
            L_0x001f:
                okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.PROTOCOL_ERROR     // Catch:{ all -> 0x002c }
                okhttp3.internal.http2.e r1 = okhttp3.internal.http2.e.this     // Catch:{ IOException -> 0x0026 }
                r1.z(r0, r0)     // Catch:{ IOException -> 0x0026 }
            L_0x0026:
                okhttp3.internal.http2.f r0 = r4.f93859b
                okhttp3.internal.c.g(r0)
                return
            L_0x002c:
                r2 = move-exception
            L_0x002d:
                okhttp3.internal.http2.e r3 = okhttp3.internal.http2.e.this     // Catch:{ IOException -> 0x0032 }
                r3.z(r1, r0)     // Catch:{ IOException -> 0x0032 }
            L_0x0032:
                okhttp3.internal.http2.f r0 = r4.f93859b
                okhttp3.internal.c.g(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.l.l():void");
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:2|3|7|17|18|19|20|21) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0061 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void m(boolean r6, okhttp3.internal.http2.k r7) {
            /*
                r5 = this;
                okhttp3.internal.http2.e r0 = okhttp3.internal.http2.e.this
                okhttp3.internal.http2.h r0 = r0.f93820w
                monitor-enter(r0)
                okhttp3.internal.http2.e r1 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0096 }
                monitor-enter(r1)     // Catch:{ all -> 0x0096 }
                okhttp3.internal.http2.e r2 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.k r2 = r2.f93818u     // Catch:{ all -> 0x0093 }
                int r2 = r2.e()     // Catch:{ all -> 0x0093 }
                if (r6 == 0) goto L_0x0019
                okhttp3.internal.http2.e r6 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.k r6 = r6.f93818u     // Catch:{ all -> 0x0093 }
                r6.a()     // Catch:{ all -> 0x0093 }
            L_0x0019:
                okhttp3.internal.http2.e r6 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.k r6 = r6.f93818u     // Catch:{ all -> 0x0093 }
                r6.j(r7)     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.e r6 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.k r6 = r6.f93818u     // Catch:{ all -> 0x0093 }
                int r6 = r6.e()     // Catch:{ all -> 0x0093 }
                r7 = -1
                r3 = 0
                if (r6 == r7) goto L_0x0054
                if (r6 == r2) goto L_0x0054
                int r6 = r6 - r2
                long r6 = (long) r6     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.e r2 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r2 = r2.f93800c     // Catch:{ all -> 0x0093 }
                boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0093 }
                if (r2 != 0) goto L_0x0056
                okhttp3.internal.http2.e r2 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r2 = r2.f93800c     // Catch:{ all -> 0x0093 }
                java.util.Collection r2 = r2.values()     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.e r3 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0093 }
                java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r3 = r3.f93800c     // Catch:{ all -> 0x0093 }
                int r3 = r3.size()     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.g[] r3 = new okhttp3.internal.http2.g[r3]     // Catch:{ all -> 0x0093 }
                java.lang.Object[] r2 = r2.toArray(r3)     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.g[] r2 = (okhttp3.internal.http2.g[]) r2     // Catch:{ all -> 0x0093 }
                r3 = r2
                goto L_0x0056
            L_0x0054:
                r6 = 0
            L_0x0056:
                monitor-exit(r1)     // Catch:{ all -> 0x0093 }
                okhttp3.internal.http2.e r1 = okhttp3.internal.http2.e.this     // Catch:{ IOException -> 0x0061 }
                okhttp3.internal.http2.h r2 = r1.f93820w     // Catch:{ IOException -> 0x0061 }
                okhttp3.internal.http2.k r1 = r1.f93818u     // Catch:{ IOException -> 0x0061 }
                r2.a(r1)     // Catch:{ IOException -> 0x0061 }
                goto L_0x0066
            L_0x0061:
                okhttp3.internal.http2.e r1 = okhttp3.internal.http2.e.this     // Catch:{ all -> 0x0096 }
                r1.A()     // Catch:{ all -> 0x0096 }
            L_0x0066:
                monitor-exit(r0)     // Catch:{ all -> 0x0096 }
                r0 = 0
                if (r3 == 0) goto L_0x007b
                int r1 = r3.length
                r2 = r0
            L_0x006c:
                if (r2 >= r1) goto L_0x007b
                r4 = r3[r2]
                monitor-enter(r4)
                r4.c(r6)     // Catch:{ all -> 0x0078 }
                monitor-exit(r4)     // Catch:{ all -> 0x0078 }
                int r2 = r2 + 1
                goto L_0x006c
            L_0x0078:
                r6 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x0078 }
                throw r6
            L_0x007b:
                java.util.concurrent.ExecutorService r6 = okhttp3.internal.http2.e.E
                okhttp3.internal.http2.e$l$c r7 = new okhttp3.internal.http2.e$l$c
                java.lang.String r1 = "OkHttp %s settings"
                r2 = 1
                java.lang.Object[] r2 = new java.lang.Object[r2]
                okhttp3.internal.http2.e r3 = okhttp3.internal.http2.e.this
                java.lang.String r3 = r3.f93801d
                r2[r0] = r3
                r7.<init>(r1, r2)
                r6.execute(r7)
                return
            L_0x0093:
                r6 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x0093 }
                throw r6     // Catch:{ all -> 0x0096 }
            L_0x0096:
                r6 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0096 }
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.l.m(boolean, okhttp3.internal.http2.k):void");
        }
    }

    e(h hVar) {
        h hVar2 = hVar;
        k kVar = new k();
        this.f93818u = kVar;
        this.f93822y = new LinkedHashSet();
        this.f93807j = hVar2.f93850f;
        boolean z10 = hVar2.f93851g;
        this.f93798a = z10;
        this.f93799b = hVar2.f93849e;
        int i10 = z10 ? 1 : 2;
        this.f93803f = i10;
        if (z10) {
            this.f93803f = i10 + 2;
        }
        if (z10) {
            this.f93817t.k(7, 16777216);
        }
        String str = hVar2.f93846b;
        this.f93801d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, okhttp3.internal.c.H(okhttp3.internal.c.s("OkHttp %s Writer", str), false));
        this.f93805h = scheduledThreadPoolExecutor;
        if (hVar2.f93852h != 0) {
            i iVar = new i();
            int i11 = hVar2.f93852h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, (long) i11, (long) i11, TimeUnit.MILLISECONDS);
        }
        this.f93806i = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), okhttp3.internal.c.H(okhttp3.internal.c.s("OkHttp %s Push Observer", str), true));
        kVar.k(7, 65535);
        kVar.k(5, 16384);
        this.f93816s = (long) kVar.e();
        this.f93819v = hVar2.f93845a;
        this.f93820w = new h(hVar2.f93848d, z10);
        this.f93821x = new l(new f(hVar2.f93847c, z10));
    }

    /* access modifiers changed from: private */
    public void A() {
        try {
            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
            z(errorCode, errorCode);
        } catch (IOException unused) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private okhttp3.internal.http2.g I(int r11, java.util.List<okhttp3.internal.http2.a> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            okhttp3.internal.http2.h r7 = r10.f93820w
            monitor-enter(r7)
            monitor-enter(r10)     // Catch:{ all -> 0x0076 }
            int r0 = r10.f93803f     // Catch:{ all -> 0x0073 }
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0013
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch:{ all -> 0x0073 }
            r10.L0(r0)     // Catch:{ all -> 0x0073 }
        L_0x0013:
            boolean r0 = r10.f93804g     // Catch:{ all -> 0x0073 }
            if (r0 != 0) goto L_0x006d
            int r8 = r10.f93803f     // Catch:{ all -> 0x0073 }
            int r0 = r8 + 2
            r10.f93803f = r0     // Catch:{ all -> 0x0073 }
            okhttp3.internal.http2.g r9 = new okhttp3.internal.http2.g     // Catch:{ all -> 0x0073 }
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0073 }
            if (r13 == 0) goto L_0x003a
            long r0 = r10.f93816s     // Catch:{ all -> 0x0073 }
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x003a
            long r0 = r9.f93880b     // Catch:{ all -> 0x0073 }
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r13 = 0
            goto L_0x003b
        L_0x003a:
            r13 = 1
        L_0x003b:
            boolean r0 = r9.o()     // Catch:{ all -> 0x0073 }
            if (r0 == 0) goto L_0x004a
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r0 = r10.f93800c     // Catch:{ all -> 0x0073 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0073 }
            r0.put(r1, r9)     // Catch:{ all -> 0x0073 }
        L_0x004a:
            monitor-exit(r10)     // Catch:{ all -> 0x0073 }
            if (r11 != 0) goto L_0x0053
            okhttp3.internal.http2.h r0 = r10.f93820w     // Catch:{ all -> 0x0076 }
            r0.B(r6, r8, r11, r12)     // Catch:{ all -> 0x0076 }
            goto L_0x005c
        L_0x0053:
            boolean r0 = r10.f93798a     // Catch:{ all -> 0x0076 }
            if (r0 != 0) goto L_0x0065
            okhttp3.internal.http2.h r0 = r10.f93820w     // Catch:{ all -> 0x0076 }
            r0.x(r11, r8, r12)     // Catch:{ all -> 0x0076 }
        L_0x005c:
            monitor-exit(r7)     // Catch:{ all -> 0x0076 }
            if (r13 == 0) goto L_0x0064
            okhttp3.internal.http2.h r11 = r10.f93820w
            r11.flush()
        L_0x0064:
            return r9
        L_0x0065:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0076 }
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch:{ all -> 0x0076 }
            throw r11     // Catch:{ all -> 0x0076 }
        L_0x006d:
            okhttp3.internal.http2.ConnectionShutdownException r11 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch:{ all -> 0x0073 }
            r11.<init>()     // Catch:{ all -> 0x0073 }
            throw r11     // Catch:{ all -> 0x0073 }
        L_0x0073:
            r11 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x0073 }
            throw r11     // Catch:{ all -> 0x0076 }
        L_0x0076:
            r11 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0076 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.I(int, java.util.List, boolean):okhttp3.internal.http2.g");
    }

    private synchronized void P(okhttp3.internal.b bVar) {
        if (!this.f93804g) {
            this.f93806i.execute(bVar);
        }
    }

    static /* synthetic */ long e(e eVar) {
        long j10 = eVar.f93809l;
        eVar.f93809l = 1 + j10;
        return j10;
    }

    static /* synthetic */ long h(e eVar) {
        long j10 = eVar.f93808k;
        eVar.f93808k = 1 + j10;
        return j10;
    }

    static /* synthetic */ long r(e eVar) {
        long j10 = eVar.f93811n;
        eVar.f93811n = 1 + j10;
        return j10;
    }

    static /* synthetic */ long x(e eVar) {
        long j10 = eVar.f93813p;
        eVar.f93813p = 1 + j10;
        return j10;
    }

    public Protocol B() {
        return Protocol.HTTP_2;
    }

    /* access modifiers changed from: package-private */
    public synchronized g C(int i10) {
        return this.f93800c.get(Integer.valueOf(i10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0019, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean D(long r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.f93804g     // Catch:{ all -> 0x001b }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r6)
            return r1
        L_0x0008:
            long r2 = r6.f93811n     // Catch:{ all -> 0x001b }
            long r4 = r6.f93810m     // Catch:{ all -> 0x001b }
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x0018
            long r2 = r6.f93814q     // Catch:{ all -> 0x001b }
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 < 0) goto L_0x0018
            monitor-exit(r6)
            return r1
        L_0x0018:
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x001b:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.D(long):boolean");
    }

    /* access modifiers changed from: package-private */
    public void D0() {
        synchronized (this) {
            long j10 = this.f93811n;
            long j11 = this.f93810m;
            if (j10 >= j11) {
                this.f93810m = j11 + 1;
                this.f93814q = System.nanoTime() + D;
                try {
                    this.f93805h.execute(new c("OkHttp %s ping", this.f93801d));
                } catch (RejectedExecutionException unused) {
                }
            }
        }
    }

    public void E0(k kVar) throws IOException {
        synchronized (this.f93820w) {
            synchronized (this) {
                if (!this.f93804g) {
                    this.f93817t.j(kVar);
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            this.f93820w.z(kVar);
        }
    }

    public synchronized int F() {
        return this.f93818u.f(Integer.MAX_VALUE);
    }

    /* access modifiers changed from: package-private */
    public void H1(boolean z10, int i10, int i11) {
        try {
            this.f93820w.r(z10, i10, i11);
        } catch (IOException unused) {
            A();
        }
    }

    public void L0(ErrorCode errorCode) throws IOException {
        synchronized (this.f93820w) {
            synchronized (this) {
                if (!this.f93804g) {
                    this.f93804g = true;
                    int i10 = this.f93802e;
                    this.f93820w.j(i10, errorCode, okhttp3.internal.c.f93482a);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void L1() throws InterruptedException {
        x1();
        y();
    }

    public g M(List<a> list, boolean z10) throws IOException {
        return I(0, list, z10);
    }

    public synchronized int N() {
        return this.f93800c.size();
    }

    /* access modifiers changed from: package-private */
    public void O(int i10, okio.e eVar, int i11, boolean z10) throws IOException {
        okio.c cVar = new okio.c();
        long j10 = (long) i11;
        eVar.J1(j10);
        eVar.J3(cVar, j10);
        if (cVar.x1() == j10) {
            P(new f("OkHttp %s Push Data[%s]", new Object[]{this.f93801d, Integer.valueOf(i10)}, i10, cVar, i11, z10));
            return;
        }
        throw new IOException(cVar.x1() + " != " + i11);
    }

    /* access modifiers changed from: package-private */
    public void R(int i10, List<a> list, boolean z10) {
        try {
            P(new C0596e("OkHttp %s Push Headers[%s]", new Object[]{this.f93801d, Integer.valueOf(i10)}, i10, list, z10));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* access modifiers changed from: package-private */
    public void U(int i10, List<a> list) {
        synchronized (this) {
            if (this.f93822y.contains(Integer.valueOf(i10))) {
                j2(i10, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f93822y.add(Integer.valueOf(i10));
            try {
                P(new d("OkHttp %s Push Request[%s]", new Object[]{this.f93801d, Integer.valueOf(i10)}, i10, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void W1(int i10, boolean z10, List<a> list) throws IOException {
        this.f93820w.A(z10, i10, list);
    }

    /* access modifiers changed from: package-private */
    public void X1(int i10, ErrorCode errorCode) throws IOException {
        this.f93820w.y(i10, errorCode);
    }

    public void a1() throws IOException {
        g1(true);
    }

    /* access modifiers changed from: package-private */
    public void b0(int i10, ErrorCode errorCode) {
        P(new g("OkHttp %s Push Reset[%s]", new Object[]{this.f93801d, Integer.valueOf(i10)}, i10, errorCode));
    }

    public void close() throws IOException {
        z(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    public g d0(int i10, List<a> list, boolean z10) throws IOException {
        if (!this.f93798a) {
            return I(i10, list, z10);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    public void flush() throws IOException {
        this.f93820w.flush();
    }

    /* access modifiers changed from: package-private */
    public void g1(boolean z10) throws IOException {
        if (z10) {
            this.f93820w.c();
            this.f93820w.z(this.f93817t);
            int e10 = this.f93817t.e();
            if (e10 != 65535) {
                this.f93820w.C(0, (long) (e10 - 65535));
            }
        }
        new Thread(this.f93821x).start();
    }

    /* access modifiers changed from: package-private */
    public void j2(int i10, ErrorCode errorCode) {
        try {
            this.f93805h.execute(new a("OkHttp %s stream %d", new Object[]{this.f93801d, Integer.valueOf(i10)}, i10, errorCode));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* access modifiers changed from: package-private */
    public boolean l0(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    /* access modifiers changed from: package-private */
    public synchronized void l1(long j10) {
        long j11 = this.f93815r + j10;
        this.f93815r = j11;
        if (j11 >= ((long) (this.f93817t.e() / 2))) {
            o2(0, this.f93815r);
            this.f93815r = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public void o2(int i10, long j10) {
        try {
            this.f93805h.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f93801d, Integer.valueOf(i10)}, i10, j10));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:26|27|28) */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f93820w.q());
        r6 = (long) r2;
        r8.f93816s -= r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0064, code lost:
        throw new java.io.InterruptedIOException();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x0058 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v1(int r9, boolean r10, okio.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L_0x000d
            okhttp3.internal.http2.h r12 = r8.f93820w
            r12.e(r10, r9, r11, r3)
            return
        L_0x000d:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0067
            monitor-enter(r8)
        L_0x0012:
            long r4 = r8.f93816s     // Catch:{ InterruptedException -> 0x0058 }
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x0030
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r2 = r8.f93800c     // Catch:{ InterruptedException -> 0x0058 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch:{ InterruptedException -> 0x0058 }
            boolean r2 = r2.containsKey(r4)     // Catch:{ InterruptedException -> 0x0058 }
            if (r2 == 0) goto L_0x0028
            r8.wait()     // Catch:{ InterruptedException -> 0x0058 }
            goto L_0x0012
        L_0x0028:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ InterruptedException -> 0x0058 }
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch:{ InterruptedException -> 0x0058 }
            throw r9     // Catch:{ InterruptedException -> 0x0058 }
        L_0x0030:
            long r4 = java.lang.Math.min(r12, r4)     // Catch:{ all -> 0x0056 }
            int r2 = (int) r4     // Catch:{ all -> 0x0056 }
            okhttp3.internal.http2.h r4 = r8.f93820w     // Catch:{ all -> 0x0056 }
            int r4 = r4.q()     // Catch:{ all -> 0x0056 }
            int r2 = java.lang.Math.min(r2, r4)     // Catch:{ all -> 0x0056 }
            long r4 = r8.f93816s     // Catch:{ all -> 0x0056 }
            long r6 = (long) r2     // Catch:{ all -> 0x0056 }
            long r4 = r4 - r6
            r8.f93816s = r4     // Catch:{ all -> 0x0056 }
            monitor-exit(r8)     // Catch:{ all -> 0x0056 }
            long r12 = r12 - r6
            okhttp3.internal.http2.h r4 = r8.f93820w
            if (r10 == 0) goto L_0x0051
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x0051
            r5 = 1
            goto L_0x0052
        L_0x0051:
            r5 = r3
        L_0x0052:
            r4.e(r5, r9, r11, r2)
            goto L_0x000d
        L_0x0056:
            r9 = move-exception
            goto L_0x0065
        L_0x0058:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0056 }
            r9.interrupt()     // Catch:{ all -> 0x0056 }
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch:{ all -> 0x0056 }
            r9.<init>()     // Catch:{ all -> 0x0056 }
            throw r9     // Catch:{ all -> 0x0056 }
        L_0x0065:
            monitor-exit(r8)     // Catch:{ all -> 0x0056 }
            throw r9
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.v1(int, boolean, okio.c, long):void");
    }

    /* access modifiers changed from: package-private */
    public synchronized g x0(int i10) {
        g remove;
        remove = this.f93800c.remove(Integer.valueOf(i10));
        notifyAll();
        return remove;
    }

    /* access modifiers changed from: package-private */
    public void x1() {
        synchronized (this) {
            this.f93812o++;
        }
        H1(false, 3, 1330343787);
    }

    /* access modifiers changed from: package-private */
    public synchronized void y() throws InterruptedException {
        while (this.f93813p < this.f93812o) {
            wait();
        }
    }

    /* access modifiers changed from: package-private */
    public void z(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        g[] gVarArr = null;
        try {
            L0(errorCode);
            e = null;
        } catch (IOException e10) {
            e = e10;
        }
        synchronized (this) {
            if (!this.f93800c.isEmpty()) {
                gVarArr = (g[]) this.f93800c.values().toArray(new g[this.f93800c.size()]);
                this.f93800c.clear();
            }
        }
        if (gVarArr != null) {
            for (g f10 : gVarArr) {
                try {
                    f10.f(errorCode2);
                } catch (IOException e11) {
                    if (e != null) {
                        e = e11;
                    }
                }
            }
        }
        try {
            this.f93820w.close();
        } catch (IOException e12) {
            if (e == null) {
                e = e12;
            }
        }
        try {
            this.f93819v.close();
        } catch (IOException e13) {
            e = e13;
        }
        this.f93805h.shutdown();
        this.f93806i.shutdown();
        if (e != null) {
            throw e;
        }
    }
}
