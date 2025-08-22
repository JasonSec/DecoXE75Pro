package org.bouncycastle.cert.ocsp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.ocsp.l;
import org.bouncycastle.asn1.ocsp.p;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.h;
import org.bouncycastle.util.g;

public class a implements g {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.ocsp.a f97966a;

    /* renamed from: b  reason: collision with root package name */
    private l f97967b;

    /* renamed from: c  reason: collision with root package name */
    private z f97968c;

    public a(org.bouncycastle.asn1.ocsp.a aVar) {
        this.f97966a = aVar;
        this.f97967b = aVar.T();
        this.f97968c = z.X(aVar.T().S());
    }

    public X509CertificateHolder[] a() {
        if (this.f97966a.J() == null) {
            return i.f98003a;
        }
        f0 J = this.f97966a.J();
        if (J == null) {
            return i.f98003a;
        }
        int size = J.size();
        X509CertificateHolder[] x509CertificateHolderArr = new X509CertificateHolder[size];
        for (int i10 = 0; i10 != size; i10++) {
            x509CertificateHolderArr[i10] = new X509CertificateHolder(o.K(J.c0(i10)));
        }
        return x509CertificateHolderArr;
    }

    public Set b() {
        return i.b(this.f97968c);
    }

    public y c(org.bouncycastle.asn1.y yVar) {
        z zVar = this.f97968c;
        if (zVar != null) {
            return zVar.L(yVar);
        }
        return null;
    }

    public List d() {
        return i.c(this.f97968c);
    }

    public Set e() {
        return i.d(this.f97968c);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f97966a.equals(((a) obj).f97966a);
    }

    public Date f() {
        return i.a(this.f97967b.L());
    }

    public l g() {
        return new l(this.f97967b.Q());
    }

    public byte[] getEncoded() throws IOException {
        return this.f97966a.getEncoded();
    }

    public n[] h() {
        f0 T = this.f97967b.T();
        int size = T.size();
        n[] nVarArr = new n[size];
        for (int i10 = 0; i10 != size; i10++) {
            nVarArr[i10] = new n(p.L(T.c0(i10)));
        }
        return nVarArr;
    }

    public int hashCode() {
        return this.f97966a.hashCode();
    }

    public byte[] i() {
        return this.f97966a.Q().d0();
    }

    public org.bouncycastle.asn1.y j() {
        return this.f97966a.S().J();
    }

    public b k() {
        return this.f97966a.S();
    }

    public byte[] l() {
        try {
            return this.f97966a.T().G(j.f96487a);
        } catch (IOException unused) {
            return null;
        }
    }

    public int m() {
        return this.f97967b.V().i0() + 1;
    }

    public boolean n() {
        return this.f97968c != null;
    }

    public boolean o(h hVar) throws OCSPException {
        try {
            org.bouncycastle.operator.g a10 = hVar.a(this.f97966a.S());
            OutputStream outputStream = a10.getOutputStream();
            outputStream.write(this.f97966a.T().G(j.f96487a));
            outputStream.close();
            return a10.verify(i());
        } catch (Exception e10) {
            throw new OCSPException("exception processing sig: " + e10, e10);
        }
    }
}
