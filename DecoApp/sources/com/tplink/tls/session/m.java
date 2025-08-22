package com.tplink.tls.session;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.p0;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;

public class m implements X509TrustManager {

    /* renamed from: a  reason: collision with root package name */
    private final X509TrustManager f57783a;

    /* renamed from: b  reason: collision with root package name */
    private final String f57784b;

    public m(String str, String str2) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        KeyStore instance2 = KeyStore.getInstance(KeyStore.getDefaultType());
        instance2.load((InputStream) null, (char[]) null);
        instance2.setCertificateEntry("ca", (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8))));
        instance.init(instance2);
        this.f57783a = (X509TrustManager) instance.getTrustManagers()[0];
        this.f57784b = str2;
    }

    private String a(z zVar) {
        if (zVar == null) {
            return null;
        }
        for (b0 b0Var : c0.K(zVar, y.f97630h).S()) {
            if (b0Var.n() == 0) {
                return new String(org.bouncycastle.asn1.z.Z(p0.J(b0Var.Q()).L()).b0(), StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        this.f57783a.checkClientTrusted(x509CertificateArr, str);
    }

    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        try {
            this.f57783a.checkServerTrusted(x509CertificateArr, str);
        } catch (CertificateException e10) {
            if (e10.getCause() instanceof CertificateExpiredException) {
                g.b(3, "TlaTrustManager", "TLS cert was expired " + e10);
            } else {
                throw e10;
            }
        }
        String a10 = a(new JcaX509CertificateHolder(x509CertificateArr[0]).getExtensions());
        if (a10 == null || !a10.contains(this.f57784b)) {
            throw new CertificateException("Mismatched SAN in TLS Cert");
        }
    }

    public X509Certificate[] getAcceptedIssuers() {
        return this.f57783a.getAcceptedIssuers();
    }
}
