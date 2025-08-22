package com.tplink.apps.network.kasa.base.client.klap;

import android.annotation.SuppressLint;
import com.tplink.cloud.core.https.c;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.z;
import retrofit2.adapter.rxjava2.g;
import retrofit2.t;

public class o implements c.a {

    /* renamed from: e  reason: collision with root package name */
    private static final long f44134e = 30;

    /* renamed from: a  reason: collision with root package name */
    private X509TrustManager f44135a;

    /* renamed from: b  reason: collision with root package name */
    private SSLSocketFactory f44136b;

    /* renamed from: c  reason: collision with root package name */
    private qa.c f44137c;

    /* renamed from: d  reason: collision with root package name */
    private String f44138d;

    class a implements HostnameVerifier {
        a() {
        }

        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    private static class b implements X509TrustManager {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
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

    public o(qa.c cVar, String str) {
        this.f44137c = cVar;
        this.f44138d = str;
    }

    private z a(String str, qa.c cVar) {
        z.b bVar = new z.b();
        bVar.t(new a());
        bVar.m(new qa.a(cVar));
        bVar.a(new p(str));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.C(30, timeUnit);
        bVar.J(30, timeUnit);
        bVar.i(30, timeUnit);
        bVar.r(true);
        b();
        bVar.I(this.f44136b, this.f44135a);
        z d10 = bVar.d();
        d10.l().r(4);
        return d10;
    }

    private void b() {
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            b bVar = new b((a) null);
            this.f44135a = bVar;
            instance.init((KeyManager[]) null, new TrustManager[]{bVar}, (SecureRandom) null);
            this.f44136b = instance.getSocketFactory();
        } catch (GeneralSecurityException e10) {
            throw new RuntimeException(e10);
        }
    }

    public t create() {
        return new t.b().c(this.f44138d).j(a(this.f44138d, this.f44137c)).a(g.d()).f();
    }
}
