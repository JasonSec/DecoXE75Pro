package com.tplink.apps.network.tapo.transport.http;

import android.annotation.SuppressLint;
import com.tplink.apps.network.tapo.transport.http.cookie.CookieJarImpl;
import com.tplink.apps.network.tapo.transport.http.cookie.CookieStore;
import com.tplink.apps.network.tapo.transport.http.interceptor.RequestInterceptor;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.z;

public class RetrofitFactory {
    private static final long TIMEOUT = 30;
    private SSLSocketFactory sslSocketFactory;
    private X509TrustManager trustManager;

    private static class TrustAllManager implements X509TrustManager {
        private TrustAllManager() {
        }

        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            if (x509CertificateArr == null || x509CertificateArr.length == 0) {
                throw new IllegalArgumentException("Certificate is null or empty");
            } else if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("Authtype is null or empty");
            } else if (!str.equalsIgnoreCase("ECDHE_RSA") && !str.equalsIgnoreCase("ECDHE_ECDSA") && !str.equalsIgnoreCase("RSA") && !str.equalsIgnoreCase("ECDSA")) {
                throw new CertificateException("Certificate is not trust");
            }
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public RetrofitFactory(InputStream inputStream) {
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            this.trustManager = inputStream != null ? trustManagerForCertificates(inputStream) : new TrustAllManager();
            instance.init((KeyManager[]) null, new TrustManager[]{this.trustManager}, (SecureRandom) null);
            this.sslSocketFactory = instance.getSocketFactory();
        } catch (GeneralSecurityException e10) {
            throw new RuntimeException(e10);
        }
    }

    private KeyStore newEmptyKeyStore(char[] cArr) throws GeneralSecurityException {
        try {
            KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
            instance.load((InputStream) null, cArr);
            return instance;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    private X509TrustManager trustManagerForCertificates(InputStream inputStream) throws GeneralSecurityException {
        Collection<? extends Certificate> generateCertificates = CertificateFactory.getInstance("X.509").generateCertificates(inputStream);
        if (!generateCertificates.isEmpty()) {
            char[] charArray = CaptivePortalAnalysisBean.AuthenticationType.PASSWORD.toCharArray();
            KeyStore newEmptyKeyStore = newEmptyKeyStore(charArray);
            int i10 = 0;
            for (Certificate certificateEntry : generateCertificates) {
                newEmptyKeyStore.setCertificateEntry(Integer.toString(i10), certificateEntry);
                i10++;
            }
            KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()).init(newEmptyKeyStore, charArray);
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init(newEmptyKeyStore);
            TrustManager[] trustManagers = instance.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager2 = trustManagers[0];
                if (trustManager2 instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager2;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        }
        throw new IllegalArgumentException("expected non-empty set of trusted certificates");
    }

    public z create(String str, CookieStore cookieStore) {
        z.b bVar = new z.b();
        bVar.t(new HostnameVerifier() {
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        });
        bVar.m(new CookieJarImpl(cookieStore));
        bVar.a(new RequestInterceptor(str));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.C(30, timeUnit);
        bVar.J(30, timeUnit);
        bVar.i(30, timeUnit);
        bVar.I(this.sslSocketFactory, this.trustManager);
        z d10 = bVar.d();
        d10.l().r(4);
        return d10;
    }
}
