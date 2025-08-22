package okhttp3;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.g0;
import okhttp3.internal.c;
import okhttp3.internal.cache.f;
import okhttp3.internal.connection.d;
import okhttp3.internal.platform.k;
import okhttp3.r;
import okhttp3.u;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

public class z implements Cloneable, e.a, g0.a {
    static final List<Protocol> C = c.v(Protocol.HTTP_2, Protocol.HTTP_1_1);
    static final List<l> D = c.v(l.f94085h, l.f94087j);
    final int A;
    final int B;

    /* renamed from: a  reason: collision with root package name */
    final p f94206a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    final Proxy f94207b;

    /* renamed from: c  reason: collision with root package name */
    final List<Protocol> f94208c;

    /* renamed from: d  reason: collision with root package name */
    final List<l> f94209d;

    /* renamed from: e  reason: collision with root package name */
    final List<w> f94210e;

    /* renamed from: f  reason: collision with root package name */
    final List<w> f94211f;

    /* renamed from: g  reason: collision with root package name */
    final r.c f94212g;

    /* renamed from: h  reason: collision with root package name */
    final ProxySelector f94213h;

    /* renamed from: i  reason: collision with root package name */
    final n f94214i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    final c f94215j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    final f f94216k;

    /* renamed from: l  reason: collision with root package name */
    final SocketFactory f94217l;

    /* renamed from: m  reason: collision with root package name */
    final SSLSocketFactory f94218m;

    /* renamed from: n  reason: collision with root package name */
    final okhttp3.internal.tls.c f94219n;

    /* renamed from: o  reason: collision with root package name */
    final HostnameVerifier f94220o;

    /* renamed from: p  reason: collision with root package name */
    final g f94221p;

    /* renamed from: q  reason: collision with root package name */
    final b f94222q;

    /* renamed from: r  reason: collision with root package name */
    final b f94223r;

    /* renamed from: s  reason: collision with root package name */
    final k f94224s;

    /* renamed from: t  reason: collision with root package name */
    final q f94225t;

    /* renamed from: u  reason: collision with root package name */
    final boolean f94226u;

    /* renamed from: v  reason: collision with root package name */
    final boolean f94227v;

    /* renamed from: w  reason: collision with root package name */
    final boolean f94228w;

    /* renamed from: x  reason: collision with root package name */
    final int f94229x;

    /* renamed from: y  reason: collision with root package name */
    final int f94230y;

    /* renamed from: z  reason: collision with root package name */
    final int f94231z;

    class a extends okhttp3.internal.a {
        a() {
        }

        public void a(u.a aVar, String str) {
            aVar.e(str);
        }

        public void b(u.a aVar, String str, String str2) {
            aVar.f(str, str2);
        }

        public void c(l lVar, SSLSocket sSLSocket, boolean z10) {
            lVar.a(sSLSocket, z10);
        }

        public int d(d0.a aVar) {
            return aVar.f93378c;
        }

        public boolean e(k kVar, okhttp3.internal.connection.c cVar) {
            return kVar.b(cVar);
        }

        public Socket f(k kVar, a aVar, okhttp3.internal.connection.f fVar) {
            return kVar.d(aVar, fVar);
        }

        public boolean g(a aVar, a aVar2) {
            return aVar.d(aVar2);
        }

        public okhttp3.internal.connection.c h(k kVar, a aVar, okhttp3.internal.connection.f fVar, f0 f0Var) {
            return kVar.f(aVar, fVar, f0Var);
        }

        public boolean j(IllegalArgumentException illegalArgumentException) {
            return illegalArgumentException.getMessage().startsWith("Invalid URL host");
        }

        public e k(z zVar, b0 b0Var) {
            return a0.f(zVar, b0Var, true);
        }

        public void l(k kVar, okhttp3.internal.connection.c cVar) {
            kVar.i(cVar);
        }

        public d m(k kVar) {
            return kVar.f94079e;
        }

        public void n(b bVar, f fVar) {
            bVar.F(fVar);
        }

        public okhttp3.internal.connection.f o(e eVar) {
            return ((a0) eVar).h();
        }

        @Nullable
        public IOException p(e eVar, @Nullable IOException iOException) {
            return ((a0) eVar).i(iOException);
        }
    }

    public static final class b {
        int A;
        int B;

        /* renamed from: a  reason: collision with root package name */
        p f94232a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        Proxy f94233b;

