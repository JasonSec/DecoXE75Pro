package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.k0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.f;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.n;
import org.bouncycastle.util.e;

class q0 {

    /* renamed from: a  reason: collision with root package name */
    static final q0 f22161a = new q0();

    /* renamed from: b  reason: collision with root package name */
    private static final Map f22162b = new HashMap();

    static {
        a(d.X, "DSA");
        a(d.Y, "DSA");
        a(d.Z, "DSA");
        a(d.f96583a0, "DSA");
        a(d.f96585b0, "DSA");
        a(d.f96587c0, "DSA");
        a(d.f96589d0, "DSA");
        a(d.f96591e0, "DSA");
        a(b.f96701j, "DSA");
        a(b.f96692a, "RSA");
        a(b.f96694c, "RSA");
        a(b.f96693b, "RSA");
        a(b.f96702k, "RSA");
        a(s.f96792a5, "RSA");
        a(s.f96795b5, "RSA");
        a(s.f96798c5, "RSA");
        a(s.f96801d5, "RSA");
        a(s.f96828m5, "RSA");
        a(s.f96819j5, "RSA");
        a(s.f96822k5, "RSA");
        a(s.f96825l5, "RSA");
        a(d.f96601j0, "RSA");
        a(d.f96603k0, "RSA");
        a(d.f96605l0, "RSA");
        a(d.f96607m0, "RSA");
        a(r.S8, "ECDSA");
        a(r.W8, "ECDSA");
        a(r.X8, "ECDSA");
        a(r.Y8, "ECDSA");
        a(r.Z8, "ECDSA");
        a(d.f96593f0, "ECDSA");
        a(d.f96595g0, "ECDSA");
        a(d.f96597h0, "ECDSA");
        a(d.f96599i0, "ECDSA");
        a(r.F9, "DSA");
        a(g.f96168s, "ECDSA");
        a(g.f96169t, "ECDSA");
        a(g.f96170u, "ECDSA");
        a(g.f96171v, "ECDSA");
        a(g.f96172w, "ECDSA");
        a(g.f96161l, "RSA");
        a(g.f96162m, "RSA");
        a(g.f96163n, "RSAandMGF1");
        a(g.f96164o, "RSAandMGF1");
        a(r.E9, "DSA");
        a(s.Z4, "RSA");
        a(org.bouncycastle.asn1.teletrust.b.f97011e, "RSA");
        a(z1.f97690m8, "RSA");
        a(s.f96816i5, "RSAandMGF1");
        a(a.f96034l, "GOST3410");
        a(a.f96035m, "ECGOST3410");
        a(new y("1.3.6.1.4.1.5849.1.6.2"), "ECGOST3410");
        a(new y("1.3.6.1.4.1.5849.1.1.5"), "GOST3410");
        a(vn.a.f98438g, "ECGOST3410-2012-256");
        a(vn.a.f98439h, "ECGOST3410-2012-512");
        a(a.f96037o, "ECGOST3410");
        a(a.f96036n, "GOST3410");
        a(vn.a.f98440i, "ECGOST3410-2012-256");
        a(vn.a.f98441j, "ECGOST3410-2012-512");
    }

    q0() {
    }

    private static void a(y yVar, String str) {
        f22162b.put(yVar.d0(), str);
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.asn1.x509.b b(org.bouncycastle.asn1.x509.b bVar, n nVar) {
        h Q = bVar.Q();
        return (Q == null || d2.f96091b.S(Q)) ? nVar.b(bVar.J()) : bVar;
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.util.s c(h0 h0Var) {
        if (h0Var == null) {
            return new e(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(h0Var.size());
        Enumeration c02 = h0Var.c0();
        while (c02.hasMoreElements()) {
            c0 o10 = ((h) c02.nextElement()).o();
            if (o10 instanceof n0) {
                arrayList.add(new X509AttributeCertificateHolder(f.K(((n0) o10).m0())));
            }
        }
        return new e(arrayList);
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.util.s d(h0 h0Var) {
        if (h0Var == null) {
            return new e(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(h0Var.size());
        Enumeration c02 = h0Var.c0();
        while (c02.hasMoreElements()) {
            c0 o10 = ((h) c02.nextElement()).o();
            if (o10 instanceof f0) {
                arrayList.add(new X509CRLHolder(p.J(o10)));
            }
        }
        return new e(arrayList);
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.util.s e(h0 h0Var) {
        if (h0Var == null) {
            return new e(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(h0Var.size());
        Enumeration c02 = h0Var.c0();
        while (c02.hasMoreElements()) {
            c0 o10 = ((h) c02.nextElement()).o();
            if (o10 instanceof f0) {
                arrayList.add(new X509CertificateHolder(o.K(o10)));
            }
        }
        return new e(arrayList);
    }

    /* access modifiers changed from: package-private */
    public String f(String str) {
        String str2 = (String) f22162b.get(str);
        return str2 != null ? str2 : str;
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.util.s g(y yVar, h0 h0Var) {
        if (h0Var == null) {
            return new e(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(h0Var.size());
        Enumeration c02 = h0Var.c0();
        while (c02.hasMoreElements()) {
            c0 o10 = ((h) c02.nextElement()).o();
            if (o10 instanceof n0) {
                n0 k02 = n0.k0(o10);
                if (k02.n() == 1) {
                    k0 Q = k0.Q(k02, false);
                    if (yVar.T(Q.K())) {
                        arrayList.add(Q.J());
                    }
                }
            }
        }
        return new e(arrayList);
    }

    /* access modifiers changed from: package-private */
    public void h(y yVar, String str) {
        a(yVar, str);
    }
}
