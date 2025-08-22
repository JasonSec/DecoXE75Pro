package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.l1;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class x {

    /* renamed from: a  reason: collision with root package name */
    private final d f102552a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final CertificateFactory f102553b = new CertificateFactory();

    /* renamed from: c  reason: collision with root package name */
    private l1 f102554c = new l1();

    /* renamed from: d  reason: collision with root package name */
    private y f102555d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f102556e;

    /* renamed from: f  reason: collision with root package name */
    private String f102557f;

    private X509Certificate e(e1 e1Var, byte[] bArr) throws CertificateEncodingException {
        i iVar = new i();
        iVar.a(e1Var);
        iVar.a(this.f102556e);
        iVar.a(new u1(bArr));
        try {
            return (X509Certificate) this.f102553b.engineGenerateCertificate(new ByteArrayInputStream(new j2(iVar).G(j.f96487a)));
        } catch (Exception e10) {
            throw new ExtCertificateEncodingException("exception producing certificate object", e10);
        }
    }

    public X509Certificate a(PrivateKey privateKey) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return d(privateKey, (SecureRandom) null);
    }

    public X509Certificate b(PrivateKey privateKey, String str) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return c(privateKey, str, (SecureRandom) null);
    }

    public X509Certificate c(PrivateKey privateKey, String str, SecureRandom secureRandom) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        e1 a10 = this.f102554c.a();
        try {
            return e(a10, w.a(this.f102555d, this.f102557f, str, privateKey, secureRandom, a10));
        } catch (IOException e10) {
            throw new ExtCertificateEncodingException("exception encoding TBS cert", e10);
        }
    }

    public X509Certificate d(PrivateKey privateKey, SecureRandom secureRandom) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        e1 a10 = this.f102554c.a();
        try {
            return e(a10, w.b(this.f102555d, this.f102557f, privateKey, secureRandom, a10));
        } catch (IOException e10) {
            throw new ExtCertificateEncodingException("exception encoding TBS cert", e10);
        }
    }

    public X509Certificate f(PrivateKey privateKey) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return h(privateKey, BouncyCastleProvider.PROVIDER_NAME, (SecureRandom) null);
        } catch (NoSuchProviderException unused) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public X509Certificate g(PrivateKey privateKey, String str) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        return h(privateKey, str, (SecureRandom) null);
    }

    public X509Certificate h(PrivateKey privateKey, String str, SecureRandom secureRandom) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        try {
            return c(privateKey, str, secureRandom);
        } catch (NoSuchProviderException e10) {
            throw e10;
        } catch (SignatureException e11) {
            throw e11;
        } catch (InvalidKeyException e12) {
            throw e12;
        } catch (GeneralSecurityException e13) {
            throw new SecurityException("exception: " + e13);
        }
    }

    public X509Certificate i(PrivateKey privateKey, SecureRandom secureRandom) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return h(privateKey, BouncyCastleProvider.PROVIDER_NAME, secureRandom);
        } catch (NoSuchProviderException unused) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public Iterator j() {
        return w.e();
    }

    public void k() {
        this.f102554c = new l1();
    }

    public void l(X500Principal x500Principal) {
        try {
            this.f102554c.e(new org.bouncycastle.jce.j(x500Principal.getEncoded()));
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't process principal: " + e10);
        }
    }

    public void m(w1 w1Var) {
        this.f102554c.e(w1Var);
    }

    public void n(Date date) {
        this.f102554c.c(new j1(date));
    }

    public void o(Date date) {
        this.f102554c.i(new j1(date));
    }

    public void p(PublicKey publicKey) {
        try {
            this.f102554c.l(c1.L(publicKey.getEncoded()));
        } catch (Exception e10) {
            throw new IllegalArgumentException("unable to process key - " + e10.toString());
        }
    }

    public void q(BigInteger bigInteger) {
        if (bigInteger.compareTo(BigInteger.ZERO) > 0) {
            this.f102554c.f(new t(bigInteger));
            return;
        }
        throw new IllegalArgumentException("serial number must be a positive integer");
    }

    public void r(String str) {
        this.f102557f = str;
        try {
            y f10 = w.f(str);
            this.f102555d = f10;
            org.bouncycastle.asn1.x509.b j10 = w.j(f10, str);
            this.f102556e = j10;
            this.f102554c.g(j10);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Unknown signature type requested");
        }
    }

    public void s(X500Principal x500Principal) {
        try {
            this.f102554c.k(new org.bouncycastle.jce.j(x500Principal.getEncoded()));
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't process principal: " + e10);
        }
    }

    public void t(w1 w1Var) {
        this.f102554c.k(w1Var);
    }
}
