package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;
import org.bouncycastle.jcajce.f;
import org.bouncycastle.jcajce.g;

class e0 implements f {

    /* renamed from: a  reason: collision with root package name */
    private final PKIXCertPathChecker f99691a;

    public e0(PKIXCertPathChecker pKIXCertPathChecker) {
        this.f99691a = pKIXCertPathChecker;
    }

    public void a(g gVar) throws CertPathValidatorException {
        this.f99691a.init(false);
    }

    public void check(Certificate certificate) throws CertPathValidatorException {
        this.f99691a.check(certificate);
    }

    public void setParameter(String str, Object obj) {
    }
}
