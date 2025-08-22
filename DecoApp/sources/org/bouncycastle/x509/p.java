package org.bouncycastle.x509;

import java.io.IOException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.q;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.provider.X509CertificateObject;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private final d f102531a = new b();

    /* renamed from: b  reason: collision with root package name */
    private X509Certificate f102532b;

    /* renamed from: c  reason: collision with root package name */
    private X509Certificate f102533c;

    public p(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        this.f102532b = x509Certificate;
        this.f102533c = x509Certificate2;
    }

    public p(q qVar) throws CertificateParsingException {
        if (qVar.J() != null) {
            this.f102532b = new X509CertificateObject(qVar.J());
        }
        if (qVar.L() != null) {
            this.f102533c = new X509CertificateObject(qVar.L());
        }
    }

    public byte[] a() throws CertificateEncodingException {
        o oVar;
        try {
            o oVar2 = null;
            if (this.f102532b != null) {
                oVar = o.K(new s(this.f102532b.getEncoded()).r());
                if (oVar == null) {
                    throw new CertificateEncodingException("unable to get encoding for forward");
                }
            } else {
                oVar = null;
            }
            if (this.f102533c != null) {
                oVar2 = o.K(new s(this.f102533c.getEncoded()).r());
                if (oVar2 == null) {
                    throw new CertificateEncodingException("unable to get encoding for reverse");
                }
            }
            return new q(oVar, oVar2).G(j.f96487a);
        } catch (IllegalArgumentException e10) {
            throw new ExtCertificateEncodingException(e10.toString(), e10);
        } catch (IOException e11) {
            throw new ExtCertificateEncodingException(e11.toString(), e11);
        }
    }

    public X509Certificate b() {
        return this.f102532b;
    }

    public X509Certificate c() {
        return this.f102533c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        X509Certificate x509Certificate = this.f102532b;
        boolean equals = x509Certificate != null ? x509Certificate.equals(pVar.f102532b) : pVar.f102532b == null;
        X509Certificate x509Certificate2 = this.f102533c;
        X509Certificate x509Certificate3 = pVar.f102533c;
        return equals && (x509Certificate2 != null ? x509Certificate2.equals(x509Certificate3) : x509Certificate3 == null);
    }

    public int hashCode() {
        X509Certificate x509Certificate = this.f102532b;
        int i10 = -1;
        if (x509Certificate != null) {
            i10 = -1 ^ x509Certificate.hashCode();
        }
        X509Certificate x509Certificate2 = this.f102533c;
        return x509Certificate2 != null ? (i10 * 17) ^ x509Certificate2.hashCode() : i10;
    }
}
