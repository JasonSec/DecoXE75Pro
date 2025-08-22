package org.bouncycastle.cert.bc;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.j;
import org.bouncycastle.crypto.util.r;

public class c extends j {
    public c(d dVar, BigInteger bigInteger, Date date, Date date2, d dVar2, org.bouncycastle.crypto.params.c cVar) throws IOException {
        super(dVar, bigInteger, date, date2, dVar2, r.a(cVar));
    }

    public c(X509CertificateHolder x509CertificateHolder, BigInteger bigInteger, Date date, Date date2, d dVar, org.bouncycastle.crypto.params.c cVar) throws IOException {
        super(x509CertificateHolder.getSubject(), bigInteger, date, date2, dVar, r.a(cVar));
    }
}
