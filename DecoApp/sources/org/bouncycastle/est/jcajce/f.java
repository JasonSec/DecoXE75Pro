package org.bouncycastle.est.jcajce;

import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CRL;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertStore;
import java.security.cert.CertificateException;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Set;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.asn1.x509.j0;
import org.bouncycastle.asn1.x509.k0;
import org.bouncycastle.asn1.x509.x;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class f {

    static class a implements X509TrustManager {
        a() {
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    static class b implements X509TrustManager {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Set f98149a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CRL[] f98150b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ X509Certificate[] f98151c;

        b(Set set, CRL[] crlArr, X509Certificate[] x509CertificateArr) {
            this.f98149a = set;
            this.f98150b = crlArr;
            this.f98151c = x509CertificateArr;
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                CertStore instance = CertStore.getInstance("Collection", new CollectionCertStoreParameters(Arrays.asList(x509CertificateArr)), BouncyCastleProvider.PROVIDER_NAME);
                CertPathBuilder instance2 = CertPathBuilder.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME);
                X509CertSelector x509CertSelector = new X509CertSelector();
                x509CertSelector.setCertificate(x509CertificateArr[0]);
                PKIXBuilderParameters pKIXBuilderParameters = new PKIXBuilderParameters(this.f98149a, x509CertSelector);
                pKIXBuilderParameters.addCertStore(instance);
                if (this.f98150b != null) {
                    pKIXBuilderParameters.setRevocationEnabled(true);
                    pKIXBuilderParameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(Arrays.asList(this.f98150b))));
                } else {
                    pKIXBuilderParameters.setRevocationEnabled(false);
                }
                PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) instance2.build(pKIXBuilderParameters);
                f.d(x509CertificateArr[0]);
            } catch (CertificateException e10) {
                throw e10;
            } catch (GeneralSecurityException e11) {
                throw new CertificateException("unable to process certificates: " + e11.getMessage(), e11);
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            X509Certificate[] x509CertificateArr = this.f98151c;
            int length = x509CertificateArr.length;
            X509Certificate[] x509CertificateArr2 = new X509Certificate[length];
            System.arraycopy(x509CertificateArr, 0, x509CertificateArr2, 0, length);
            return x509CertificateArr2;
        }
    }

    public static KeyManagerFactory a(String str, String str2, KeyStore keyStore, char[] cArr) throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
        KeyManagerFactory keyManagerFactory;
        if (str == null && str2 == null) {
            str = KeyManagerFactory.getDefaultAlgorithm();
        } else if (str2 != null) {
            keyManagerFactory = KeyManagerFactory.getInstance(str, str2);
            keyManagerFactory.init(keyStore, cArr);
            return keyManagerFactory;
        }
        keyManagerFactory = KeyManagerFactory.getInstance(str);
        keyManagerFactory.init(keyStore, cArr);
        return keyManagerFactory;
    }

    public static X509TrustManager[] b(Set<TrustAnchor> set, CRL[] crlArr) {
        X509Certificate[] x509CertificateArr = new X509Certificate[set.size()];
        int i10 = 0;
        for (TrustAnchor trustedCert : set) {
            x509CertificateArr[i10] = trustedCert.getTrustedCert();
            i10++;
        }
        return new X509TrustManager[]{new b(set, crlArr, x509CertificateArr)};
    }

    public static X509TrustManager c() {
        return new a();
    }

    public static void d(X509Certificate x509Certificate) throws CertificateException {
        try {
            X509CertificateHolder x509CertificateHolder = new X509CertificateHolder(x509Certificate.getEncoded());
            k0 J = k0.J(x509CertificateHolder.getExtensions());
            if (J != null) {
                if (J.Q(4)) {
                    throw new CertificateException("Key usage must not contain keyCertSign");
                } else if (!J.Q(128)) {
                    if (!J.Q(32)) {
                        throw new CertificateException("Key usage must be none, digitalSignature or keyEncipherment");
                    }
                }
            }
            x J2 = x.J(x509CertificateHolder.getExtensions());
            if (J2 != null && !J2.S(j0.f97328d) && !J2.S(j0.f97349y)) {
                if (!J2.S(j0.f97350z)) {
                    throw new CertificateException("Certificate extended key usage must include serverAuth, msSGC or nsSGC");
                }
            }
        } catch (CertificateException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new CertificateException(e11.getMessage(), e11);
        }
    }
}
