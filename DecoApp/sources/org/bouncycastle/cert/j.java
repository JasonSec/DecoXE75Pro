package org.bouncycastle.cert;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.f;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private p1 f97951a;

    /* renamed from: b  reason: collision with root package name */
    private a0 f97952b;

    public j(d dVar, BigInteger bigInteger, Date date, Date date2, Locale locale, d dVar2, c1 c1Var) {
        this(dVar, bigInteger, new j1(date, locale), new j1(date2, locale), dVar2, c1Var);
    }

    public j(d dVar, BigInteger bigInteger, Date date, Date date2, d dVar2, c1 c1Var) {
        this(dVar, bigInteger, new j1(date), new j1(date2), dVar2, c1Var);
    }

    public j(d dVar, BigInteger bigInteger, j1 j1Var, j1 j1Var2, d dVar2, c1 c1Var) {
        p1 p1Var = new p1();
        this.f97951a = p1Var;
        p1Var.i(new t(bigInteger));
        this.f97951a.f(dVar);
        this.f97951a.l(j1Var);
        this.f97951a.c(j1Var2);
        this.f97951a.m(dVar2);
        this.f97951a.o(c1Var);
        this.f97952b = new a0();
    }

    public j(X509CertificateHolder x509CertificateHolder) {
        p1 p1Var = new p1();
        this.f97951a = p1Var;
        p1Var.i(new t(x509CertificateHolder.getSerialNumber()));
        this.f97951a.f(x509CertificateHolder.getIssuer());
        this.f97951a.l(new j1(x509CertificateHolder.getNotBefore()));
        this.f97951a.c(new j1(x509CertificateHolder.getNotAfter()));
        this.f97951a.m(x509CertificateHolder.getSubject());
        this.f97951a.o(x509CertificateHolder.getSubjectPublicKeyInfo());
        this.f97952b = new a0();
        z extensions = x509CertificateHolder.getExtensions();
        Enumeration a02 = extensions.a0();
        while (a02.hasMoreElements()) {
            this.f97952b.c(extensions.L((y) a02.nextElement()));
        }
    }

    static u1 d(boolean[] zArr) {
        byte[] bArr = new byte[((zArr.length + 7) / 8)];
        for (int i10 = 0; i10 != zArr.length; i10++) {
            int i11 = i10 / 8;
            bArr[i11] = (byte) (bArr[i11] | (zArr[i10] ? 1 << (7 - (i10 % 8)) : 0));
        }
        int length = zArr.length % 8;
        return length == 0 ? new u1(bArr) : new u1(bArr, 8 - length);
    }

    private org.bouncycastle.asn1.x509.y g(y yVar) {
        return this.f97952b.e().L(yVar);
    }

    private static byte[] h(f fVar, w wVar) throws IOException {
        OutputStream outputStream = fVar.getOutputStream();
        wVar.E(outputStream, org.bouncycastle.asn1.j.f96487a);
        outputStream.close();
        return fVar.getSignature();
    }

    private static o i(e1 e1Var, b bVar, byte[] bArr) {
        i iVar = new i();
        iVar.a(e1Var);
        iVar.a(bVar);
        iVar.a(new u1(bArr));
        return o.K(new j2(iVar));
    }

    public j a(y yVar, boolean z10, h hVar) throws CertIOException {
        try {
            this.f97952b.a(yVar, z10, hVar);
            return this;
        } catch (IOException e10) {
            throw new CertIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    public j b(y yVar, boolean z10, byte[] bArr) throws CertIOException {
        this.f97952b.b(yVar, z10, bArr);
        return this;
    }

    public j c(org.bouncycastle.asn1.x509.y yVar) throws CertIOException {
        this.f97952b.c(yVar);
        return this;
    }

    public X509CertificateHolder e(f fVar) {
        this.f97951a.j(fVar.a());
        if (!this.f97952b.h()) {
            this.f97951a.d(this.f97952b.e());
        }
        try {
            e1 a10 = this.f97951a.a();
            return new X509CertificateHolder(i(a10, fVar.a(), h(fVar, a10)));
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot produce certificate signature");
        }
    }

    public j f(y yVar, boolean z10, X509CertificateHolder x509CertificateHolder) {
        org.bouncycastle.asn1.x509.y L = x509CertificateHolder.toASN1Structure().Z().K().L(yVar);
        if (L != null) {
            this.f97952b.b(yVar, z10, L.Q().b0());
            return this;
        }
        throw new NullPointerException("extension " + yVar + " not present");
    }

    public org.bouncycastle.asn1.x509.y j(y yVar) {
        return g(yVar);
    }

    public boolean k(y yVar) {
        return g(yVar) != null;
    }

    public j l(y yVar) {
        this.f97952b = c.d(this.f97952b, yVar);
        return this;
    }

    public j m(y yVar, boolean z10, h hVar) throws CertIOException {
        try {
            this.f97952b = c.e(this.f97952b, new org.bouncycastle.asn1.x509.y(yVar, z10, hVar.o().G(org.bouncycastle.asn1.j.f96487a)));
            return this;
        } catch (IOException e10) {
            throw new CertIOException("cannot encode extension: " + e10.getMessage(), e10);
        }
    }

    public j n(y yVar, boolean z10, byte[] bArr) throws CertIOException {
        this.f97952b = c.e(this.f97952b, new org.bouncycastle.asn1.x509.y(yVar, z10, bArr));
        return this;
    }

    public j o(org.bouncycastle.asn1.x509.y yVar) throws CertIOException {
        this.f97952b = c.e(this.f97952b, yVar);
        return this;
    }

    public j p(boolean[] zArr) {
        this.f97951a.h(d(zArr));
        return this;
    }

    public j q(boolean[] zArr) {
        this.f97951a.p(d(zArr));
        return this;
    }
}
