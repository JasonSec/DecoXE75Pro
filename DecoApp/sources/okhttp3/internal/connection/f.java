package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.f0;
import okhttp3.internal.connection.e;
import okhttp3.internal.http.c;
import okhttp3.k;
import okhttp3.r;
import okhttp3.w;
import okhttp3.z;

public final class f {

    /* renamed from: o  reason: collision with root package name */
    static final /* synthetic */ boolean f93629o = false;

    /* renamed from: a  reason: collision with root package name */
    public final okhttp3.a f93630a;

    /* renamed from: b  reason: collision with root package name */
    private e.a f93631b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f93632c;

    /* renamed from: d  reason: collision with root package name */
    private final k f93633d;

    /* renamed from: e  reason: collision with root package name */
    public final okhttp3.e f93634e;

    /* renamed from: f  reason: collision with root package name */
    public final r f93635f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f93636g;

    /* renamed from: h  reason: collision with root package name */
    private final e f93637h;

    /* renamed from: i  reason: collision with root package name */
    private int f93638i;

    /* renamed from: j  reason: collision with root package name */
    private c f93639j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f93640k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f93641l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f93642m;

    /* renamed from: n  reason: collision with root package name */
    private c f93643n;

    public static final class a extends WeakReference<f> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f93644a;

        a(f fVar, Object obj) {
            super(fVar);
            this.f93644a = obj;
        }
    }

    public f(k kVar, okhttp3.a aVar, okhttp3.e eVar, r rVar, Object obj) {
        this.f93633d = kVar;
        this.f93630a = aVar;
        this.f93634e = eVar;
        this.f93635f = rVar;
        this.f93637h = new e(aVar, p(), eVar, rVar);
        this.f93636g = obj;
    }

    private Socket e(boolean z10, boolean z11, boolean z12) {
        Socket socket;
        if (z12) {
            this.f93643n = null;
        }
        if (z11) {
            this.f93641l = true;
        }
        c cVar = this.f93639j;
        if (cVar == null) {
            return null;
        }
        if (z10) {
            cVar.f93611k = true;
        }
        if (this.f93643n != null) {
            return null;
        }
        if (!this.f93641l && !cVar.f93611k) {
            return null;
        }
        l(cVar);
        if (this.f93639j.f93614n.isEmpty()) {
            this.f93639j.f93615o = System.nanoTime();
            if (okhttp3.internal.a.f93480a.e(this.f93633d, this.f93639j)) {
                socket = this.f93639j.c();
                this.f93639j = null;
                return socket;
            }
        }
        socket = null;
        this.f93639j = null;
        return socket;
    }

    private c f(int i10, int i11, int i12, int i13, boolean z10) throws IOException {
        c cVar;
        Socket n10;
        c cVar2;
        Socket socket;
        boolean z11;
        f0 f0Var;
        boolean z12;
        e.a aVar;
        synchronized (this.f93633d) {
            if (this.f93641l) {
                throw new IllegalStateException("released");
            } else if (this.f93643n != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.f93642m) {
                cVar = this.f93639j;
                n10 = n();
                cVar2 = this.f93639j;
                socket = null;
                if (cVar2 != null) {
                    cVar = null;
                } else {
                    cVar2 = null;
                }
                if (!this.f93640k) {
                    cVar = null;
                }
                if (cVar2 == null) {
                    okhttp3.internal.a.f93480a.h(this.f93633d, this.f93630a, this, (f0) null);
                    c cVar3 = this.f93639j;
                    if (cVar3 != null) {
                        z11 = true;
                        cVar2 = cVar3;
                        f0Var = null;
                    } else {
                        f0Var = this.f93632c;
                    }
                } else {
                    f0Var = null;
                }
                z11 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        okhttp3.internal.c.i(n10);
        if (cVar != null) {
            this.f93635f.h(this.f93634e, cVar);
        }
        if (z11) {
            this.f93635f.g(this.f93634e, cVar2);
        }
        if (cVar2 != null) {
            this.f93632c = this.f93639j.a();
            return cVar2;
        }
        if (f0Var != null || ((aVar = this.f93631b) != null && aVar.b())) {
            z12 = false;
        } else {
            this.f93631b = this.f93637h.e();
            z12 = true;
        }
        synchronized (this.f93633d) {
            if (!this.f93642m) {
                if (z12) {
                    List<f0> a10 = this.f93631b.a();
                    int size = a10.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            break;
                        }
                        f0 f0Var2 = a10.get(i14);
                        okhttp3.internal.a.f93480a.h(this.f93633d, this.f93630a, this, f0Var2);
                        c cVar4 = this.f93639j;
                        if (cVar4 != null) {
                            this.f93632c = f0Var2;
                            z11 = true;
                            cVar2 = cVar4;
                            break;
                        }
                        i14++;
                    }
                }
                if (!z11) {
                    if (f0Var == null) {
                        f0Var = this.f93631b.c();
                    }
                    this.f93632c = f0Var;
                    this.f93638i = 0;
                    cVar2 = new c(this.f93633d, f0Var);
                    a(cVar2, false);
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z11) {
            this.f93635f.g(this.f93634e, cVar2);
            return cVar2;
        }
        cVar2.g(i10, i11, i12, i13, z10, this.f93634e, this.f93635f);
        p().a(cVar2.a());
        synchronized (this.f93633d) {
            this.f93640k = true;
            okhttp3.internal.a.f93480a.l(this.f93633d, cVar2);
            if (cVar2.p()) {
                socket = okhttp3.internal.a.f93480a.f(this.f93633d, this.f93630a, this);
                cVar2 = this.f93639j;
            }
        }
        okhttp3.internal.c.i(socket);
        this.f93635f.g(this.f93634e, cVar2);
        return cVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        if (r0.o(r9) != false) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private okhttp3.internal.connection.c g(int r4, int r5, int r6, int r7, boolean r8, boolean r9) throws java.io.IOException {
        /*
            r3 = this;
        L_0x0000:
            okhttp3.internal.connection.c r0 = r3.f(r4, r5, r6, r7, r8)
            okhttp3.k r1 = r3.f93633d
            monitor-enter(r1)
            int r2 = r0.f93612l     // Catch:{ all -> 0x001f }
            if (r2 != 0) goto L_0x0013
            boolean r2 = r0.p()     // Catch:{ all -> 0x001f }
            if (r2 != 0) goto L_0x0013
            monitor-exit(r1)     // Catch:{ all -> 0x001f }
            return r0
        L_0x0013:
            monitor-exit(r1)     // Catch:{ all -> 0x001f }
            boolean r1 = r0.o(r9)
            if (r1 != 0) goto L_0x001e
            r3.j()
            goto L_0x0000
        L_0x001e:
            return r0
        L_0x001f:
            r4 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001f }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.f.g(int, int, int, int, boolean, boolean):okhttp3.internal.connection.c");
    }

    private void l(c cVar) {
        int size = cVar.f93614n.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (cVar.f93614n.get(i10).get() == this) {
                cVar.f93614n.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private Socket n() {
        c cVar = this.f93639j;
        if (cVar == null || !cVar.f93611k) {
            return null;
        }
        return e(false, false, true);
    }

    private d p() {
        return okhttp3.internal.a.f93480a.m(this.f93633d);
    }

    public void a(c cVar, boolean z10) {
        if (this.f93639j == null) {
            this.f93639j = cVar;
            this.f93640k = z10;
            cVar.f93614n.add(new a(this, this.f93636g));
            return;
        }
        throw new IllegalStateException();
    }

    public void b() {
        c cVar;
        c cVar2;
        synchronized (this.f93633d) {
            this.f93642m = true;
            cVar = this.f93643n;
            cVar2 = this.f93639j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.f();
        }
    }

    public c c() {
        c cVar;
        synchronized (this.f93633d) {
            cVar = this.f93643n;
        }
        return cVar;
    }

    public synchronized c d() {
        return this.f93639j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.f93631b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h() {
        /*
            r1 = this;
            okhttp3.f0 r0 = r1.f93632c
            if (r0 != 0) goto L_0x0019
            okhttp3.internal.connection.e$a r0 = r1.f93631b
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.b()
            if (r0 != 0) goto L_0x0019
        L_0x000e:
            okhttp3.internal.connection.e r0 = r1.f93637h
            boolean r0 = r0.c()
            if (r0 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.f.h():boolean");
    }

    public c i(z zVar, w.a aVar, boolean z10) {
        try {
            c q10 = g(aVar.g(), aVar.a(), aVar.e(), zVar.x(), zVar.D(), z10).q(zVar, aVar, this);
            synchronized (this.f93633d) {
                this.f93643n = q10;
            }
            return q10;
        } catch (IOException e10) {
            throw new RouteException(e10);
        }
    }

    public void j() {
        c cVar;
        Socket e10;
        synchronized (this.f93633d) {
            cVar = this.f93639j;
            e10 = e(true, false, false);
            if (this.f93639j != null) {
                cVar = null;
            }
        }
        okhttp3.internal.c.i(e10);
        if (cVar != null) {
            this.f93635f.h(this.f93634e, cVar);
        }
    }

    public void k() {
        c cVar;
        Socket e10;
        synchronized (this.f93633d) {
            cVar = this.f93639j;
            e10 = e(false, true, false);
            if (this.f93639j != null) {
                cVar = null;
            }
        }
        okhttp3.internal.c.i(e10);
        if (cVar != null) {
            okhttp3.internal.a.f93480a.p(this.f93634e, (IOException) null);
            this.f93635f.h(this.f93634e, cVar);
            this.f93635f.a(this.f93634e);
        }
    }

    public Socket m(c cVar) {
        if (this.f93643n == null && this.f93639j.f93614n.size() == 1) {
            Socket e10 = e(true, false, false);
            this.f93639j = cVar;
            cVar.f93614n.add(this.f93639j.f93614n.get(0));
            return e10;
        }
        throw new IllegalStateException();
    }

    public f0 o() {
        return this.f93632c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r7 != okhttp3.internal.http2.ErrorCode.CANCEL) goto L_0x001e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void q(java.io.IOException r7) {
        /*
            r6 = this;
            okhttp3.k r0 = r6.f93633d
            monitor-enter(r0)
            boolean r1 = r7 instanceof okhttp3.internal.http2.StreamResetException     // Catch:{ all -> 0x0062 }
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0021
            okhttp3.internal.http2.StreamResetException r7 = (okhttp3.internal.http2.StreamResetException) r7     // Catch:{ all -> 0x0062 }
            okhttp3.internal.http2.ErrorCode r7 = r7.errorCode     // Catch:{ all -> 0x0062 }
            okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch:{ all -> 0x0062 }
            if (r7 != r1) goto L_0x001a
            int r7 = r6.f93638i     // Catch:{ all -> 0x0062 }
            int r7 = r7 + r3
            r6.f93638i = r7     // Catch:{ all -> 0x0062 }
            if (r7 <= r3) goto L_0x0043
            goto L_0x001e
        L_0x001a:
            okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.CANCEL     // Catch:{ all -> 0x0062 }
            if (r7 == r1) goto L_0x0043
        L_0x001e:
            r6.f93632c = r2     // Catch:{ all -> 0x0062 }
            goto L_0x0041
        L_0x0021:
            okhttp3.internal.connection.c r1 = r6.f93639j     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x0043
            boolean r1 = r1.p()     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x002f
            boolean r1 = r7 instanceof okhttp3.internal.http2.ConnectionShutdownException     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x0043
        L_0x002f:
            okhttp3.internal.connection.c r1 = r6.f93639j     // Catch:{ all -> 0x0062 }
            int r1 = r1.f93612l     // Catch:{ all -> 0x0062 }
            if (r1 != 0) goto L_0x0041
            okhttp3.f0 r1 = r6.f93632c     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x001e
            if (r7 == 0) goto L_0x001e
            okhttp3.internal.connection.e r5 = r6.f93637h     // Catch:{ all -> 0x0062 }
            r5.a(r1, r7)     // Catch:{ all -> 0x0062 }
            goto L_0x001e
        L_0x0041:
            r7 = r3
            goto L_0x0044
        L_0x0043:
            r7 = r4
        L_0x0044:
            okhttp3.internal.connection.c r1 = r6.f93639j     // Catch:{ all -> 0x0062 }
            java.net.Socket r7 = r6.e(r7, r4, r3)     // Catch:{ all -> 0x0062 }
            okhttp3.internal.connection.c r3 = r6.f93639j     // Catch:{ all -> 0x0062 }
            if (r3 != 0) goto L_0x0054
            boolean r3 = r6.f93640k     // Catch:{ all -> 0x0062 }
            if (r3 != 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r2 = r1
        L_0x0054:
            monitor-exit(r0)     // Catch:{ all -> 0x0062 }
            okhttp3.internal.c.i(r7)
            if (r2 == 0) goto L_0x0061
            okhttp3.r r7 = r6.f93635f
            okhttp3.e r0 = r6.f93634e
            r7.h(r0, r2)
        L_0x0061:
            return
        L_0x0062:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0062 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.f.q(java.io.IOException):void");
    }

    public void r(boolean z10, c cVar, long j10, IOException iOException) {
        c cVar2;
        Socket e10;
        boolean z11;
        this.f93635f.p(this.f93634e, j10);
        synchronized (this.f93633d) {
            if (cVar != null) {
                if (cVar == this.f93643n) {
                    if (!z10) {
                        this.f93639j.f93612l++;
                    }
                    cVar2 = this.f93639j;
                    e10 = e(z10, false, true);
                    if (this.f93639j != null) {
                        cVar2 = null;
                    }
                    z11 = this.f93641l;
                }
            }
            throw new IllegalStateException("expected " + this.f93643n + " but was " + cVar);
        }
        okhttp3.internal.c.i(e10);
        if (cVar2 != null) {
            this.f93635f.h(this.f93634e, cVar2);
        }
        if (iOException != null) {
            this.f93635f.b(this.f93634e, okhttp3.internal.a.f93480a.p(this.f93634e, iOException));
        } else if (z11) {
            okhttp3.internal.a.f93480a.p(this.f93634e, (IOException) null);
            this.f93635f.a(this.f93634e);
        }
    }

    public String toString() {
        c d10 = d();
        return d10 != null ? d10.toString() : this.f93630a.toString();
    }
}
