package okhttp3;

import androidx.webkit.ProxyConfig;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.c;
import okhttp3.v;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    final v f93256a;

    /* renamed from: b  reason: collision with root package name */
    final q f93257b;

    /* renamed from: c  reason: collision with root package name */
    final SocketFactory f93258c;

    /* renamed from: d  reason: collision with root package name */
    final b f93259d;

    /* renamed from: e  reason: collision with root package name */
    final List<Protocol> f93260e;

    /* renamed from: f  reason: collision with root package name */
    final List<l> f93261f;

    /* renamed from: g  reason: collision with root package name */
    final ProxySelector f93262g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    final Proxy f93263h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    final SSLSocketFactory f93264i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    final HostnameVerifier f93265j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    final g f93266k;

    public a(String str, int i10, q qVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable g gVar, b bVar, @Nullable Proxy proxy, List<Protocol> list, List<l> list2, ProxySelector proxySelector) {
        this.f93256a = new v.a().H(sSLSocketFactory != null ? "https" : ProxyConfig.f15134c).q(str).x(i10).h();
        if (qVar != null) {
            this.f93257b = qVar;
            if (socketFactory != null) {
                this.f93258c = socketFactory;
                if (bVar != null) {
                    this.f93259d = bVar;
                    if (list != null) {
                        this.f93260e = c.u(list);
                        if (list2 != null) {
                            this.f93261f = c.u(list2);
                            if (proxySelector != null) {
                                this.f93262g = proxySelector;
                                this.f93263h = proxy;
                                this.f93264i = sSLSocketFactory;
                                this.f93265j = hostnameVerifier;
                                this.f93266k = gVar;
                                return;
                            }
                            throw new NullPointerException("proxySelector == null");
                        }
                        throw new NullPointerException("connectionSpecs == null");
                    }
                    throw new NullPointerException("protocols == null");
                }
                throw new NullPointerException("proxyAuthenticator == null");
            }
            throw new NullPointerException("socketFactory == null");
        }
        throw new NullPointerException("dns == null");
    }

    @Nullable
    public g a() {
        return this.f93266k;
    }

    public List<l> b() {
        return this.f93261f;
    }

    public q c() {
        return this.f93257b;
    }

    /* access modifiers changed from: package-private */
    public boolean d(a aVar) {
        return this.f93257b.equals(aVar.f93257b) && this.f93259d.equals(aVar.f93259d) && this.f93260e.equals(aVar.f93260e) && this.f93261f.equals(aVar.f93261f) && this.f93262g.equals(aVar.f93262g) && c.r(this.f93263h, aVar.f93263h) && c.r(this.f93264i, aVar.f93264i) && c.r(this.f93265j, aVar.f93265j) && c.r(this.f93266k, aVar.f93266k) && l().E() == aVar.l().E();
    }

    @Nullable
    public HostnameVerifier e() {
        return this.f93265j;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f93256a.equals(aVar.f93256a) && d(aVar);
        }
    }

    public List<Protocol> f() {
        return this.f93260e;
    }

    @Nullable
    public Proxy g() {
        return this.f93263h;
    }

    public b h() {
        return this.f93259d;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f93256a.hashCode()) * 31) + this.f93257b.hashCode()) * 31) + this.f93259d.hashCode()) * 31) + this.f93260e.hashCode()) * 31) + this.f93261f.hashCode()) * 31) + this.f93262g.hashCode()) * 31;
        Proxy proxy = this.f93263h;
        int i10 = 0;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f93264i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f93265j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        g gVar = this.f93266k;
        if (gVar != null) {
            i10 = gVar.hashCode();
        }
        return hashCode4 + i10;
    }

    public ProxySelector i() {
        return this.f93262g;
    }

    public SocketFactory j() {
        return this.f93258c;
    }

    @Nullable
    public SSLSocketFactory k() {
        return this.f93264i;
    }

    public v l() {
        return this.f93256a;
    }

    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f93256a.p());
        sb2.append(":");
        sb2.append(this.f93256a.E());
        if (this.f93263h != null) {
            sb2.append(", proxy=");
            obj = this.f93263h;
        } else {
            sb2.append(", proxySelector=");
            obj = this.f93262g;
        }
        sb2.append(obj);
        sb2.append("}");
        return sb2.toString();
    }
}
