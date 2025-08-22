package org.bouncycastle.pkix.jcajce;

import java.security.PrivateKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import xo.a;

public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private final PrivateKey f101250c;

    /* renamed from: d  reason: collision with root package name */
    private final X509Certificate[] f101251d;

    public b(PrivateKey privateKey, X509Certificate x509Certificate) {
        this(privateKey, new X509Certificate[]{x509Certificate});
    }

    public b(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
        super(h(privateKey), f(x509CertificateArr));
        this.f101250c = privateKey;
        X509Certificate[] x509CertificateArr2 = new X509Certificate[x509CertificateArr.length];
        this.f101251d = x509CertificateArr2;
        System.arraycopy(x509CertificateArr, 0, x509CertificateArr2, 0, x509CertificateArr.length);
    }

    private static X509CertificateHolder[] f(X509Certificate[] x509CertificateArr) {
        int length = x509CertificateArr.length;
        X509CertificateHolder[] x509CertificateHolderArr = new X509CertificateHolder[length];
        int i10 = 0;
        while (i10 != length) {
            try {
                x509CertificateHolderArr[i10] = new JcaX509CertificateHolder(x509CertificateArr[i10]);
                i10++;
            } catch (CertificateEncodingException e10) {
                throw new IllegalArgumentException("Unable to process certificates: " + e10.getMessage());
            }
        }
        return x509CertificateHolderArr;
    }

    private static u h(PrivateKey privateKey) {
        try {
            return u.K(privateKey.getEncoded());
        } catch (Exception unused) {
            return null;
        }
    }

    public PrivateKey g() {
        return this.f101250c;
    }

    public X509Certificate i() {
        return this.f101251d[0];
    }

    public X509Certificate[] j() {
        X509Certificate[] x509CertificateArr = this.f101251d;
        int length = x509CertificateArr.length;
        X509Certificate[] x509CertificateArr2 = new X509Certificate[length];
        System.arraycopy(x509CertificateArr, 0, x509CertificateArr2, 0, length);
        return x509CertificateArr2;
    }
}
