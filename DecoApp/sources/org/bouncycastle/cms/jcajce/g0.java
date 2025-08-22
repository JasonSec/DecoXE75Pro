package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.cms.i1;
import org.bouncycastle.operator.d;
import org.bouncycastle.operator.jcajce.f;

public class g0 extends i1 {
    public g0(X509Certificate x509Certificate) throws CertificateEncodingException {
        super(new y(new JcaX509CertificateHolder(x509Certificate).toASN1Structure()), (d) new f(x509Certificate));
    }

    public g0(X509Certificate x509Certificate, b bVar) throws CertificateEncodingException {
        super(new y(new JcaX509CertificateHolder(x509Certificate).toASN1Structure()), (d) new f(bVar, x509Certificate.getPublicKey()));
    }

    public g0(X509Certificate x509Certificate, d dVar) throws CertificateEncodingException {
        super(new y(new JcaX509CertificateHolder(x509Certificate).toASN1Structure()), dVar);
    }

    public g0(byte[] bArr, PublicKey publicKey) {
        super(bArr, (d) new f(publicKey));
    }

    public g0(byte[] bArr, b bVar, PublicKey publicKey) {
        super(bArr, (d) new f(bVar, publicKey));
    }

    public g0(byte[] bArr, d dVar) {
        super(bArr, dVar);
    }

    public g0 b(org.bouncycastle.asn1.y yVar, String str) {
        ((f) this.f21905a).f(yVar, str);
        return this;
    }

    public g0 c(String str) {
        ((f) this.f21905a).g(str);
        return this;
    }

    public g0 d(Provider provider) {
        ((f) this.f21905a).h(provider);
        return this;
    }
}
