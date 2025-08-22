package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.f0;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.asn1.x509.o0;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jce.g;
import org.bouncycastle.jce.j;
import org.bouncycastle.util.q;

public class a implements CertSelector, q {

    /* renamed from: a  reason: collision with root package name */
    final f0 f102468a;

    public a(int i10, String str, String str2, byte[] bArr) {
        this.f102468a = new f0(new o0(i10, new y(str2), new b(new y(str)), org.bouncycastle.util.a.p(bArr)));
    }

    public a(X509Certificate x509Certificate) throws CertificateParsingException {
        try {
            this.f102468a = new f0(new h0(a(g.b(x509Certificate)), new t(x509Certificate.getSerialNumber())));
        } catch (Exception e10) {
            throw new CertificateParsingException(e10.getMessage());
        }
    }

    public a(X500Principal x500Principal) {
        this(w.c(x500Principal));
    }

    public a(X500Principal x500Principal, BigInteger bigInteger) {
        this(w.c(x500Principal), bigInteger);
    }

    a(org.bouncycastle.asn1.f0 f0Var) {
        this.f102468a = f0.L(f0Var);
    }

    public a(j jVar) {
        this.f102468a = new f0(a(jVar));
    }

    public a(j jVar, BigInteger bigInteger) {
        this.f102468a = new f0(new h0(c0.L(new j2((h) new b0((w1) jVar))), new t(bigInteger)));
    }

    private c0 a(j jVar) {
        return c0.L(new j2((h) new b0((w1) jVar)));
    }

    private Object[] g(b0[] b0VarArr) {
        ArrayList arrayList = new ArrayList(b0VarArr.length);
        for (int i10 = 0; i10 != b0VarArr.length; i10++) {
            if (b0VarArr[i10].n() == 4) {
                try {
                    arrayList.add(new X500Principal(b0VarArr[i10].Q().o().getEncoded()));
                } catch (IOException unused) {
                    throw new RuntimeException("badly formed Name object");
                }
            }
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }

    private Principal[] j(c0 c0Var) {
        Object[] g10 = g(c0Var.S());
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != g10.length; i10++) {
            Object obj = g10[i10];
            if (obj instanceof Principal) {
                arrayList.add(obj);
            }
        }
        return (Principal[]) arrayList.toArray(new Principal[arrayList.size()]);
    }

    private boolean l(j jVar, c0 c0Var) {
        b0[] S = c0Var.S();
        for (int i10 = 0; i10 != S.length; i10++) {
            b0 b0Var = S[i10];
            if (b0Var.n() == 4) {
                try {
                    if (new j(b0Var.Q().o().getEncoded()).equals(jVar)) {
                        return true;
                    }
                } catch (IOException unused) {
                    continue;
                }
            }
        }
        return false;
    }

    public String b() {
        if (this.f102468a.Q() != null) {
            return this.f102468a.Q().J().J().d0();
        }
        return null;
    }

    public Object clone() {
        return new a((org.bouncycastle.asn1.f0) this.f102468a.o());
    }

    public int d() {
        if (this.f102468a.Q() != null) {
            return this.f102468a.Q().K().e0();
        }
        return -1;
    }

