package org.bouncycastle.jce.provider;

import com.alibaba.android.arouter.utils.b;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Principal;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidator;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.s;
import org.bouncycastle.x509.e;
import org.bouncycastle.x509.f;
import org.bouncycastle.x509.l;

public class o extends CertPathBuilderSpi {

    /* renamed from: a  reason: collision with root package name */
    private Exception f99747a;

    private CertPathBuilderResult a(l lVar, X509Certificate x509Certificate, j jVar, List list) {
        CertPathBuilderResult certPathBuilderResult = null;
        if (list.contains(x509Certificate) || jVar.b().contains(x509Certificate)) {
            return null;
        }
        if (jVar.d() != -1 && list.size() - 1 > jVar.d()) {
            return null;
        }
        list.add(x509Certificate);
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509", BouncyCastleProvider.PROVIDER_NAME);
            CertPathValidator instance2 = CertPathValidator.getInstance("RFC3281", BouncyCastleProvider.PROVIDER_NAME);
            try {
                k a10 = jVar.a();
                if (e.w(x509Certificate, a10.x(), a10.v())) {
                    CertPath generateCertPath = instance.generateCertPath(list);
                    PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) instance2.validate(generateCertPath, jVar);
                    return new PKIXCertPathBuilderResult(generateCertPath, pKIXCertPathValidatorResult.getTrustAnchor(), pKIXCertPathValidatorResult.getPolicyTree(), pKIXCertPathValidatorResult.getPublicKey());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(a10.p());
                arrayList.addAll(e.g(x509Certificate.getExtensionValue(y.f97631i.d0()), a10.t()));
                HashSet hashSet = new HashSet();
                hashSet.addAll(e.c(x509Certificate, a10.o(), arrayList));
                if (!hashSet.isEmpty()) {
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext() && certPathBuilderResult == null) {
                        X509Certificate x509Certificate2 = (X509Certificate) it2.next();
                        if (!x509Certificate2.getIssuerX500Principal().equals(x509Certificate2.getSubjectX500Principal())) {
                            certPathBuilderResult = a(lVar, x509Certificate2, jVar, list);
                        }
                    }
                    if (certPathBuilderResult == null) {
                        list.remove(x509Certificate);
                    }
                    return certPathBuilderResult;
                }
                throw new AnnotatedException("No issuer certificate for certificate in certification path found.");
            } catch (CertificateParsingException e10) {
                throw new AnnotatedException("No additional X.509 stores can be added from certificate locations.", e10);
            } catch (AnnotatedException e11) {
                throw new AnnotatedException("Cannot find issuer certificate for certificate in certification path.", e11);
            } catch (Exception e12) {
                throw new AnnotatedException("Certification path could not be constructed from certificate list.", e12);
            } catch (Exception e13) {
                throw new AnnotatedException("Certification path could not be validated.", e13);
            } catch (AnnotatedException e14) {
                this.f99747a = new AnnotatedException("No valid certification path could be build.", e14);
            }
        } catch (Exception unused) {
            throw new RuntimeException("Exception creating support classes.");
        }
    }

    protected static Collection b(org.bouncycastle.x509.k kVar, List list) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        for (Object next : list) {
            if (next instanceof s) {
                try {
                    hashSet.addAll(((s) next).b(kVar));
                } catch (StoreException e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                }
            }
        }
        return hashSet;
    }

    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        j jVar;
        boolean z10 = certPathParameters instanceof PKIXBuilderParameters;
        if (z10 || (certPathParameters instanceof e) || (certPathParameters instanceof j)) {
            List arrayList = new ArrayList();
            if (z10) {
                j.b bVar = new j.b((PKIXBuilderParameters) certPathParameters);
                if (certPathParameters instanceof f) {
                    e eVar = (e) certPathParameters;
                    bVar.d(eVar.A());
                    bVar.f(eVar.B());
                    arrayList = eVar.j();
                }
                jVar = bVar.e();
            } else {
                jVar = (j) certPathParameters;
            }
            ArrayList arrayList2 = new ArrayList();
            k a10 = jVar.a();
            i w10 = a10.w();
            if (w10 instanceof org.bouncycastle.x509.k) {
                try {
                    Collection b10 = b((org.bouncycastle.x509.k) w10, arrayList);
                    if (!b10.isEmpty()) {
                        Iterator it2 = b10.iterator();
                        CertPathBuilderResult certPathBuilderResult = null;
                        while (it2.hasNext() && certPathBuilderResult == null) {
                            l lVar = (l) it2.next();
                            org.bouncycastle.x509.o oVar = new org.bouncycastle.x509.o();
                            Principal[] b11 = lVar.g().b();
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            int i10 = 0;
                            while (i10 < b11.length) {
                                try {
                                    Principal principal = b11[i10];
                                    if (principal instanceof X500Principal) {
                                        oVar.setSubject(((X500Principal) principal).getEncoded());
                                    }
                                    i<? extends Certificate> a11 = new i.b(oVar).a();
                                    e.b(linkedHashSet, a11, a10.o());
                                    e.b(linkedHashSet, a11, a10.p());
                                    i10++;
                                } catch (AnnotatedException e10) {
                                    throw new ExtCertPathBuilderException("Public key certificate for attribute certificate cannot be searched.", e10);
                                } catch (IOException e11) {
                                    throw new ExtCertPathBuilderException("cannot encode X500Principal.", e11);
                                }
                            }
                            if (!linkedHashSet.isEmpty()) {
                                Iterator it3 = linkedHashSet.iterator();
                                while (it3.hasNext() && certPathBuilderResult == null) {
                                    certPathBuilderResult = a(lVar, (X509Certificate) it3.next(), jVar, arrayList2);
                                }
                            } else {
                                throw new CertPathBuilderException("Public key certificate for attribute certificate cannot be found.");
                            }
                        }
                        if (certPathBuilderResult == null && this.f99747a != null) {
                            throw new ExtCertPathBuilderException("Possible certificate chain could not be validated.", this.f99747a);
                        } else if (certPathBuilderResult != null || this.f99747a != null) {
                            return certPathBuilderResult;
                        } else {
                            throw new CertPathBuilderException("Unable to find certificate chain.");
                        }
                    } else {
                        throw new CertPathBuilderException("No attribute certificate found matching targetConstraints.");
                    }
                } catch (AnnotatedException e12) {
                    throw new ExtCertPathBuilderException("Error finding target attribute certificate.", e12);
                }
            } else {
                throw new CertPathBuilderException("TargetConstraints must be an instance of " + org.bouncycastle.x509.k.class.getName() + " for " + getClass().getName() + " class.");
            }
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + j.class.getName() + b.f17338h);
        }
    }
}
