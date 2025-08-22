package okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.c;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final TlsVersion f94144a;

    /* renamed from: b  reason: collision with root package name */
    private final i f94145b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Certificate> f94146c;

    /* renamed from: d  reason: collision with root package name */
    private final List<Certificate> f94147d;

    private t(TlsVersion tlsVersion, i iVar, List<Certificate> list, List<Certificate> list2) {
        this.f94144a = tlsVersion;
        this.f94145b = iVar;
        this.f94146c = list;
        this.f94147d = list2;
    }

    public static t b(SSLSession sSLSession) throws IOException {
        Certificate[] certificateArr;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            i a10 = i.a(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!"NONE".equals(protocol)) {
                TlsVersion forJavaName = TlsVersion.forJavaName(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                List v10 = certificateArr != null ? c.v(certificateArr) : Collections.emptyList();
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                return new t(forJavaName, a10, v10, localCertificates != null ? c.v(localCertificates) : Collections.emptyList());
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    public static t c(TlsVersion tlsVersion, i iVar, List<Certificate> list, List<Certificate> list2) {
        if (tlsVersion == null) {
            throw new NullPointerException("tlsVersion == null");
        } else if (iVar != null) {
            return new t(tlsVersion, iVar, c.u(list), c.u(list2));
        } else {
            throw new NullPointerException("cipherSuite == null");
        }
    }

    public i a() {
        return this.f94145b;
    }

    public List<Certificate> d() {
        return this.f94147d;
    }

    @Nullable
    public Principal e() {
        if (!this.f94147d.isEmpty()) {
            return ((X509Certificate) this.f94147d.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f94144a.equals(tVar.f94144a) && this.f94145b.equals(tVar.f94145b) && this.f94146c.equals(tVar.f94146c) && this.f94147d.equals(tVar.f94147d);
    }

    public List<Certificate> f() {
        return this.f94146c;
    }

    @Nullable
    public Principal g() {
        if (!this.f94146c.isEmpty()) {
            return ((X509Certificate) this.f94146c.get(0)).getSubjectX500Principal();
        }
        return null;
    }

    public TlsVersion h() {
        return this.f94144a;
    }

    public int hashCode() {
        return ((((((527 + this.f94144a.hashCode()) * 31) + this.f94145b.hashCode()) * 31) + this.f94146c.hashCode()) * 31) + this.f94147d.hashCode();
    }
}
