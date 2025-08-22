package org.bouncycastle.cert;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.o1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.f;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private o1 f97949a;

    /* renamed from: b  reason: collision with root package name */
    private a0 f97950b;

    public i(d dVar, Date date) {
        this.f97949a = new o1();
        this.f97950b = new a0();
        this.f97949a.l(dVar);
        this.f97949a.r(new j1(date));
    }

    public i(d dVar, Date date, Locale locale) {
        this.f97949a = new o1();
        this.f97950b = new a0();
        this.f97949a.l(dVar);
        this.f97949a.r(new j1(date, locale));
    }

    public i(d dVar, j1 j1Var) {
        this.f97949a = new o1();
        this.f97950b = new a0();
        this.f97949a.l(dVar);
        this.f97949a.r(j1Var);
    }

    public i(X509CRLHolder x509CRLHolder) {
        o1 o1Var = new o1();
        this.f97949a = o1Var;
        o1Var.l(x509CRLHolder.getIssuer());
        this.f97949a.r(new j1(x509CRLHolder.getThisUpdate()));
        Date nextUpdate = x509CRLHolder.getNextUpdate();
        if (nextUpdate != null) {
            this.f97949a.o(new j1(nextUpdate));
        }
        a(x509CRLHolder);
        this.f97950b = new a0();
        z extensions = x509CRLHolder.getExtensions();
        if (extensions != null) {
            Enumeration a02 = extensions.a0();
            while (a02.hasMoreElements()) {
                this.f97950b.c(extensions.L((y) a02.nextElement()));
            }
        }
    }

    private org.bouncycastle.asn1.x509.y i(y yVar) {
        return this.f97950b.e().L(yVar);
    }

    public i a(X509CRLHolder x509CRLHolder) {
        d1 X = x509CRLHolder.toASN1Structure().X();
        if (X != null) {
            Enumeration T = X.T();
            while (T.hasMoreElements()) {
                this.f97949a.e(f0.a0(((h) T.nextElement()).o()));
            }
        }
        return this;
    }

    public i b(BigInteger bigInteger, Date date, int i10) {
        this.f97949a.b(new t(bigInteger), new j1(date), i10);
        return this;
    }

    public i c(BigInteger bigInteger, Date date, int i10, Date date2) {
        this.f97949a.c(new t(bigInteger), new j1(date), i10, new o(date2));
        return this;
    }

    public i d(BigInteger bigInteger, Date date, z zVar) {
        this.f97949a.d(new t(bigInteger), new j1(date), zVar);
        return this;
    }

    public i e(y yVar, boolean z10, h hVar) throws CertIOException {
        c.a(this.f97950b, yVar, z10, hVar);
        return this;
    }

    public i f(y yVar, boolean z10, byte[] bArr) throws CertIOException {
        this.f97950b.b(yVar, z10, bArr);
        return this;
    }

    public i g(org.bouncycastle.asn1.x509.y yVar) throws CertIOException {
        this.f97950b.c(yVar);
        return this;
    }

    public X509CRLHolder h(f fVar) {
        this.f97949a.p(fVar.a());
        if (!this.f97950b.h()) {
            this.f97949a.j(this.f97950b.e());
        }
        return c.i(fVar, this.f97949a.h());
    }

    public org.bouncycastle.asn1.x509.y j(y yVar) {
        return i(yVar);
    }

    public boolean k(y yVar) {
        return i(yVar) != null;
    }

    public i l(y yVar) {
        this.f97950b = c.d(this.f97950b, yVar);
        return this;
    }

    public i m(y yVar, boolean z10, h hVar) throws CertIOException {
        try {
            this.f97950b = c.e(this.f97950b, new org.bouncycastle.asn1.x509.y(yVar, z10, hVar.o().G(j.f96487a)));
            return this;
        } catch (IOException e10) {
            throw new CertIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    public i n(y yVar, boolean z10, byte[] bArr) throws CertIOException {
        this.f97950b = c.e(this.f97950b, new org.bouncycastle.asn1.x509.y(yVar, z10, bArr));
        return this;
    }

    public i o(org.bouncycastle.asn1.x509.y yVar) throws CertIOException {
        this.f97950b = c.e(this.f97950b, yVar);
        return this;
    }

    public i p(Date date) {
        return r(new j1(date));
    }

    public i q(Date date, Locale locale) {
        return r(new j1(date, locale));
    }

    public i r(j1 j1Var) {
        this.f97949a.o(j1Var);
        return this;
    }
}
