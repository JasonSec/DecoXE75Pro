package org.bouncycastle.cert.ocsp;

import java.io.OutputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;

public class c {

    /* renamed from: b  reason: collision with root package name */
    public static final b f97978b = new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.ocsp.b f97979a;

    public c(org.bouncycastle.asn1.ocsp.b bVar) {
        if (bVar != null) {
            this.f97979a = bVar;
            return;
        }
        throw new IllegalArgumentException("'id' cannot be null");
    }

    public c(o oVar, X509CertificateHolder x509CertificateHolder, BigInteger bigInteger) throws OCSPException {
        this.f97979a = a(oVar, x509CertificateHolder, new t(bigInteger));
    }

    private static org.bouncycastle.asn1.ocsp.b a(o oVar, X509CertificateHolder x509CertificateHolder, t tVar) throws OCSPException {
        try {
            OutputStream outputStream = oVar.getOutputStream();
            outputStream.write(x509CertificateHolder.toASN1Structure().X().G(j.f96487a));
            outputStream.close();
            f2 f2Var = new f2(oVar.c());
            c1 subjectPublicKeyInfo = x509CertificateHolder.getSubjectPublicKeyInfo();
            OutputStream outputStream2 = oVar.getOutputStream();
            outputStream2.write(subjectPublicKeyInfo.T().Z());
            outputStream2.close();
            return new org.bouncycastle.asn1.ocsp.b(oVar.a(), f2Var, new f2(oVar.c()), tVar);
        } catch (Exception e10) {
            throw new OCSPException("problem creating ID: " + e10, e10);
        }
    }

    public static c b(c cVar, BigInteger bigInteger) {
        return new c(new org.bouncycastle.asn1.ocsp.b(cVar.f97979a.J(), cVar.f97979a.S(), cVar.f97979a.Q(), new t(bigInteger)));
    }

    public y c() {
        return this.f97979a.J().J();
    }

    public byte[] d() {
        return this.f97979a.Q().b0();
    }

    public byte[] e() {
        return this.f97979a.S().b0();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f97979a.o().T(((c) obj).f97979a.o());
    }

    public BigInteger f() {
        return this.f97979a.T().c0();
    }

    public boolean g(X509CertificateHolder x509CertificateHolder, p pVar) throws OCSPException {
        try {
            return a(pVar.a(this.f97979a.J()), x509CertificateHolder, this.f97979a.T()).equals(this.f97979a);
        } catch (OperatorCreationException e10) {
            throw new OCSPException("unable to create digest calculator: " + e10.getMessage(), e10);
        }
    }

    public org.bouncycastle.asn1.ocsp.b h() {
        return this.f97979a;
    }

    public int hashCode() {
        return this.f97979a.o().hashCode();
    }
}
