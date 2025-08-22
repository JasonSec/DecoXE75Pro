package org.bouncycastle.cert.ocsp;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Exception;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.ocsp.f;
import org.bouncycastle.asn1.ocsp.i;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.cert.CertIOException;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.h;

public class e {

    /* renamed from: c  reason: collision with root package name */
    private static final X509CertificateHolder[] f97981c = new X509CertificateHolder[0];

    /* renamed from: a  reason: collision with root package name */
    private f f97982a;

    /* renamed from: b  reason: collision with root package name */
    private z f97983b;

    public e(f fVar) {
        this.f97982a = fVar;
        this.f97983b = fVar.Q().L();
    }

    private e(s sVar) throws IOException {
        try {
            f J = f.J(sVar.r());
            this.f97982a = J;
            if (J != null) {
                this.f97983b = J.Q().L();
                return;
            }
            throw new CertIOException("malformed request: no request data found");
        } catch (IllegalArgumentException e10) {
            throw new CertIOException("malformed request: " + e10.getMessage(), e10);
        } catch (ClassCastException e11) {
            throw new CertIOException("malformed request: " + e11.getMessage(), e11);
        } catch (ASN1Exception e12) {
            throw new CertIOException("malformed request: " + e12.getMessage(), e12);
        }
    }

    public e(byte[] bArr) throws IOException {
        this(new s(bArr));
    }

    public X509CertificateHolder[] a() {
        if (this.f97982a.L() == null) {
            return f97981c;
        }
        f0 J = this.f97982a.L().J();
        if (J == null) {
            return f97981c;
        }
        int size = J.size();
        X509CertificateHolder[] x509CertificateHolderArr = new X509CertificateHolder[size];
        for (int i10 = 0; i10 != size; i10++) {
            x509CertificateHolderArr[i10] = new X509CertificateHolder(o.K(J.c0(i10)));
        }
        return x509CertificateHolderArr;
    }

    public Set b() {
        return i.b(this.f97983b);
    }

    public byte[] c() throws IOException {
        return this.f97982a.getEncoded();
    }

    public y d(org.bouncycastle.asn1.y yVar) {
        z zVar = this.f97983b;
        if (zVar != null) {
            return zVar.L(yVar);
        }
        return null;
    }

    public List e() {
        return i.c(this.f97983b);
    }

    public Set f() {
        return i.d(this.f97983b);
    }

    public j[] g() {
        f0 Q = this.f97982a.Q().Q();
        int size = Q.size();
        j[] jVarArr = new j[size];
        for (int i10 = 0; i10 != size; i10++) {
            jVarArr[i10] = new j(i.J(Q.c0(i10)));
        }
        return jVarArr;
    }

    public b0 h() {
        return b0.K(this.f97982a.Q().S());
    }

    public byte[] i() {
        if (!n()) {
            return null;
        }
        return this.f97982a.L().Q().d0();
    }

    public org.bouncycastle.asn1.y j() {
        if (!n()) {
            return null;
        }
        return this.f97982a.L().S().J();
    }

    public int k() {
        return this.f97982a.Q().T().i0() + 1;
    }

    public boolean l() {
        return this.f97983b != null;
    }

    public boolean m(h hVar) throws OCSPException {
        if (n()) {
            try {
                g a10 = hVar.a(this.f97982a.L().S());
                a10.getOutputStream().write(this.f97982a.Q().G(j.f96487a));
                return a10.verify(i());
            } catch (Exception e10) {
                throw new OCSPException("exception processing signature: " + e10, e10);
            }
        } else {
            throw new OCSPException("attempt to verify signature on unsigned object");
        }
    }

    public boolean n() {
        return this.f97982a.L() != null;
    }
}
