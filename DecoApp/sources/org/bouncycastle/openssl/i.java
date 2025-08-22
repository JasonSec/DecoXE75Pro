package org.bouncycastle.openssl;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.io.IOException;
import java.io.Reader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.pkcs.x;
import org.bouncycastle.asn1.pkcs.z;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.s;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;

public class i extends ep.e {

    /* renamed from: d  reason: collision with root package name */
    public static final String f100898d = "CERTIFICATE REQUEST";

    /* renamed from: e  reason: collision with root package name */
    public static final String f100899e = "NEW CERTIFICATE REQUEST";

    /* renamed from: f  reason: collision with root package name */
    public static final String f100900f = "CERTIFICATE";

    /* renamed from: g  reason: collision with root package name */
    public static final String f100901g = "TRUSTED CERTIFICATE";

    /* renamed from: h  reason: collision with root package name */
    public static final String f100902h = "X509 CERTIFICATE";

    /* renamed from: i  reason: collision with root package name */
    public static final String f100903i = "X509 CRL";

    /* renamed from: j  reason: collision with root package name */
    public static final String f100904j = "PKCS7";

    /* renamed from: k  reason: collision with root package name */
    public static final String f100905k = "CMS";

    /* renamed from: l  reason: collision with root package name */
    public static final String f100906l = "ATTRIBUTE CERTIFICATE";

    /* renamed from: m  reason: collision with root package name */
    public static final String f100907m = "EC PARAMETERS";

    /* renamed from: n  reason: collision with root package name */
    public static final String f100908n = "PUBLIC KEY";

    /* renamed from: o  reason: collision with root package name */
    public static final String f100909o = "RSA PUBLIC KEY";

    /* renamed from: p  reason: collision with root package name */
    public static final String f100910p = "RSA PRIVATE KEY";

    /* renamed from: q  reason: collision with root package name */
    public static final String f100911q = "DSA PRIVATE KEY";

    /* renamed from: r  reason: collision with root package name */
    public static final String f100912r = "EC PRIVATE KEY";

    /* renamed from: s  reason: collision with root package name */
    public static final String f100913s = "ENCRYPTED PRIVATE KEY";

    /* renamed from: t  reason: collision with root package name */
    public static final String f100914t = "PRIVATE KEY";

    /* renamed from: c  reason: collision with root package name */
    protected final Map f100915c;

    private class b implements h {
        private b() {
        }

        public g a(byte[] bArr) throws IOException {
            try {
                f0 a02 = f0.a0(bArr);
                if (a02.size() == 6) {
                    t Z = t.Z(a02.c0(1));
                    t Z2 = t.Z(a02.c0(2));
                    t Z3 = t.Z(a02.c0(3));
                    t Z4 = t.Z(a02.c0(4));
                    t Z5 = t.Z(a02.c0(5));
                    y yVar = r.E9;
                    return new g(new c1(new org.bouncycastle.asn1.x509.b(yVar, new s(Z.c0(), Z2.c0(), Z3.c0())), (org.bouncycastle.asn1.h) Z4), new u(new org.bouncycastle.asn1.x509.b(yVar, new s(Z.c0(), Z2.c0(), Z3.c0())), Z5));
                }
                throw new PEMException("malformed sequence in DSA private key");
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem creating DSA private key: " + e11.toString(), e11);
            }
        }
    }

