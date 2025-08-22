package org.bouncycastle.cert.jcajce;

import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.f;
import po.a;

public class g {
    private static byte[] a(X500Principal x500Principal) {
        return h(x500Principal).getEncoded();
    }

    public static d b(X509Certificate x509Certificate) {
        return x509Certificate instanceof a ? i(((a) x509Certificate).c()) : f(x509Certificate.getIssuerX500Principal());
    }

    public static d c(f fVar, X509Certificate x509Certificate) {
        return x509Certificate instanceof a ? d.S(fVar, i(((a) x509Certificate).c())) : g(fVar, x509Certificate.getIssuerX500Principal());
    }

    public static d d(X509Certificate x509Certificate) {
        return x509Certificate instanceof a ? i(((a) x509Certificate).e()) : f(x509Certificate.getSubjectX500Principal());
    }

    public static d e(f fVar, X509Certificate x509Certificate) {
        return x509Certificate instanceof a ? d.S(fVar, i(((a) x509Certificate).e())) : g(fVar, x509Certificate.getSubjectX500Principal());
    }

    public static d f(X500Principal x500Principal) {
        return d.L(a(x500Principal));
    }

    public static d g(f fVar, X500Principal x500Principal) {
        return d.S(fVar, a(x500Principal));
    }

    private static X500Principal h(X500Principal x500Principal) {
        if (x500Principal != null) {
            return x500Principal;
        }
        throw new IllegalStateException();
    }

    private static d i(d dVar) {
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException();
    }
}
