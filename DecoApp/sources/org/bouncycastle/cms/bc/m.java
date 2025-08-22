package org.bouncycastle.cms.bc;

import java.io.IOException;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.operator.bc.e;
import org.bouncycastle.operator.bc.q;

public class m extends h {
    public m(X509CertificateHolder x509CertificateHolder) throws IOException {
        super(x509CertificateHolder, (e) new q(x509CertificateHolder.getSubjectPublicKeyInfo().J(), x509CertificateHolder.getSubjectPublicKeyInfo()));
    }

    public m(byte[] bArr, b bVar, c cVar) {
        super(bArr, (e) new q(bVar, cVar));
    }
}
