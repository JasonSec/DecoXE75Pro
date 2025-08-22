package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.x509.f;
import org.bouncycastle.x509.l;

public class p extends CertPathValidatorSpi {

    /* renamed from: a  reason: collision with root package name */
    private final d f99749a = new b();

    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        k kVar;
        boolean z10 = certPathParameters instanceof f;
        if (z10 || (certPathParameters instanceof k)) {
            Set hashSet = new HashSet();
            Set hashSet2 = new HashSet();
            Set hashSet3 = new HashSet();
            HashSet hashSet4 = new HashSet();
            if (certPathParameters instanceof PKIXParameters) {
                k.b bVar = new k.b((PKIXParameters) certPathParameters);
                if (z10) {
                    f fVar = (f) certPathParameters;
                    bVar.v(fVar.p());
                    bVar.w(fVar.n());
                    hashSet = fVar.f();
                    hashSet2 = fVar.i();
                    hashSet3 = fVar.h();
                }
                kVar = bVar.q();
            } else {
                kVar = (k) certPathParameters;
            }
            k kVar2 = kVar;
            Date date = new Date();
            Date t10 = e.t(kVar2, date);
            i w10 = kVar2.w();
            if (w10 instanceof org.bouncycastle.x509.k) {
                l g10 = ((org.bouncycastle.x509.k) w10).g();
                CertPath d10 = c0.d(g10, kVar2);
                CertPathValidatorResult e10 = c0.e(certPath, kVar2);
                X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(0);
                c0.f(x509Certificate, kVar2);
                c0.g(x509Certificate, hashSet4);
                c0.h(g10, t10);
                c0.i(g10, certPath, d10, kVar2, hashSet);
                c0.a(g10, hashSet2, hashSet3);
                c0.c(g10, kVar2, date, t10, x509Certificate, certPath.getCertificates(), this.f99749a);
                return e10;
            }
            throw new InvalidAlgorithmParameterException("TargetConstraints must be an instance of " + org.bouncycastle.x509.k.class.getName() + " for " + getClass().getName() + " class.");
        }
        throw new InvalidAlgorithmParameterException("Parameters must be a " + f.class.getName() + " instance.");
    }
}
