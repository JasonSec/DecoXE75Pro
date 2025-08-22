package org.bouncycastle.cert;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.c;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.asn1.x509.m1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.f;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private m1 f97947a;

    /* renamed from: b  reason: collision with root package name */
    private a0 f97948b;

    public h(X509AttributeCertificateHolder x509AttributeCertificateHolder) {
        m1 m1Var = new m1();
        this.f97947a = m1Var;
        m1Var.j(new t(x509AttributeCertificateHolder.getSerialNumber()));
        this.f97947a.h(c.J(x509AttributeCertificateHolder.getIssuer().f97807a));
        this.f97947a.l(new o(x509AttributeCertificateHolder.getNotBefore()));
        this.f97947a.d(new o(x509AttributeCertificateHolder.getNotAfter()));
        this.f97947a.g(x509AttributeCertificateHolder.getHolder().f97806a);
        boolean[] issuerUniqueID = x509AttributeCertificateHolder.getIssuerUniqueID();
        if (issuerUniqueID != null) {
            this.f97947a.i(c.c(issuerUniqueID));
        }
        e[] attributes = x509AttributeCertificateHolder.getAttributes();
        for (int i10 = 0; i10 != attributes.length; i10++) {
            this.f97947a.b(attributes[i10]);
        }
        this.f97948b = new a0();
        z extensions = x509AttributeCertificateHolder.getExtensions();
        Enumeration a02 = extensions.a0();
        while (a02.hasMoreElements()) {
            this.f97948b.c(extensions.L((y) a02.nextElement()));
        }
    }

    public h(a aVar, b bVar, BigInteger bigInteger, Date date, Date date2) {
        this.f97947a = new m1();
        this.f97948b = new a0();
        this.f97947a.g(aVar.f97806a);
        this.f97947a.h(c.J(bVar.f97807a));
        this.f97947a.j(new t(bigInteger));
        this.f97947a.l(new o(date));
        this.f97947a.d(new o(date2));
    }

    public h(a aVar, b bVar, BigInteger bigInteger, Date date, Date date2, Locale locale) {
        this.f97947a = new m1();
        this.f97948b = new a0();
        this.f97947a.g(aVar.f97806a);
        this.f97947a.h(c.J(bVar.f97807a));
        this.f97947a.j(new t(bigInteger));
        this.f97947a.l(new o(date, locale));
        this.f97947a.d(new o(date2, locale));
    }

    private org.bouncycastle.asn1.x509.y g(y yVar) {
        return this.f97948b.e().L(yVar);
    }

    public h a(y yVar, org.bouncycastle.asn1.h hVar) {
        this.f97947a.b(new e(yVar, new l2(hVar)));
        return this;
    }

    public h b(y yVar, org.bouncycastle.asn1.h[] hVarArr) {
        this.f97947a.b(new e(yVar, new l2(hVarArr)));
        return this;
    }

    public h c(y yVar, boolean z10, org.bouncycastle.asn1.h hVar) throws CertIOException {
        c.a(this.f97948b, yVar, z10, hVar);
        return this;
    }

    public h d(y yVar, boolean z10, byte[] bArr) throws CertIOException {
        this.f97948b.b(yVar, z10, bArr);
        return this;
    }

    public h e(org.bouncycastle.asn1.x509.y yVar) throws CertIOException {
        this.f97948b.c(yVar);
        return this;
    }

    public X509AttributeCertificateHolder f(f fVar) {
        this.f97947a.k(fVar.a());
        if (!this.f97948b.h()) {
            this.f97947a.e(this.f97948b.e());
        }
        return c.h(fVar, this.f97947a.c());
    }

    public org.bouncycastle.asn1.x509.y h(y yVar) {
        return g(yVar);
    }

    public boolean i(y yVar) {
        return g(yVar) != null;
    }

    public h j(y yVar) {
        this.f97948b = c.d(this.f97948b, yVar);
        return this;
    }

    public h k(y yVar, boolean z10, org.bouncycastle.asn1.h hVar) throws CertIOException {
        try {
            this.f97948b = c.e(this.f97948b, new org.bouncycastle.asn1.x509.y(yVar, z10, hVar.o().G(j.f96487a)));
            return this;
        } catch (IOException e10) {
            throw new CertIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    public h l(y yVar, boolean z10, byte[] bArr) throws CertIOException {
        this.f97948b = c.e(this.f97948b, new org.bouncycastle.asn1.x509.y(yVar, z10, bArr));
        return this;
    }

    public h m(org.bouncycastle.asn1.x509.y yVar) throws CertIOException {
        this.f97948b = c.e(this.f97948b, yVar);
        return this;
    }

    public void n(boolean[] zArr) {
        this.f97947a.i(c.c(zArr));
    }
}
