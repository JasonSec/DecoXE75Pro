package org.bouncycastle.cert;

import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.f0;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.asn1.x509.o0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.q;

public class a implements q {

    /* renamed from: b  reason: collision with root package name */
    private static p f97805b;

    /* renamed from: a  reason: collision with root package name */
    final f0 f97806a;

    public a(int i10, y yVar, y yVar2, byte[] bArr) {
        this.f97806a = new f0(new o0(i10, yVar2, new b(yVar), org.bouncycastle.util.a.p(bArr)));
    }

    a(org.bouncycastle.asn1.f0 f0Var) {
        this.f97806a = f0.L(f0Var);
    }

    public a(d dVar) {
        this.f97806a = new f0(a(dVar));
    }

    public a(d dVar, BigInteger bigInteger) {
        this.f97806a = new f0(new h0(a(dVar), new t(bigInteger)));
    }

    public a(X509CertificateHolder x509CertificateHolder) {
        this.f97806a = new f0(new h0(a(x509CertificateHolder.getIssuer()), new t(x509CertificateHolder.getSerialNumber())));
    }

    private c0 a(d dVar) {
        return new c0(new b0(dVar));
    }

    private d[] i(b0[] b0VarArr) {
        ArrayList arrayList = new ArrayList(b0VarArr.length);
        for (int i10 = 0; i10 != b0VarArr.length; i10++) {
            if (b0VarArr[i10].n() == 4) {
                arrayList.add(d.L(b0VarArr[i10].Q()));
            }
        }
        return (d[]) arrayList.toArray(new d[arrayList.size()]);
    }

    private boolean k(d dVar, c0 c0Var) {
        b0[] S = c0Var.S();
        for (int i10 = 0; i10 != S.length; i10++) {
            b0 b0Var = S[i10];
            if (b0Var.n() == 4 && d.L(b0Var.Q()).equals(dVar)) {
                return true;
            }
        }
        return false;
    }

    public static void l(p pVar) {
        f97805b = pVar;
    }

    public b b() {
        if (this.f97806a.Q() != null) {
            return this.f97806a.Q().J();
        }
        return null;
    }

    public Object clone() {
        return new a((org.bouncycastle.asn1.f0) this.f97806a.o());
    }

    public int d() {
        if (this.f97806a.Q() != null) {
            return this.f97806a.Q().K().e0();
        }
        return -1;
    }

    public d[] e() {
        if (this.f97806a.K() != null) {
            return i(this.f97806a.K().S());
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
        return this.f97806a.equals(((a) obj).f97806a);
    }

    public d[] f() {
        if (this.f97806a.J() != null) {
            return i(this.f97806a.J().L().S());
        }
        return null;
    }

    public byte[] g() {
        if (this.f97806a.Q() != null) {
            return this.f97806a.Q().S().Z();
        }
        return null;
    }

    public y h() {
        if (this.f97806a.Q() == null) {
            return null;
        }
        new y(this.f97806a.Q().T().d0());
        return null;
    }

    public boolean h8(Object obj) {
        if (!(obj instanceof X509CertificateHolder)) {
            return false;
        }
        X509CertificateHolder x509CertificateHolder = (X509CertificateHolder) obj;
        if (this.f97806a.J() != null) {
            return this.f97806a.J().S().f0(x509CertificateHolder.getSerialNumber()) && k(x509CertificateHolder.getIssuer(), this.f97806a.J().L());
        }
        if (this.f97806a.K() != null && k(x509CertificateHolder.getSubject(), this.f97806a.K())) {
            return true;
        }
        if (this.f97806a.Q() != null) {
            try {
                o a10 = f97805b.a(this.f97806a.Q().J());
                OutputStream outputStream = a10.getOutputStream();
                int d10 = d();
                if (d10 == 0) {
                    outputStream.write(x509CertificateHolder.getSubjectPublicKeyInfo().getEncoded());
                } else if (d10 == 1) {
                    outputStream.write(x509CertificateHolder.getEncoded());
                }
                outputStream.close();
                org.bouncycastle.util.a.g(a10.c(), g());
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f97806a.hashCode();
    }

    public BigInteger j() {
        if (this.f97806a.J() != null) {
            return this.f97806a.J().S().c0();
        }
        return null;
    }
}
