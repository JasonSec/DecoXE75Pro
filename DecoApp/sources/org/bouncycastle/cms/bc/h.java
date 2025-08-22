package org.bouncycastle.cms.bc;

import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.i1;
import org.bouncycastle.operator.bc.e;
import org.bouncycastle.operator.d;

public abstract class h extends i1 {
    public h(X509CertificateHolder x509CertificateHolder, e eVar) {
        super(new y(x509CertificateHolder.toASN1Structure()), (d) eVar);
    }

    public h(byte[] bArr, e eVar) {
        super(bArr, (d) eVar);
    }
}
