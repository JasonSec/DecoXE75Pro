package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.e;
import okhttp3.internal.http2.g;
import okhttp3.internal.ws.a;
import okhttp3.j;
import okhttp3.k;
import okhttp3.r;
import okhttp3.t;
import okhttp3.v;
import okhttp3.w;
import okhttp3.z;
import okio.d;
import okio.o;
import okio.y;

public final class c extends e.j implements j {

    /* renamed from: p  reason: collision with root package name */
    private static final String f93600p = "throw with null exception";

    /* renamed from: q  reason: collision with root package name */
    private static final int f93601q = 21;

    /* renamed from: b  reason: collision with root package name */
    private final k f93602b;

    /* renamed from: c  reason: collision with root package name */
    private final f0 f93603c;

    /* renamed from: d  reason: collision with root package name */
    private Socket f93604d;

    /* renamed from: e  reason: collision with root package name */
    private Socket f93605e;

    /* renamed from: f  reason: collision with root package name */
    private t f93606f;

    /* renamed from: g  reason: collision with root package name */
    private Protocol f93607g;

    /* renamed from: h  reason: collision with root package name */
    private e f93608h;

    /* renamed from: i  reason: collision with root package name */
    private okio.e f93609i;

    /* renamed from: j  reason: collision with root package name */
    private d f93610j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f93611k;

    /* renamed from: l  reason: collision with root package name */
    public int f93612l;

    /* renamed from: m  reason: collision with root package name */
    public int f93613m = 1;

    /* renamed from: n  reason: collision with root package name */
    public final List<Reference<f>> f93614n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    public long f93615o = Long.MAX_VALUE;

    class a extends a.g {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ f f93616d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(boolean z10, okio.e eVar, d dVar, f fVar) {
            super(z10, eVar, dVar);
            this.f93616d = fVar;
        }

        public void close() throws IOException {
            f fVar = this.f93616d;
            fVar.r(true, fVar.c(), -1, (IOException) null);
        }
    }

    public c(k kVar, f0 f0Var) {
        this.f93602b = kVar;
        this.f93603c = f0Var;
    }

