package org.bouncycastle.cert;

import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.h;

public interface e {
    h a(c1 c1Var) throws OperatorCreationException;

    h b(X509CertificateHolder x509CertificateHolder) throws OperatorCreationException;
}
