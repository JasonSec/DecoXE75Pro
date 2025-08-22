package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.tls.c;
import okio.ByteString;

public final class g {

    /* renamed from: c  reason: collision with root package name */
    public static final g f93399c = new a().b();

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f93400a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c f93401b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<b> f93402a = new ArrayList();

        public a a(String str, String... strArr) {
            if (str != null) {
                for (String bVar : strArr) {
                    this.f93402a.add(new b(str, bVar));
                }
                return this;
            }
            throw new NullPointerException("pattern == null");
        }

        public g b() {
            return new g(new LinkedHashSet(this.f93402a), (c) null);
        }
    }

    static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static final String f93403e = "*.";

        /* renamed from: a  reason: collision with root package name */
        final String f93404a;

        /* renamed from: b  reason: collision with root package name */
        final String f93405b;

        /* renamed from: c  reason: collision with root package name */
        final String f93406c;

        /* renamed from: d  reason: collision with root package name */
        final ByteString f93407d;

        b(String str, String str2) {
            StringBuilder sb2;
            int i10;
            this.f93404a = str;
            if (str.startsWith(f93403e)) {
                sb2 = new StringBuilder();
                sb2.append("http://");
                str = str.substring(2);
            } else {
                sb2 = new StringBuilder();
                sb2.append("http://");
            }
            sb2.append(str);
            this.f93405b = v.m(sb2.toString()).p();
            if (str2.startsWith("sha1/")) {
                this.f93406c = "sha1/";
                i10 = 5;
            } else if (str2.startsWith("sha256/")) {
                this.f93406c = "sha256/";
                i10 = 7;
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            this.f93407d = ByteString.decodeBase64(str2.substring(i10));
            if (this.f93407d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean a(String str) {
            if (!this.f93404a.startsWith(f93403e)) {
                return str.equals(this.f93405b);
            }
            int indexOf = str.indexOf(46);
            if ((str.length() - indexOf) - 1 == this.f93405b.length()) {
                String str2 = this.f93405b;
                if (str.regionMatches(false, indexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                return this.f93404a.equals(bVar.f93404a) && this.f93406c.equals(bVar.f93406c) && this.f93407d.equals(bVar.f93407d);
            }
        }

        public int hashCode() {
            return ((((527 + this.f93404a.hashCode()) * 31) + this.f93406c.hashCode()) * 31) + this.f93407d.hashCode();
        }

        public String toString() {
            return this.f93406c + this.f93407d.base64();
        }
    }

    g(Set<b> set, @Nullable c cVar) {
        this.f93400a = set;
        this.f93401b = cVar;
    }

    public static String d(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return "sha256/" + f((X509Certificate) certificate).base64();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    static ByteString e(X509Certificate x509Certificate) {
        return ByteString.of(x509Certificate.getPublicKey().getEncoded()).sha1();
    }

    static ByteString f(X509Certificate x509Certificate) {
        return ByteString.of(x509Certificate.getPublicKey().getEncoded()).sha256();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> c10 = c(str);
        if (!c10.isEmpty()) {
            c cVar = this.f93401b;
            if (cVar != null) {
                list = cVar.a(list, str);
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i10);
                int size2 = c10.size();
                ByteString byteString = null;
                ByteString byteString2 = null;
                for (int i11 = 0; i11 < size2; i11++) {
                    b bVar = c10.get(i11);
                    if (bVar.f93406c.equals("sha256/")) {
                        if (byteString == null) {
                            byteString = f(x509Certificate);
                        }
                        if (bVar.f93407d.equals(byteString)) {
                            return;
                        }
                    } else if (bVar.f93406c.equals("sha1/")) {
                        if (byteString2 == null) {
                            byteString2 = e(x509Certificate);
                        }
                        if (bVar.f93407d.equals(byteString2)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f93406c);
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Certificate pinning failure!");
            sb2.append("\n  Peer certificate chain:");
            int size3 = list.size();
            for (int i12 = 0; i12 < size3; i12++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i12);
                sb2.append("\n    ");
                sb2.append(d(x509Certificate2));
                sb2.append(kl.a.f87086c);
                sb2.append(x509Certificate2.getSubjectDN().getName());
            }
            sb2.append("\n  Pinned certificates for ");
            sb2.append(str);
            sb2.append(":");
            int size4 = c10.size();
            for (int i13 = 0; i13 < size4; i13++) {
                sb2.append("\n    ");
                sb2.append(c10.get(i13));
            }
            throw new SSLPeerUnverifiedException(sb2.toString());
        }
    }

    public void b(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        a(str, Arrays.asList(certificateArr));
    }

    /* access modifiers changed from: package-private */
    public List<b> c(String str) {
        List<b> emptyList = Collections.emptyList();
        for (b next : this.f93400a) {
            if (next.a(str)) {
                if (emptyList.isEmpty()) {
                    emptyList = new ArrayList<>();
                }
                emptyList.add(next);
            }
        }
        return emptyList;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return okhttp3.internal.c.r(this.f93401b, gVar.f93401b) && this.f93400a.equals(gVar.f93400a);
        }
    }

    /* access modifiers changed from: package-private */
    public g g(@Nullable c cVar) {
        return okhttp3.internal.c.r(this.f93401b, cVar) ? this : new g(this.f93400a, cVar);
    }

    public int hashCode() {
        c cVar = this.f93401b;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f93400a.hashCode();
    }
}
