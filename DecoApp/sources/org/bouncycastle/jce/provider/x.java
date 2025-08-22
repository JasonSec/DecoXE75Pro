package org.bouncycastle.jce.provider;

import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.f;
import org.bouncycastle.x509.l;
import po.a;

class x {
    x() {
    }

    static d a(TrustAnchor trustAnchor) {
        return g(i(trustAnchor).getCA());
    }

    private static byte[] b(X500Principal x500Principal) {
        return n(l(x500Principal).getEncoded());
    }

    static d c(Object obj) {
        return obj instanceof X509Certificate ? e((X509Certificate) obj) : g((X500Principal) ((l) obj).g().b()[0]);
    }

    static d d(X509CRL x509crl) {
        return g(j(x509crl).getIssuerX500Principal());
    }

    static d e(X509Certificate x509Certificate) {
        return x509Certificate instanceof a ? m(((a) x509Certificate).c()) : g(k(x509Certificate).getIssuerX500Principal());
    }

    static d f(X509Certificate x509Certificate) {
        return x509Certificate instanceof a ? m(((a) x509Certificate).e()) : g(k(x509Certificate).getSubjectX500Principal());
    }

    static d g(X500Principal x500Principal) {
        return m(d.L(b(x500Principal)));
    }

    static d h(f fVar, X500Principal x500Principal) {
        return m(d.S(fVar, b(x500Principal)));
    }

    private static TrustAnchor i(TrustAnchor trustAnchor) {
        if (trustAnchor != null) {
            return trustAnchor;
        }
        throw new IllegalStateException();
    }

    private static X509CRL j(X509CRL x509crl) {
        if (x509crl != null) {
            return x509crl;
        }
        throw new IllegalStateException();
    }

    private static X509Certificate k(X509Certificate x509Certificate) {
        if (x509Certificate != null) {
            return x509Certificate;
        }
        throw new IllegalStateException();
    }

    private static X500Principal l(X500Principal x500Principal) {
        if (x500Principal != null) {
            return x500Principal;
        }
        throw new IllegalStateException();
    }

    private static d m(d dVar) {
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException();
    }

    private static byte[] n(byte[] bArr) {
        if (bArr != null) {
            return bArr;
        }
        throw new IllegalStateException();
    }
}