    private void h(int i10, int i11, okhttp3.e eVar, r rVar) throws IOException {
        Proxy b10 = this.f93603c.b();
        this.f93604d = (b10.type() == Proxy.Type.DIRECT || b10.type() == Proxy.Type.HTTP) ? this.f93603c.a().j().createSocket() : new Socket(b10);
        rVar.f(eVar, this.f93603c.d(), b10);
        this.f93604d.setSoTimeout(i11);
        try {
            okhttp3.internal.platform.k.m().i(this.f93604d, this.f93603c.d(), i10);
            try {
                this.f93609i = o.d(o.n(this.f93604d));
                this.f93610j = o.c(o.i(this.f93604d));
            } catch (NullPointerException e10) {
                if (f93600p.equals(e10.getMessage())) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f93603c.d());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0135 A[Catch:{ all -> 0x012c }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x013b A[Catch:{ all -> 0x012c }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x013e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(okhttp3.internal.connection.b r8) throws java.io.IOException {
        /*
            r7 = this;
            okhttp3.f0 r0 = r7.f93603c
            okhttp3.a r0 = r0.a()
            javax.net.ssl.SSLSocketFactory r1 = r0.k()
            r2 = 0
            java.net.Socket r3 = r7.f93604d     // Catch:{ AssertionError -> 0x012e }
            okhttp3.v r4 = r0.l()     // Catch:{ AssertionError -> 0x012e }
            java.lang.String r4 = r4.p()     // Catch:{ AssertionError -> 0x012e }
            okhttp3.v r5 = r0.l()     // Catch:{ AssertionError -> 0x012e }
            int r5 = r5.E()     // Catch:{ AssertionError -> 0x012e }
            r6 = 1
            java.net.Socket r1 = r1.createSocket(r3, r4, r5, r6)     // Catch:{ AssertionError -> 0x012e }
            javax.net.ssl.SSLSocket r1 = (javax.net.ssl.SSLSocket) r1     // Catch:{ AssertionError -> 0x012e }
            okhttp3.l r8 = r8.a(r1)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            boolean r3 = r8.f()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            if (r3 == 0) goto L_0x0041
            okhttp3.internal.platform.k r3 = okhttp3.internal.platform.k.m()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.v r4 = r0.l()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r4 = r4.p()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.util.List r5 = r0.f()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r3.h(r1, r4, r5)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
        L_0x0041:
            r1.startHandshake()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            javax.net.ssl.SSLSession r3 = r1.getSession()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.t r4 = okhttp3.t.b(r3)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            javax.net.ssl.HostnameVerifier r5 = r0.e()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.v r6 = r0.l()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r6 = r6.p()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            boolean r3 = r5.verify(r6, r3)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            if (r3 != 0) goto L_0x00d8
            java.util.List r8 = r4.f()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            boolean r2 = r8.isEmpty()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r3 = "Hostname "
            if (r2 != 0) goto L_0x00b6
            r2 = 0
            java.lang.Object r8 = r8.get(r2)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.security.cert.X509Certificate r8 = (java.security.cert.X509Certificate) r8     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            javax.net.ssl.SSLPeerUnverifiedException r2 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r4.<init>()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r4.append(r3)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.v r0 = r0.l()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = r0.p()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r4.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = " not verified:\n    certificate: "
            r4.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = okhttp3.g.d(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r4.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = "\n    DN: "
            r4.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.security.Principal r0 = r8.getSubjectDN()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = r0.getName()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r4.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = "\n    subjectAltNames: "
            r4.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.util.List r8 = okhttp3.internal.tls.e.a(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r4.append(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r8 = r4.toString()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r2.<init>(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            throw r2     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
        L_0x00b6:
            javax.net.ssl.SSLPeerUnverifiedException r8 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r2.<init>()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r2.append(r3)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.v r0 = r0.l()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = r0.p()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r2.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = " not verified (no certificates)"
            r2.append(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = r2.toString()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r8.<init>(r0)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            throw r8     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
        L_0x00d8:
            okhttp3.g r3 = r0.a()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.v r0 = r0.l()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r0 = r0.p()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.util.List r5 = r4.f()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r3.a(r0, r5)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            boolean r8 = r8.f()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            if (r8 == 0) goto L_0x00f9
            okhttp3.internal.platform.k r8 = okhttp3.internal.platform.k.m()     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.lang.String r2 = r8.p(r1)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
        L_0x00f9:
            r7.f93605e = r1     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okio.y r8 = okio.o.n(r1)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okio.e r8 = okio.o.d(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r7.f93609i = r8     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            java.net.Socket r8 = r7.f93605e     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okio.x r8 = okio.o.i(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okio.d r8 = okio.o.c(r8)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r7.f93610j = r8     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            r7.f93606f = r4     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            if (r2 == 0) goto L_0x011a
            okhttp3.Protocol r8 = okhttp3.Protocol.get(r2)     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            goto L_0x011c
        L_0x011a:
            okhttp3.Protocol r8 = okhttp3.Protocol.HTTP_1_1     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
        L_0x011c:
            r7.f93607g = r8     // Catch:{ AssertionError -> 0x0129, all -> 0x0126 }
            okhttp3.internal.platform.k r8 = okhttp3.internal.platform.k.m()
            r8.a(r1)
            return
        L_0x0126:
            r8 = move-exception
            r2 = r1
            goto L_0x013c
        L_0x0129:
            r8 = move-exception
            r2 = r1
            goto L_0x012f
        L_0x012c:
            r8 = move-exception
            goto L_0x013c
        L_0x012e:
            r8 = move-exception
        L_0x012f:
            boolean r0 = okhttp3.internal.c.B(r8)     // Catch:{ all -> 0x012c }
            if (r0 == 0) goto L_0x013b
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x012c }
            r0.<init>(r8)     // Catch:{ all -> 0x012c }
            throw r0     // Catch:{ all -> 0x012c }
        L_0x013b:
            throw r8     // Catch:{ all -> 0x012c }
        L_0x013c:
            if (r2 == 0) goto L_0x0145
            okhttp3.internal.platform.k r0 = okhttp3.internal.platform.k.m()
            r0.a(r2)
        L_0x0145:
            okhttp3.internal.c.i(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.c.i(okhttp3.internal.connection.b):void");
    }

    private void j(int i10, int i11, int i12, okhttp3.e eVar, r rVar) throws IOException {
        b0 l10 = l();
        v k10 = l10.k();
        int i13 = 0;
        while (i13 < 21) {
            h(i10, i11, eVar, rVar);
            l10 = k(i11, i12, l10, k10);
            if (l10 != null) {
                okhttp3.internal.c.i(this.f93604d);
                this.f93604d = null;
                this.f93610j = null;
                this.f93609i = null;
                rVar.d(eVar, this.f93603c.d(), this.f93603c.b(), (Protocol) null);
                i13++;
            } else {
                return;
            }
        }
    }

    private b0 k(int i10, int i11, b0 b0Var, v vVar) throws IOException {
        String str = "CONNECT " + okhttp3.internal.c.t(vVar, true) + " HTTP/1.1";
        while (true) {
            okhttp3.internal.http1.a aVar = new okhttp3.internal.http1.a((z) null, (f) null, this.f93609i, this.f93610j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f93609i.timeout().i((long) i10, timeUnit);
            this.f93610j.timeout().i((long) i11, timeUnit);
            aVar.p(b0Var.e(), str);
            aVar.a();
            d0 c10 = aVar.e(false).q(b0Var).c();
            long b10 = okhttp3.internal.http.e.b(c10);
            if (b10 == -1) {
                b10 = 0;
            }
            y l10 = aVar.l(b10);
            okhttp3.internal.c.E(l10, Integer.MAX_VALUE, timeUnit);
            l10.close();
            int h10 = c10.h();
            if (h10 != 200) {
                if (h10 == 407) {
                    b0 a10 = this.f93603c.a().h().a(this.f93603c, c10);
                    if (a10 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(c10.l("Connection"))) {
                        return a10;
                    } else {
                        b0Var = a10;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + c10.h());
                }
            } else if (this.f93609i.buffer().v2() && this.f93610j.buffer().v2()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    private b0 l() throws IOException {
        b0 b10 = new b0.a().s(this.f93603c.a().l()).j("CONNECT", (c0) null).h("Host", okhttp3.internal.c.t(this.f93603c.a().l(), true)).h("Proxy-Connection", "Keep-Alive").h("User-Agent", okhttp3.internal.d.a()).b();
        b0 a10 = this.f93603c.a().h().a(this.f93603c, new d0.a().q(b10).n(Protocol.HTTP_1_1).g(407).k("Preemptive Authenticate").b(okhttp3.internal.c.f93484c).r(-1).o(-1).i("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return a10 != null ? a10 : b10;
    }

    private void m(b bVar, int i10, okhttp3.e eVar, r rVar) throws IOException {
        if (this.f93603c.a().k() == null) {
            List<Protocol> f10 = this.f93603c.a().f();
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (f10.contains(protocol)) {
                this.f93605e = this.f93604d;
                this.f93607g = protocol;
                s(i10);
                return;
            }
            this.f93605e = this.f93604d;
            this.f93607g = Protocol.HTTP_1_1;
            return;
        }
        rVar.u(eVar);
        i(bVar);
        rVar.t(eVar, this.f93606f);
        if (this.f93607g == Protocol.HTTP_2) {
            s(i10);
        }
    }

    private void s(int i10) throws IOException {
        this.f93605e.setSoTimeout(0);
        e a10 = new e.h(true).f(this.f93605e, this.f93603c.a().l().p(), this.f93609i, this.f93610j).b(this).c(i10).a();
        this.f93608h = a10;
        a10.a1();
    }

    public static c u(k kVar, f0 f0Var, Socket socket, long j10) {
        c cVar = new c(kVar, f0Var);
        cVar.f93605e = socket;
        cVar.f93615o = j10;
        return cVar;
    }

    public f0 a() {
        return this.f93603c;
    }

    public t b() {
        return this.f93606f;
    }

    public Socket c() {
        return this.f93605e;
    }

    public void d(e eVar) {
        synchronized (this.f93602b) {
            this.f93613m = eVar.F();
        }
    }

    public void e(g gVar) throws IOException {
        gVar.f(ErrorCode.REFUSED_STREAM);
    }

    public void f() {
        okhttp3.internal.c.i(this.f93604d);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0090 A[Catch:{ IOException -> 0x00f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0135  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(int r17, int r18, int r19, int r20, boolean r21, okhttp3.e r22, okhttp3.r r23) {
        /*
            r16 = this;
            r7 = r16
            r8 = r22
            r9 = r23
            okhttp3.Protocol r0 = r7.f93607g
            if (r0 != 0) goto L_0x0150
            okhttp3.f0 r0 = r7.f93603c
            okhttp3.a r0 = r0.a()
            java.util.List r0 = r0.b()
            okhttp3.internal.connection.b r10 = new okhttp3.internal.connection.b
            r10.<init>(r0)
            okhttp3.f0 r1 = r7.f93603c
            okhttp3.a r1 = r1.a()
            javax.net.ssl.SSLSocketFactory r1 = r1.k()
            if (r1 != 0) goto L_0x0074
            okhttp3.l r1 = okhttp3.l.f94087j
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0067
            okhttp3.f0 r0 = r7.f93603c
            okhttp3.a r0 = r0.a()
            okhttp3.v r0 = r0.l()
            java.lang.String r0 = r0.p()
            okhttp3.internal.platform.k r1 = okhttp3.internal.platform.k.m()
            boolean r1 = r1.s(r0)
            if (r1 == 0) goto L_0x0046
            goto L_0x0086
        L_0x0046:
            okhttp3.internal.connection.RouteException r1 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "CLEARTEXT communication to "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = " not permitted by network security policy"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            r1.<init>(r2)
            throw r1
        L_0x0067:
            okhttp3.internal.connection.RouteException r0 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "CLEARTEXT communication not enabled for client"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x0074:
            okhttp3.f0 r0 = r7.f93603c
            okhttp3.a r0 = r0.a()
            java.util.List r0 = r0.f()
            okhttp3.Protocol r1 = okhttp3.Protocol.H2_PRIOR_KNOWLEDGE
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L_0x0143
        L_0x0086:
            r11 = 0
            r12 = r11
        L_0x0088:
            okhttp3.f0 r0 = r7.f93603c     // Catch:{ IOException -> 0x00f9 }
            boolean r0 = r0.c()     // Catch:{ IOException -> 0x00f9 }
            if (r0 == 0) goto L_0x00a9
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r22
            r6 = r23
            r1.j(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x00f9 }
            java.net.Socket r0 = r7.f93604d     // Catch:{ IOException -> 0x00f9 }
            if (r0 != 0) goto L_0x00a4
            goto L_0x00c6
        L_0x00a4:
            r13 = r17
            r14 = r18
            goto L_0x00b0
        L_0x00a9:
            r13 = r17
            r14 = r18
            r7.h(r13, r14, r8, r9)     // Catch:{ IOException -> 0x00f7 }
        L_0x00b0:
            r15 = r20
            r7.m(r10, r15, r8, r9)     // Catch:{ IOException -> 0x00f5 }
            okhttp3.f0 r0 = r7.f93603c     // Catch:{ IOException -> 0x00f5 }
            java.net.InetSocketAddress r0 = r0.d()     // Catch:{ IOException -> 0x00f5 }
            okhttp3.f0 r1 = r7.f93603c     // Catch:{ IOException -> 0x00f5 }
            java.net.Proxy r1 = r1.b()     // Catch:{ IOException -> 0x00f5 }
            okhttp3.Protocol r2 = r7.f93607g     // Catch:{ IOException -> 0x00f5 }
            r9.d(r8, r0, r1, r2)     // Catch:{ IOException -> 0x00f5 }
        L_0x00c6:
            okhttp3.f0 r0 = r7.f93603c
            boolean r0 = r0.c()
            if (r0 == 0) goto L_0x00e0
            java.net.Socket r0 = r7.f93604d
            if (r0 == 0) goto L_0x00d3
            goto L_0x00e0
        L_0x00d3:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r1 = "Too many tunnel connections attempted: 21"
            r0.<init>(r1)
            okhttp3.internal.connection.RouteException r1 = new okhttp3.internal.connection.RouteException
            r1.<init>(r0)
            throw r1
        L_0x00e0:
            okhttp3.internal.http2.e r0 = r7.f93608h
            if (r0 == 0) goto L_0x00f4
            okhttp3.k r1 = r7.f93602b
            monitor-enter(r1)
            okhttp3.internal.http2.e r0 = r7.f93608h     // Catch:{ all -> 0x00f1 }
            int r0 = r0.F()     // Catch:{ all -> 0x00f1 }
            r7.f93613m = r0     // Catch:{ all -> 0x00f1 }
            monitor-exit(r1)     // Catch:{ all -> 0x00f1 }
            goto L_0x00f4
        L_0x00f1:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00f1 }
            throw r0
        L_0x00f4:
            return
        L_0x00f5:
            r0 = move-exception
            goto L_0x0100
        L_0x00f7:
            r0 = move-exception
            goto L_0x00fe
        L_0x00f9:
            r0 = move-exception
            r13 = r17
            r14 = r18
        L_0x00fe:
            r15 = r20
        L_0x0100:
            java.net.Socket r1 = r7.f93605e
            okhttp3.internal.c.i(r1)
            java.net.Socket r1 = r7.f93604d
            okhttp3.internal.c.i(r1)
            r7.f93605e = r11
            r7.f93604d = r11
            r7.f93609i = r11
            r7.f93610j = r11
            r7.f93606f = r11
            r7.f93607g = r11
            r7.f93608h = r11
            okhttp3.f0 r1 = r7.f93603c
            java.net.InetSocketAddress r3 = r1.d()
            okhttp3.f0 r1 = r7.f93603c
            java.net.Proxy r4 = r1.b()
            r5 = 0
            r1 = r23
            r2 = r22
            r6 = r0
            r1.e(r2, r3, r4, r5, r6)
            if (r12 != 0) goto L_0x0135
            okhttp3.internal.connection.RouteException r12 = new okhttp3.internal.connection.RouteException
            r12.<init>(r0)
            goto L_0x0138
        L_0x0135:
            r12.addConnectException(r0)
        L_0x0138:
            if (r21 == 0) goto L_0x0142
            boolean r0 = r10.b(r0)
            if (r0 == 0) goto L_0x0142
            goto L_0x0088
        L_0x0142:
            throw r12
        L_0x0143:
            okhttp3.internal.connection.RouteException r0 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x0150:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "already connected"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.c.g(int, int, int, int, boolean, okhttp3.e, okhttp3.r):void");
    }

    public boolean n(okhttp3.a aVar, @Nullable f0 f0Var) {
        if (this.f93614n.size() >= this.f93613m || this.f93611k || !okhttp3.internal.a.f93480a.g(this.f93603c.a(), aVar)) {
            return false;
        }
        if (aVar.l().p().equals(a().a().l().p())) {
            return true;
        }
        if (this.f93608h == null || f0Var == null || f0Var.b().type() != Proxy.Type.DIRECT || this.f93603c.b().type() != Proxy.Type.DIRECT || !this.f93603c.d().equals(f0Var.d()) || f0Var.a().e() != okhttp3.internal.tls.e.f93982a || !t(aVar.l())) {
            return false;
        }
        try {
            aVar.a().a(aVar.l().p(), b().f());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean o(boolean z10) {
        int soTimeout;
        if (this.f93605e.isClosed() || this.f93605e.isInputShutdown() || this.f93605e.isOutputShutdown()) {
            return false;
        }
        e eVar = this.f93608h;
        if (eVar != null) {
            return eVar.D(System.nanoTime());
        }
        if (z10) {
            try {
                soTimeout = this.f93605e.getSoTimeout();
                this.f93605e.setSoTimeout(1);
                if (this.f93609i.v2()) {
                    this.f93605e.setSoTimeout(soTimeout);
                    return false;
                }
                this.f93605e.setSoTimeout(soTimeout);
                return true;
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            } catch (Throwable th2) {
                this.f93605e.setSoTimeout(soTimeout);
                throw th2;
            }
        }
        return true;
    }

    public boolean p() {
        return this.f93608h != null;
    }

    public Protocol protocol() {
        return this.f93607g;
    }

    public okhttp3.internal.http.c q(z zVar, w.a aVar, f fVar) throws SocketException {
        if (this.f93608h != null) {
            return new okhttp3.internal.http2.d(zVar, aVar, fVar, this.f93608h);
        }
        this.f93605e.setSoTimeout(aVar.a());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f93609i.timeout().i((long) aVar.a(), timeUnit);
        this.f93610j.timeout().i((long) aVar.e(), timeUnit);
        return new okhttp3.internal.http1.a(zVar, fVar, this.f93609i, this.f93610j);
    }

    public a.g r(f fVar) {
        return new a(true, this.f93609i, this.f93610j, fVar);
    }

    public boolean t(v vVar) {
        if (vVar.E() != this.f93603c.a().l().E()) {
            return false;
        }
        if (!vVar.p().equals(this.f93603c.a().l().p())) {
            return this.f93606f != null && okhttp3.internal.tls.e.f93982a.c(vVar.p(), (X509Certificate) this.f93606f.f().get(0));
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f93603c.a().l().p());
        sb2.append(":");
        sb2.append(this.f93603c.a().l().E());
        sb2.append(", proxy=");
        sb2.append(this.f93603c.b());
        sb2.append(" hostAddress=");
        sb2.append(this.f93603c.d());
        sb2.append(" cipherSuite=");
        t tVar = this.f93606f;
        sb2.append(tVar != null ? tVar.a() : "none");
        sb2.append(" protocol=");
        sb2.append(this.f93607g);
        sb2.append('}');
        return sb2.toString();
    }
}