    public Principal[] e() {
        if (this.f102468a.K() != null) {
            return j(this.f102468a.K());
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f102468a.equals(((a) obj).f102468a);
    }

    public Principal[] f() {
        if (this.f102468a.J() != null) {
            return j(this.f102468a.J().L());
        }
        return null;
    }

    public byte[] h() {
        if (this.f102468a.Q() != null) {
            return this.f102468a.Q().S().Z();
        }
        return null;
    }

    public boolean h8(Object obj) {
        if (!(obj instanceof X509Certificate)) {
            return false;
        }
        return match((Certificate) obj);
    }

    public int hashCode() {
        return this.f102468a.hashCode();
    }

    public String i() {
        if (this.f102468a.Q() == null) {
            return null;
        }
        this.f102468a.Q().T().d0();
        return null;
    }

    public BigInteger k() {
        if (this.f102468a.J() != null) {
            return this.f102468a.J().S().c0();
        }
        return null;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean match(java.security.cert.Certificate r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof java.security.cert.X509Certificate
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = r5
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            org.bouncycastle.asn1.x509.f0 r2 = r4.f102468a     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.h0 r2 = r2.J()     // Catch:{ CertificateEncodingException -> 0x008e }
            r3 = 1
            if (r2 == 0) goto L_0x003c
            org.bouncycastle.asn1.x509.f0 r5 = r4.f102468a     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.h0 r5 = r5.J()     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.t r5 = r5.S()     // Catch:{ CertificateEncodingException -> 0x008e }
            java.math.BigInteger r2 = r0.getSerialNumber()     // Catch:{ CertificateEncodingException -> 0x008e }
            boolean r5 = r5.f0(r2)     // Catch:{ CertificateEncodingException -> 0x008e }
            if (r5 == 0) goto L_0x003b
            org.bouncycastle.jce.j r5 = org.bouncycastle.jce.g.b(r0)     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.f0 r0 = r4.f102468a     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.h0 r0 = r0.J()     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.c0 r0 = r0.L()     // Catch:{ CertificateEncodingException -> 0x008e }
            boolean r5 = r4.l(r5, r0)     // Catch:{ CertificateEncodingException -> 0x008e }
            if (r5 == 0) goto L_0x003b
            r1 = r3
        L_0x003b:
            return r1
        L_0x003c:
            org.bouncycastle.asn1.x509.f0 r2 = r4.f102468a     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.c0 r2 = r2.K()     // Catch:{ CertificateEncodingException -> 0x008e }
            if (r2 == 0) goto L_0x0055
            org.bouncycastle.jce.j r0 = org.bouncycastle.jce.g.c(r0)     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.f0 r2 = r4.f102468a     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.c0 r2 = r2.K()     // Catch:{ CertificateEncodingException -> 0x008e }
            boolean r0 = r4.l(r0, r2)     // Catch:{ CertificateEncodingException -> 0x008e }
            if (r0 == 0) goto L_0x0055
            return r3
        L_0x0055:
            org.bouncycastle.asn1.x509.f0 r0 = r4.f102468a     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.asn1.x509.o0 r0 = r0.Q()     // Catch:{ CertificateEncodingException -> 0x008e }
            if (r0 == 0) goto L_0x008e
            java.lang.String r0 = r4.b()     // Catch:{  }
            java.lang.String r2 = "BC"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0, r2)     // Catch:{  }
            int r2 = r4.d()     // Catch:{ CertificateEncodingException -> 0x008e }
            if (r2 == 0) goto L_0x0078
            if (r2 == r3) goto L_0x0070
            goto L_0x0083
        L_0x0070:
            byte[] r5 = r5.getEncoded()     // Catch:{ CertificateEncodingException -> 0x008e }
            r0.update(r5)     // Catch:{ CertificateEncodingException -> 0x008e }
            goto L_0x0083
        L_0x0078:
            java.security.PublicKey r5 = r5.getPublicKey()     // Catch:{ CertificateEncodingException -> 0x008e }
            byte[] r5 = r5.getEncoded()     // Catch:{ CertificateEncodingException -> 0x008e }
            r0.update(r5)     // Catch:{ CertificateEncodingException -> 0x008e }
        L_0x0083:
            byte[] r5 = r0.digest()     // Catch:{ CertificateEncodingException -> 0x008e }
            byte[] r0 = r4.h()     // Catch:{ CertificateEncodingException -> 0x008e }
            org.bouncycastle.util.a.g(r5, r0)     // Catch:{ CertificateEncodingException -> 0x008e }
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.a.match(java.security.cert.Certificate):boolean");
    }
}
