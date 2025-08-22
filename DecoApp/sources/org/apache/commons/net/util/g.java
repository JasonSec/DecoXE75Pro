package org.apache.commons.net.util;

import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

public final class g {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final X509Certificate[] f95470a = new X509Certificate[0];

    /* renamed from: b  reason: collision with root package name */
    private static final X509TrustManager f95471b = new a(false);

    /* renamed from: c  reason: collision with root package name */
    private static final X509TrustManager f95472c = new a(true);

    private static class a implements X509TrustManager {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f95473a;

        a(boolean z10) {
            this.f95473a = z10;
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            if (this.f95473a) {
                for (X509Certificate checkValidity : x509CertificateArr) {
                    checkValidity.checkValidity();
                }
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            return g.f95470a;
        }
    }

    public static X509TrustManager b() {
        return f95471b;
    }

    public static X509TrustManager c(KeyStore keyStore) throws GeneralSecurityException {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        instance.init(keyStore);
        return (X509TrustManager) instance.getTrustManagers()[0];
    }

    public static X509TrustManager d() {
        return f95472c;
    }
}
