package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Set f21921a;

    /* renamed from: b  reason: collision with root package name */
    private static final Set f21922b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f21923c;

    static {
        HashSet hashSet = new HashSet();
        f21921a = hashSet;
        HashSet hashSet2 = new HashSet();
        f21922b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f21923c = hashSet3;
        hashSet.add(r.J9);
        hashSet.add(d.R);
        hashSet.add(d.S);
        hashSet.add(d.T);
        hashSet.add(d.U);
        hashSet2.add(r.I9);
        hashSet2.add(r.H9);
        hashSet2.add(d.N);
        hashSet2.add(d.J);
        hashSet2.add(d.O);
        hashSet2.add(d.K);
        hashSet2.add(d.P);
        hashSet2.add(d.L);
        hashSet2.add(d.Q);
        hashSet2.add(d.M);
        hashSet3.add(org.bouncycastle.asn1.cryptopro.a.E);
        hashSet3.add(org.bouncycastle.asn1.cryptopro.a.f96035m);
        hashSet3.add(vn.a.f98443l);
        hashSet3.add(vn.a.f98444m);
        hashSet3.add(vn.a.f98438g);
        hashSet3.add(vn.a.f98439h);
    }

    a() {
    }

    static PrivateKey a(PrivateKey privateKey) {
        return privateKey instanceof AnnotatedPrivateKey ? a(((AnnotatedPrivateKey) privateKey).getKey()) : privateKey;
    }

    static c b(String str) {
        return str != null ? new c(new m0(str)) : new c(new b());
    }

    static c c(Provider provider) {
        return provider != null ? new c(new n0(provider)) : new c(new b());
    }

    static h d(AlgorithmParameters algorithmParameters) throws CMSException {
        try {
            return org.bouncycastle.jcajce.util.a.a(algorithmParameters);
        } catch (IOException e10) {
            throw new CMSException("cannot extract parameters: " + e10.getMessage(), e10);
        }
    }

    static y e(X509Certificate x509Certificate) throws CertificateEncodingException {
        return new y(o.K(x509Certificate.getEncoded()).Q(), x509Certificate.getSerialNumber());
    }

    static byte[] f(X509Certificate x509Certificate) {
        byte[] extensionValue = x509Certificate.getExtensionValue(org.bouncycastle.asn1.x509.y.f97627e.d0());
        if (extensionValue != null) {
            return z.Z(z.Z(extensionValue).b0()).b0();
        }
        return null;
    }

    static boolean g(org.bouncycastle.asn1.y yVar) {
        return f21922b.contains(yVar);
    }

    static boolean h(org.bouncycastle.asn1.y yVar) {
        return f21923c.contains(yVar);
    }

    static boolean i(org.bouncycastle.asn1.y yVar) {
        return f21921a.contains(yVar);
    }

    static boolean j(org.bouncycastle.asn1.y yVar) {
        return yVar.T(s.Y7) || yVar.T(s.Z7);
    }

    static void k(AlgorithmParameters algorithmParameters, h hVar) throws CMSException {
        try {
            org.bouncycastle.jcajce.util.a.b(algorithmParameters, hVar);
        } catch (IOException e10) {
            throw new CMSException("error encoding algorithm parameters.", e10);
        }
    }
}
