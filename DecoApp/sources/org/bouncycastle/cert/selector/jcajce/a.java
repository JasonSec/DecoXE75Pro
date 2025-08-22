package org.bouncycastle.cert.selector.jcajce;

import java.io.IOException;
import java.security.cert.X509CertSelector;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.selector.d;

public class a {
    public d a(X509CertSelector x509CertSelector) {
        try {
            return x509CertSelector.getSubjectKeyIdentifier() != null ? new d(org.bouncycastle.asn1.x500.d.L(x509CertSelector.getIssuerAsBytes()), x509CertSelector.getSerialNumber(), z.Z(x509CertSelector.getSubjectKeyIdentifier()).b0()) : new d(org.bouncycastle.asn1.x500.d.L(x509CertSelector.getIssuerAsBytes()), x509CertSelector.getSerialNumber());
        } catch (IOException e10) {
            throw new IllegalArgumentException("unable to convert issuer: " + e10.getMessage());
        }
    }
}