        /* renamed from: c  reason: collision with root package name */
        List<Protocol> f94234c;

        /* renamed from: d  reason: collision with root package name */
        List<l> f94235d;

        /* renamed from: e  reason: collision with root package name */
        final List<w> f94236e;

        /* renamed from: f  reason: collision with root package name */
        final List<w> f94237f;

        /* renamed from: g  reason: collision with root package name */
        r.c f94238g;

        /* renamed from: h  reason: collision with root package name */
        ProxySelector f94239h;

        /* renamed from: i  reason: collision with root package name */
        n f94240i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        c f94241j;
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        f f94242k;

        /* renamed from: l  reason: collision with root package name */
        SocketFactory f94243l;
        @Nullable

        /* renamed from: m  reason: collision with root package name */
        SSLSocketFactory f94244m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        okhttp3.internal.tls.c f94245n;

        /* renamed from: o  reason: collision with root package name */
        HostnameVerifier f94246o;

        /* renamed from: p  reason: collision with root package name */
        g f94247p;

        /* renamed from: q  reason: collision with root package name */
        b f94248q;

        /* renamed from: r  reason: collision with root package name */
        b f94249r;

        /* renamed from: s  reason: collision with root package name */
        k f94250s;

        /* renamed from: t  reason: collision with root package name */
        q f94251t;

        /* renamed from: u  reason: collision with root package name */
        boolean f94252u;

        /* renamed from: v  reason: collision with root package name */
        boolean f94253v;

        /* renamed from: w  reason: collision with root package name */
        boolean f94254w;

        /* renamed from: x  reason: collision with root package name */
        int f94255x;

        /* renamed from: y  reason: collision with root package name */
        int f94256y;

        /* renamed from: z  reason: collision with root package name */
        int f94257z;

        public b() {
            this.f94236e = new ArrayList();
            this.f94237f = new ArrayList();
            this.f94232a = new p();
            this.f94234c = z.C;
            this.f94235d = z.D;
            this.f94238g = r.k(r.f94136a);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f94239h = proxySelector;
            if (proxySelector == null) {
                this.f94239h = new tm.a();
            }
            this.f94240i = n.f94126a;
            this.f94243l = SocketFactory.getDefault();
            this.f94246o = okhttp3.internal.tls.e.f93982a;
            this.f94247p = g.f93399c;
            b bVar = b.f93278a;
            this.f94248q = bVar;
            this.f94249r = bVar;
            this.f94250s = new k();
            this.f94251t = q.f94135a;
            this.f94252u = true;
            this.f94253v = true;
            this.f94254w = true;
            this.f94255x = 0;
            this.f94256y = 10000;
            this.f94257z = 10000;
            this.A = 10000;
            this.B = 0;
        }

        b(z zVar) {
            ArrayList arrayList = new ArrayList();
            this.f94236e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f94237f = arrayList2;
            this.f94232a = zVar.f94206a;
            this.f94233b = zVar.f94207b;
            this.f94234c = zVar.f94208c;
            this.f94235d = zVar.f94209d;
            arrayList.addAll(zVar.f94210e);
            arrayList2.addAll(zVar.f94211f);
            this.f94238g = zVar.f94212g;
            this.f94239h = zVar.f94213h;
            this.f94240i = zVar.f94214i;
            this.f94242k = zVar.f94216k;
            this.f94241j = zVar.f94215j;
            this.f94243l = zVar.f94217l;
            this.f94244m = zVar.f94218m;
            this.f94245n = zVar.f94219n;
            this.f94246o = zVar.f94220o;
            this.f94247p = zVar.f94221p;
            this.f94248q = zVar.f94222q;
            this.f94249r = zVar.f94223r;
            this.f94250s = zVar.f94224s;
            this.f94251t = zVar.f94225t;
            this.f94252u = zVar.f94226u;
            this.f94253v = zVar.f94227v;
            this.f94254w = zVar.f94228w;
            this.f94255x = zVar.f94229x;
            this.f94256y = zVar.f94230y;
            this.f94257z = zVar.f94231z;
            this.A = zVar.A;
            this.B = zVar.B;
        }

        public b A(b bVar) {
            if (bVar != null) {
                this.f94248q = bVar;
                return this;
            }
            throw new NullPointerException("proxyAuthenticator == null");
        }

