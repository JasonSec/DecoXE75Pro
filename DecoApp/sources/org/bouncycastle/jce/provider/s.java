package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.h;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.x509.e;
import org.bouncycastle.x509.f;

public class s extends CertPathBuilderSpi {

    /* renamed from: a  reason: collision with root package name */
    private final d f99755a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f99756b;

    /* renamed from: c  reason: collision with root package name */
    private Exception f99757c;

    public s() {
        this(false);
    }

    s(boolean z10) {
        this.f99755a = new b();
        this.f99756b = z10;
    }

    /* access modifiers changed from: protected */
    public CertPathBuilderResult a(X509Certificate x509Certificate, j jVar, List list) {
        CertPathBuilderResult certPathBuilderResult = null;
        if (list.contains(x509Certificate) || jVar.b().contains(x509Certificate)) {
            return null;
        }
        if (jVar.d() != -1 && list.size() - 1 > jVar.d()) {
            return null;
        }
        list.add(x509Certificate);
        try {
            CertificateFactory certificateFactory = new CertificateFactory();
            u uVar = new u(this.f99756b);
            if (e.w(x509Certificate, jVar.a().x(), jVar.a().v())) {
                CertPath engineGenerateCertPath = certificateFactory.engineGenerateCertPath(list);
                PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) uVar.engineValidate(engineGenerateCertPath, jVar);
                return new PKIXCertPathBuilderResult(engineGenerateCertPath, pKIXCertPathValidatorResult.getTrustAnchor(), pKIXCertPathValidatorResult.getPolicyTree(), pKIXCertPathValidatorResult.getPublicKey());
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(jVar.a().p());
            arrayList.addAll(e.g(x509Certificate.getExtensionValue(y.f97631i.d0()), jVar.a().t()));
            HashSet hashSet = new HashSet();
            hashSet.addAll(e.c(x509Certificate, jVar.a().o(), arrayList));
            if (!hashSet.isEmpty()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext() && certPathBuilderResult == null) {
                    certPathBuilderResult = a((X509Certificate) it2.next(), jVar, list);
                }
                if (certPathBuilderResult == null) {
                    list.remove(x509Certificate);
                }
                return certPathBuilderResult;
            }
            throw new AnnotatedException("No issuer certificate for certificate in certification path found.");
        } catch (Exception unused) {
            throw new RuntimeException("Exception creating support classes.");
        } catch (CertificateParsingException e10) {
            throw new AnnotatedException("No additional X.509 stores can be added from certificate locations.", e10);
        } catch (AnnotatedException e11) {
            throw new AnnotatedException("Cannot find issuer certificate for certificate in certification path.", e11);
        } catch (Exception e12) {
            throw new AnnotatedException("Certification path could not be constructed from certificate list.", e12);
        } catch (Exception e13) {
            throw new AnnotatedException("Certification path could not be validated.", e13);
        } catch (AnnotatedException e14) {
            this.f99757c = e14;
        }
    }

    /* renamed from: b */
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new a0(this.f99755a);
    }

    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        j jVar;
        Exception exc;
        j.b bVar;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            k.b bVar2 = new k.b((PKIXParameters) pKIXBuilderParameters);
            if (certPathParameters instanceof f) {
                e eVar = (e) certPathParameters;
                for (h n10 : eVar.e()) {
                    bVar2.n(n10);
                }
                bVar = new j.b(bVar2.q());
                bVar.d(eVar.A());
                bVar.f(eVar.B());
            } else {
                bVar = new j.b(pKIXBuilderParameters);
            }
            jVar = bVar.e();
        } else if (certPathParameters instanceof j) {
            jVar = (j) certPathParameters;
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + j.class.getName() + com.alibaba.android.arouter.utils.b.f17338h);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = e.d(jVar).iterator();
        CertPathBuilderResult certPathBuilderResult = null;
        while (it2.hasNext() && certPathBuilderResult == null) {
            certPathBuilderResult = a((X509Certificate) it2.next(), jVar, arrayList);
        }
        if (certPathBuilderResult != null || (exc = this.f99757c) == null) {
            if (certPathBuilderResult != null || this.f99757c != null) {
                return certPathBuilderResult;
            }
            throw new CertPathBuilderException("Unable to find certificate chain.");
        } else if (exc instanceof AnnotatedException) {
            throw new CertPathBuilderException(this.f99757c.getMessage(), this.f99757c.getCause());
        } else {
            throw new CertPathBuilderException("Possible certificate chain could not be validated.", this.f99757c);
        }
    }
}
