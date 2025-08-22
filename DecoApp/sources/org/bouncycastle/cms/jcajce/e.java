package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.cert.X509CertSelector;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.a2;
import org.bouncycastle.cms.h1;

public class e {
    public h1 a(X509CertSelector x509CertSelector) {
        try {
            return x509CertSelector.getSubjectKeyIdentifier() != null ? new h1(d.L(x509CertSelector.getIssuerAsBytes()), x509CertSelector.getSerialNumber(), z.Z(x509CertSelector.getSubjectKeyIdentifier()).b0()) : new h1(d.L(x509CertSelector.getIssuerAsBytes()), x509CertSelector.getSerialNumber());
        } catch (IOException e10) {
            throw new IllegalArgumentException("unable to convert issuer: " + e10.getMessage());
        }
    }

    public a2 b(X509CertSelector x509CertSelector) {
        try {
            return x509CertSelector.getSubjectKeyIdentifier() != null ? new a2(d.L(x509CertSelector.getIssuerAsBytes()), x509CertSelector.getSerialNumber(), z.Z(x509CertSelector.getSubjectKeyIdentifier()).b0()) : new a2(d.L(x509CertSelector.getIssuerAsBytes()), x509CertSelector.getSerialNumber());
        } catch (IOException e10) {
            throw new IllegalArgumentException("unable to convert issuer: " + e10.getMessage());
        }
    }
}