        public b B(ProxySelector proxySelector) {
            if (proxySelector != null) {
                this.f94239h = proxySelector;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        public b C(long j10, TimeUnit timeUnit) {
            this.f94257z = c.e(RtspHeaders.Values.TIMEOUT, j10, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        public b D(Duration duration) {
            this.f94257z = c.e(RtspHeaders.Values.TIMEOUT, duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b E(boolean z10) {
            this.f94254w = z10;
            return this;
        }

        /* access modifiers changed from: package-private */
        public void F(@Nullable f fVar) {
            this.f94242k = fVar;
            this.f94241j = null;
        }

        public b G(SocketFactory socketFactory) {
            if (socketFactory != null) {
                this.f94243l = socketFactory;
                return this;
            }
            throw new NullPointerException("socketFactory == null");
        }

        public b H(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.f94244m = sSLSocketFactory;
                this.f94245n = k.m().c(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        public b I(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.f94244m = sSLSocketFactory;
                this.f94245n = okhttp3.internal.tls.c.b(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        public b J(long j10, TimeUnit timeUnit) {
            this.A = c.e(RtspHeaders.Values.TIMEOUT, j10, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        public b K(Duration duration) {
            this.A = c.e(RtspHeaders.Values.TIMEOUT, duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b a(w wVar) {
            if (wVar != null) {
                this.f94236e.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public b b(w wVar) {
            if (wVar != null) {
                this.f94237f.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public b c(b bVar) {
            if (bVar != null) {
                this.f94249r = bVar;
                return this;
            }
            throw new NullPointerException("authenticator == null");
        }

        public z d() {
            return new z(this);
        }

        public b e(@Nullable c cVar) {
            this.f94241j = cVar;
            this.f94242k = null;
            return this;
        }

        public b f(long j10, TimeUnit timeUnit) {
            this.f94255x = c.e(RtspHeaders.Values.TIMEOUT, j10, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        public b g(Duration duration) {
            this.f94255x = c.e(RtspHeaders.Values.TIMEOUT, duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b h(g gVar) {
            if (gVar != null) {
                this.f94247p = gVar;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        public b i(long j10, TimeUnit timeUnit) {
            this.f94256y = c.e(RtspHeaders.Values.TIMEOUT, j10, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        public b j(Duration duration) {
            this.f94256y = c.e(RtspHeaders.Values.TIMEOUT, duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b k(k kVar) {
            if (kVar != null) {
                this.f94250s = kVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        public b l(List<l> list) {
            this.f94235d = c.u(list);
            return this;
        }

        public b m(n nVar) {
            if (nVar != null) {
                this.f94240i = nVar;
                return this;
            }
            throw new NullPointerException("cookieJar == null");
        }

        public b n(p pVar) {
            if (pVar != null) {
                this.f94232a = pVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b o(q qVar) {
            if (qVar != null) {
                this.f94251t = qVar;
                return this;
            }
            throw new NullPointerException("dns == null");
        }

        public b p(r rVar) {
            if (rVar != null) {
                this.f94238g = r.k(rVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public b q(r.c cVar) {
            if (cVar != null) {
                this.f94238g = cVar;
                return this;
            }
            throw new NullPointerException("eventListenerFactory == null");
        }

        public b r(boolean z10) {
            this.f94253v = z10;
            return this;
        }

        public b s(boolean z10) {
            this.f94252u = z10;
            return this;
        }

        public b t(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f94246o = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        public List<w> u() {
            return this.f94236e;
        }

        public List<w> v() {
            return this.f94237f;
        }

        public b w(long j10, TimeUnit timeUnit) {
            this.B = c.e("interval", j10, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        public b x(Duration duration) {
            this.B = c.e(RtspHeaders.Values.TIMEOUT, duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b y(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(protocol) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            } else if (arrayList.contains(protocol) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            } else if (arrayList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            } else if (!arrayList.contains((Object) null)) {
                arrayList.remove(Protocol.SPDY_3);
                this.f94234c = Collections.unmodifiableList(arrayList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null");
            }
        }

        public b z(@Nullable Proxy proxy) {
            this.f94233b = proxy;
            return this;
        }
    }

    static {
        okhttp3.internal.a.f93480a = new a();
    }

    public z() {
        this(new b());
    }

    z(b bVar) {
        boolean z10;
        okhttp3.internal.tls.c cVar;
        this.f94206a = bVar.f94232a;
        this.f94207b = bVar.f94233b;
        this.f94208c = bVar.f94234c;
        List<l> list = bVar.f94235d;
        this.f94209d = list;
        this.f94210e = c.u(bVar.f94236e);
        this.f94211f = c.u(bVar.f94237f);
        this.f94212g = bVar.f94238g;
        this.f94213h = bVar.f94239h;
        this.f94214i = bVar.f94240i;
        this.f94215j = bVar.f94241j;
        this.f94216k = bVar.f94242k;
        this.f94217l = bVar.f94243l;
        Iterator<l> it2 = list.iterator();
        loop0:
        while (true) {
            z10 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break loop0;
                }
                l next = it2.next();
                if (z10 || next.d()) {
                    z10 = true;
                }
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f94244m;
        if (sSLSocketFactory != null || !z10) {
            this.f94218m = sSLSocketFactory;
            cVar = bVar.f94245n;
        } else {
            X509TrustManager D2 = c.D();
            this.f94218m = w(D2);
            cVar = okhttp3.internal.tls.c.b(D2);
        }
        this.f94219n = cVar;
        if (this.f94218m != null) {
            k.m().g(this.f94218m);
        }
        this.f94220o = bVar.f94246o;
        this.f94221p = bVar.f94247p.g(this.f94219n);
        this.f94222q = bVar.f94248q;
        this.f94223r = bVar.f94249r;
        this.f94224s = bVar.f94250s;
        this.f94225t = bVar.f94251t;
        this.f94226u = bVar.f94252u;
        this.f94227v = bVar.f94253v;
        this.f94228w = bVar.f94254w;
        this.f94229x = bVar.f94255x;
        this.f94230y = bVar.f94256y;
        this.f94231z = bVar.f94257z;
        this.A = bVar.A;
        this.B = bVar.B;
        if (this.f94210e.contains((Object) null)) {
            throw new IllegalStateException("Null interceptor: " + this.f94210e);
        } else if (this.f94211f.contains((Object) null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f94211f);
        }
    }

    private static SSLSocketFactory w(X509TrustManager x509TrustManager) {
        try {
            SSLContext o10 = k.m().o();
            o10.init((KeyManager[]) null, new TrustManager[]{x509TrustManager}, (SecureRandom) null);
            return o10.getSocketFactory();
        } catch (GeneralSecurityException e10) {
            throw c.b("No System TLS", e10);
        }
    }

    public b A() {
        return this.f94222q;
    }

    public ProxySelector B() {
        return this.f94213h;
    }

    public int C() {
        return this.f94231z;
    }

    public boolean D() {
        return this.f94228w;
    }

    public SocketFactory E() {
        return this.f94217l;
    }

    public SSLSocketFactory F() {
        return this.f94218m;
    }

    public int G() {
        return this.A;
    }

    public e a(b0 b0Var) {
        return a0.f(this, b0Var, false);
    }

    public g0 b(b0 b0Var, h0 h0Var) {
        okhttp3.internal.ws.a aVar = new okhttp3.internal.ws.a(b0Var, h0Var, new Random(), (long) this.B);
        aVar.n(this);
        return aVar;
    }

    public b d() {
        return this.f94223r;
    }

    @Nullable
    public c e() {
        return this.f94215j;
    }

    public int f() {
        return this.f94229x;
    }

    public g g() {
        return this.f94221p;
    }

    public int h() {
        return this.f94230y;
    }

    public k i() {
        return this.f94224s;
    }

    public List<l> j() {
        return this.f94209d;
    }

    public n k() {
        return this.f94214i;
    }

    public p l() {
        return this.f94206a;
    }

    public q n() {
        return this.f94225t;
    }

    public r.c o() {
        return this.f94212g;
    }

    public boolean p() {
        return this.f94227v;
    }

    public boolean q() {
        return this.f94226u;
    }

    public HostnameVerifier r() {
        return this.f94220o;
    }

    public List<w> s() {
        return this.f94210e;
    }

    /* access modifiers changed from: package-private */
    public f t() {
        c cVar = this.f94215j;
        return cVar != null ? cVar.f93294a : this.f94216k;
    }

    public List<w> u() {
        return this.f94211f;
    }

    public b v() {
        return new b(this);
    }

    public int x() {
        return this.B;
    }

    public List<Protocol> y() {
        return this.f94208c;
    }

    @Nullable
    public Proxy z() {
        return this.f94207b;
    }
}
