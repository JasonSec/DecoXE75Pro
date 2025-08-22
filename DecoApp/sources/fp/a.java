package fp;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.i;
import org.bouncycastle.asn1.x509.t1;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jce.g;

public class a extends i {
    public a(PublicKey publicKey) throws InvalidKeyException {
        super(W(publicKey));
    }

    public a(X509Certificate x509Certificate) throws CertificateParsingException {
        super(V(x509Certificate));
    }

    public a(t1 t1Var) {
        super((f0) t1Var.b());
    }

    public a(y yVar) {
        super((f0) yVar.T());
    }

    public a(byte[] bArr) throws IOException {
        super((f0) b.a(bArr));
    }

    private static f0 V(X509Certificate x509Certificate) throws CertificateParsingException {
        try {
            if (x509Certificate.getVersion() != 3) {
                return (f0) new i(c1.L(x509Certificate.getPublicKey().getEncoded()), new c0(new b0((w1) g.b(x509Certificate))), x509Certificate.getSerialNumber()).o();
            }
            b0 b0Var = new b0((w1) g.b(x509Certificate));
            byte[] extensionValue = x509Certificate.getExtensionValue(y.f97627e.d0());
            return extensionValue != null ? (f0) new i(((z) b.a(extensionValue)).b0(), new c0(b0Var), x509Certificate.getSerialNumber()).o() : (f0) new i(c1.L(x509Certificate.getPublicKey().getEncoded()), new c0(b0Var), x509Certificate.getSerialNumber()).o();
        } catch (Exception e10) {
            throw new CertificateParsingException("Exception extracting certificate details: " + e10.toString());
        }
    }

    private static f0 W(PublicKey publicKey) throws InvalidKeyException {
        try {
            return (f0) new i(c1.L(publicKey.getEncoded())).o();
        } catch (Exception e10) {
            throw new InvalidKeyException("can't process key: " + e10);
        }
    }
}
