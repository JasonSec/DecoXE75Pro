package org.bouncycastle.cms;

import dp.c;
import dp.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.b3;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.k0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f1;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.ocsp.g;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.n;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.q;

class t0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f22191a;

    /* renamed from: b  reason: collision with root package name */
    private static final Set f22192b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f22193c;

    /* renamed from: d  reason: collision with root package name */
    private static final Set f22194d;

    static {
        HashSet hashSet = new HashSet();
        f22191a = hashSet;
        HashSet hashSet2 = new HashSet();
        f22192b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f22193c = hashSet3;
        HashSet hashSet4 = new HashSet();
        f22194d = hashSet4;
        hashSet.add("DES");
        hashSet.add("DESEDE");
        hashSet.add(b.f96696e.d0());
        hashSet.add(s.B5.d0());
        hashSet.add(s.W7.d0());
        hashSet2.add(r.J9);
        hashSet2.add(d.R);
        hashSet2.add(d.S);
        hashSet2.add(d.T);
        hashSet2.add(d.U);
        hashSet3.add(r.I9);
        hashSet3.add(r.H9);
        hashSet3.add(d.N);
        hashSet3.add(d.J);
        hashSet3.add(d.O);
        hashSet3.add(d.K);
        hashSet3.add(d.P);
        hashSet3.add(d.L);
        hashSet3.add(d.Q);
        hashSet3.add(d.M);
        hashSet4.add(a.E);
        hashSet4.add(vn.a.f98443l);
        hashSet4.add(vn.a.f98444m);
    }

    t0() {
    }

    static void a(Set<org.bouncycastle.asn1.x509.b> set, d2 d2Var, n nVar) {
        set.add(q0.f22161a.b(d2Var.i(), nVar));
        Iterator<d2> it2 = d2Var.f().iterator();
        while (it2.hasNext()) {
            set.add(q0.f22161a.b(it2.next().i(), nVar));
        }
    }

    static InputStream b(Collection collection, InputStream inputStream) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            inputStream = new dp.d(inputStream, ((o) it2.next()).getOutputStream());
        }
        return inputStream;
    }

    static OutputStream c(Collection collection, OutputStream outputStream) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            outputStream = m(outputStream, ((b2) it2.next()).f());
        }
        return outputStream;
    }

    static h0 d(Set<org.bouncycastle.asn1.x509.b> set) {
        return new b3((h[]) (org.bouncycastle.asn1.x509.b[]) set.toArray(new org.bouncycastle.asn1.x509.b[set.size()]));
    }

    static OutputStream e(OutputStream outputStream, int i10, boolean z10, int i11) throws IOException {
        f1 f1Var = new f1(outputStream, i10, z10);
        return i11 != 0 ? f1Var.f(new byte[i11]) : f1Var.e();
    }

    static h0 f(List list) {
        i iVar = new i();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iVar.a((h) it2.next());
        }
        return new l1(iVar);
    }

    static h0 g(List list) {
        i iVar = new i();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iVar.a((h) it2.next());
        }
        return new l2(iVar);
    }

    static List h(org.bouncycastle.util.s sVar) throws CMSException {
        ArrayList arrayList = new ArrayList();
        try {
            for (X509AttributeCertificateHolder aSN1Structure : sVar.b((q) null)) {
                arrayList.add(new n2(false, 2, (h) aSN1Structure.toASN1Structure()));
            }
            return arrayList;
        } catch (ClassCastException e10) {
            throw new CMSException("error processing certs", e10);
        }
    }

    static List i(org.bouncycastle.util.s sVar) throws CMSException {
        ArrayList arrayList = new ArrayList();
        try {
            for (Object next : sVar.b((q) null)) {
                if (next instanceof X509CRLHolder) {
                    next = ((X509CRLHolder) next).toASN1Structure();
                } else if (next instanceof k0) {
                    k0 L = k0.L(next);
                    y(L);
                    arrayList.add(new n2(false, 1, (h) L));
                } else if (!(next instanceof n0)) {
                }
                arrayList.add(next);
            }
            return arrayList;
        } catch (ClassCastException e10) {
            throw new CMSException("error processing certs", e10);
        }
    }

    static List j(org.bouncycastle.util.s sVar) throws CMSException {
        ArrayList arrayList = new ArrayList();
        try {
            for (X509CertificateHolder aSN1Structure : sVar.b((q) null)) {
                arrayList.add(aSN1Structure.toASN1Structure());
            }
            return arrayList;
        } catch (ClassCastException e10) {
            throw new CMSException("error processing certs", e10);
        }
    }

    static Collection k(y yVar, org.bouncycastle.util.s sVar) {
        ArrayList arrayList = new ArrayList();
        for (h k0Var : sVar.b((q) null)) {
            k0 k0Var2 = new k0(yVar, k0Var);
            y(k0Var2);
            arrayList.add(new n2(false, 1, (h) k0Var2));
        }
        return arrayList;
    }

    static OutputStream l(OutputStream outputStream) {
        return outputStream == null ? new k1() : outputStream;
    }

    static OutputStream m(OutputStream outputStream, OutputStream outputStream2) {
        return outputStream == null ? l(outputStream2) : outputStream2 == null ? l(outputStream) : new e(outputStream, outputStream2);
    }

    static boolean n(String str) {
        return f22191a.contains(Strings.o(str));
    }

    static boolean o(y yVar) {
        return f22193c.contains(yVar);
    }

    static boolean p(org.bouncycastle.asn1.x509.b bVar, org.bouncycastle.asn1.x509.b bVar2) {
        if (bVar == null || bVar2 == null || !bVar.J().T(bVar2.J())) {
            return false;
        }
        h Q = bVar.Q();
        h Q2 = bVar2.Q();
        return Q != null ? Q.equals(Q2) || (Q.equals(d2.f96091b) && Q2 == null) : Q2 == null || Q2.equals(d2.f96091b);
    }

    static boolean q(y yVar) {
        return f22194d.contains(yVar);
    }

    static boolean r(y yVar) {
        return f22192b.contains(yVar);
    }

    static boolean s(y yVar) {
        return yVar.T(s.Y7) || yVar.T(s.Z7);
    }

    static org.bouncycastle.asn1.cms.n t(InputStream inputStream) throws CMSException {
        return u(new org.bouncycastle.asn1.s(inputStream));
    }

    private static org.bouncycastle.asn1.cms.n u(org.bouncycastle.asn1.s sVar) throws CMSException {
        try {
            org.bouncycastle.asn1.cms.n L = org.bouncycastle.asn1.cms.n.L(sVar.r());
            if (L != null) {
                return L;
            }
            throw new CMSException("No content found.");
        } catch (IOException e10) {
            throw new CMSException("IOException reading content.", e10);
        } catch (ClassCastException e11) {
            throw new CMSException("Malformed content.", e11);
        } catch (IllegalArgumentException e12) {
            throw new CMSException("Malformed content.", e12);
        }
    }

    static org.bouncycastle.asn1.cms.n v(byte[] bArr) throws CMSException {
        return u(new org.bouncycastle.asn1.s(bArr));
    }

    public static byte[] w(InputStream inputStream) throws IOException {
        return c.e(inputStream);
    }

    public static byte[] x(InputStream inputStream, int i10) throws IOException {
        return c.f(inputStream, i10);
    }

    private static void y(k0 k0Var) {
        if (k.F4.T(k0Var.K()) && g.J(k0Var.J()).Q().K() != 0) {
            throw new IllegalArgumentException("cannot add unsuccessful OCSP response to CMS SignedData");
        }
    }
}