    private class c implements ep.d {
        private c() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                c0 V = c0.V(bVar.b());
                if (V instanceof y) {
                    return c0.V(bVar.b());
                }
                if (V instanceof f0) {
                    return org.bouncycastle.asn1.x9.l.V(V);
                }
                return null;
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("exception extracting EC named curve: " + e11.toString());
            }
        }
    }

    private class d implements h {
        private d() {
        }

        public g a(byte[] bArr) throws IOException {
            try {
                org.bouncycastle.asn1.sec.a J = org.bouncycastle.asn1.sec.a.J(f0.a0(bArr));
                org.bouncycastle.asn1.x509.b bVar = new org.bouncycastle.asn1.x509.b(r.U8, J.S());
                u uVar = new u(bVar, J);
                return J.T() != null ? new g(new c1(bVar, J.T().Z()), uVar) : new g((c1) null, uVar);
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem creating EC private key: " + e11.toString(), e11);
            }
        }
    }

    private class e implements ep.d {
        public e() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return new org.bouncycastle.pkcs.k(org.bouncycastle.asn1.pkcs.j.L(bVar.b()));
            } catch (Exception e10) {
                throw new PEMException("problem parsing ENCRYPTED PRIVATE KEY: " + e10.toString(), e10);
            }
        }
    }

    private class f implements ep.d {

        /* renamed from: a  reason: collision with root package name */
        private final h f100920a;

        public f(h hVar) {
            this.f100920a = hVar;
        }

        public Object a(ep.b bVar) throws IOException {
            boolean z10 = false;
            String str = null;
            for (ep.a aVar : bVar.c()) {
                if (aVar.b().equals("Proc-Type") && aVar.c().equals("4,ENCRYPTED")) {
                    z10 = true;
                } else if (aVar.b().equals("DEK-Info")) {
                    str = aVar.c();
                }
            }
            byte[] b10 = bVar.b();
            if (!z10) {
                return this.f100920a.a(b10);
            }
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(str, AppInfo.f17638o);
                return new e(stringTokenizer.nextToken(), org.bouncycastle.util.encoders.h.b(stringTokenizer.nextToken()), b10, this.f100920a);
            } catch (IOException e10) {
                if (z10) {
                    throw new PEMException("exception decoding - please check password and data.", e10);
                }
                throw new PEMException(e10.getMessage(), e10);
            } catch (IllegalArgumentException e11) {
                if (z10) {
                    throw new PEMException("exception decoding - please check password and data.", e11);
                }
                throw new PEMException(e11.getMessage(), e11);
            }
        }
    }

    private class g implements ep.d {
        private g() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return new org.bouncycastle.pkcs.b(bVar.b());
            } catch (Exception e10) {
                throw new PEMException("problem parsing certrequest: " + e10.toString(), e10);
            }
        }
    }

    private class h implements ep.d {
        private h() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return org.bouncycastle.asn1.cms.n.L(new org.bouncycastle.asn1.s(bVar.b()).r());
            } catch (Exception e10) {
                throw new PEMException("problem parsing PKCS7 object: " + e10.toString(), e10);
            }
        }
    }

    /* renamed from: org.bouncycastle.openssl.i$i  reason: collision with other inner class name */
    private class C0676i implements ep.d {
        public C0676i() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return u.K(bVar.b());
            } catch (Exception e10) {
                throw new PEMException("problem parsing PRIVATE KEY: " + e10.toString(), e10);
            }
        }
    }

    private class j implements ep.d {
        public j() {
        }

        public Object a(ep.b bVar) throws IOException {
            return c1.L(bVar.b());
        }
    }

    private class k implements h {
        private k() {
        }

        public g a(byte[] bArr) throws IOException {
            try {
                f0 a02 = f0.a0(bArr);
                if (a02.size() == 9) {
                    x Q = x.Q(a02);
                    z zVar = new z(Q.T(), Q.Y());
                    org.bouncycastle.asn1.x509.b bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.pkcs.s.Z4, d2.f96091b);
                    return new g(new c1(bVar, (org.bouncycastle.asn1.h) zVar), new u(bVar, Q));
                }
                throw new PEMException("malformed sequence in RSA private key");
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem creating RSA private key: " + e11.toString(), e11);
            }
        }
    }

    private class l implements ep.d {
        public l() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return new c1(new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.pkcs.s.Z4, d2.f96091b), (org.bouncycastle.asn1.h) z.J(bVar.b()));
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem extracting key: " + e11.toString(), e11);
            }
        }
    }

    private class m implements ep.d {
        private m() {
        }

        public Object a(ep.b bVar) throws IOException {
            return new X509AttributeCertificateHolder(bVar.b());
        }
    }

    private class n implements ep.d {
        private n() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return new X509CRLHolder(bVar.b());
            } catch (Exception e10) {
                throw new PEMException("problem parsing cert: " + e10.toString(), e10);
            }
        }
    }

    private class o implements ep.d {
        private o() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return new X509CertificateHolder(bVar.b());
            } catch (Exception e10) {
                throw new PEMException("problem parsing cert: " + e10.toString(), e10);
            }
        }
    }

    private class p implements ep.d {
        private p() {
        }

        public Object a(ep.b bVar) throws IOException {
            try {
                return new m(bVar.b());
            } catch (Exception e10) {
                throw new PEMException("problem parsing cert: " + e10.toString(), e10);
            }
        }
    }

    public i(Reader reader) {
        super(reader);
        HashMap hashMap = new HashMap();
        this.f100915c = hashMap;
        hashMap.put(f100898d, new g());
        hashMap.put(f100899e, new g());
        hashMap.put(f100900f, new o());
        hashMap.put(f100901g, new p());
        hashMap.put(f100902h, new o());
        hashMap.put(f100903i, new n());
        hashMap.put(f100904j, new h());
        hashMap.put(f100905k, new h());
        hashMap.put(f100906l, new m());
        hashMap.put(f100907m, new c());
        hashMap.put(f100908n, new j());
        hashMap.put(f100909o, new l());
        hashMap.put(f100910p, new f(new k()));
        hashMap.put(f100911q, new f(new b()));
        hashMap.put(f100912r, new f(new d()));
        hashMap.put(f100913s, new e());
        hashMap.put(f100914t, new C0676i());
    }

    public Set<String> e() {
        return Collections.unmodifiableSet(this.f100915c.keySet());
    }

    public Object readObject() throws IOException {
        ep.b c10 = c();
        if (c10 == null) {
            return null;
        }
        String d10 = c10.d();
        Object obj = this.f100915c.get(d10);
        if (obj != null) {
            return ((ep.d) obj).a(c10);
        }
        throw new IOException("unrecognised object: " + d10);
    }
}
