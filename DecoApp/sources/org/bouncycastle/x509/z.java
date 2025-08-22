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
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.p1;
import org.bouncycastle.asn1.x509.v1;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class z {

    /* renamed from: a  reason: collision with root package name */
    private final d f102561a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final CertificateFactory f102562b = new CertificateFactory();

    /* renamed from: c  reason: collision with root package name */
    private p1 f102563c = new p1();

    /* renamed from: d  reason: collision with root package name */
    private y f102564d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f102565e;

    /* renamed from: f  reason: collision with root package name */
    private String f102566f;

    /* renamed from: g  reason: collision with root package name */
    private v1 f102567g = new v1();

    private u1 e(boolean[] zArr) {
        byte[] bArr = new byte[((zArr.length + 7) / 8)];
        for (int i10 = 0; i10 != zArr.length; i10++) {
            int i11 = i10 / 8;
            bArr[i11] = (byte) (bArr[i11] | (zArr[i10] ? 1 << (7 - (i10 % 8)) : 0));
        }
        int length = zArr.length % 8;
        return length == 0 ? new u1(bArr) : new u1(bArr, 8 - length);
    }

    private X509Certificate l(e1 e1Var, byte[] bArr) throws Exception {
        i iVar = new i();
        iVar.a(e1Var);
        iVar.a(this.f102565e);
        iVar.a(new u1(bArr));
        return (X509Certificate) this.f102562b.engineGenerateCertificate(new ByteArrayInputStream(new j2(iVar).G(j.f96487a)));
    }

    private e1 m() {
        if (!this.f102567g.d()) {
            this.f102563c.e(this.f102567g.c());
        }
        return this.f102563c.a();
    }

    public void A(String str) {
        this.f102566f = str;
        try {
            y f10 = w.f(str);
            this.f102564d = f10;
            org.bouncycastle.asn1.x509.b j10 = w.j(f10, str);
            this.f102565e = j10;
            this.f102563c.j(j10);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Unknown signature type requested: " + str);
        }
    }

    public void B(X500Principal x500Principal) {
        try {
            this.f102563c.n(new org.bouncycastle.jce.j(x500Principal.getEncoded()));
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't process principal: " + e10);
        }
    }

    public void C(w1 w1Var) {
        this.f102563c.n(w1Var);
    }

    public void D(boolean[] zArr) {
        this.f102563c.p(e(zArr));
    }

    public void a(String str, boolean z10, h hVar) {
        c(new y(str), z10, hVar);
    }

    public void b(String str, boolean z10, byte[] bArr) {
        d(new y(str), z10, bArr);
    }

    public void c(y yVar, boolean z10, h hVar) {
        this.f102567g.a(new y(yVar.d0()), z10, hVar);
    }

    public void d(y yVar, boolean z10, byte[] bArr) {
        this.f102567g.b(new y(yVar.d0()), z10, bArr);
    }

    public void f(String str, boolean z10, X509Certificate x509Certificate) throws CertificateParsingException {
        byte[] extensionValue = x509Certificate.getExtensionValue(str);
        if (extensionValue != null) {
            try {
                a(str, z10, fp.b.a(extensionValue));
            } catch (IOException e10) {
                throw new CertificateParsingException(e10.toString());
            }
        } else {
            throw new CertificateParsingException("extension " + str + " not present");
        }
    }

    public void g(y yVar, boolean z10, X509Certificate x509Certificate) throws CertificateParsingException {
        f(yVar.d0(), z10, x509Certificate);
    }

    public X509Certificate h(PrivateKey privateKey) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return k(privateKey, (SecureRandom) null);
    }

    public X509Certificate i(PrivateKey privateKey, String str) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return j(privateKey, str, (SecureRandom) null);
    }

    public X509Certificate j(PrivateKey privateKey, String str, SecureRandom secureRandom) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        e1 m10 = m();
        try {
            try {
                return l(m10, w.a(this.f102564d, this.f102566f, str, privateKey, secureRandom, m10));
            } catch (Exception e10) {
                throw new ExtCertificateEncodingException("exception producing certificate object", e10);
            }
        } catch (IOException e11) {
            throw new ExtCertificateEncodingException("exception encoding TBS cert", e11);
        }
    }

    public X509Certificate k(PrivateKey privateKey, SecureRandom secureRandom) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        e1 m10 = m();
        try {
            try {
                return l(m10, w.b(this.f102564d, this.f102566f, privateKey, secureRandom, m10));
            } catch (Exception e10) {
                throw new ExtCertificateEncodingException("exception producing certificate object", e10);
            }
        } catch (IOException e11) {
            throw new ExtCertificateEncodingException("exception encoding TBS cert", e11);
        }
    }

    public X509Certificate n(PrivateKey privateKey) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return p(privateKey, BouncyCastleProvider.PROVIDER_NAME, (SecureRandom) null);
        } catch (NoSuchProviderException unused) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public X509Certificate o(PrivateKey privateKey, String str) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        return p(privateKey, str, (SecureRandom) null);
    }

    public X509Certificate p(PrivateKey privateKey, String str, SecureRandom secureRandom) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        try {
            return j(privateKey, str, secureRandom);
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

    public X509Certificate q(PrivateKey privateKey, SecureRandom secureRandom) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return p(privateKey, BouncyCastleProvider.PROVIDER_NAME, secureRandom);
        } catch (NoSuchProviderException unused) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public Iterator r() {
        return w.e();
    }

    public void s() {
        this.f102563c = new p1();
        this.f102567g.e();
    }

    public void t(X500Principal x500Principal) {
        try {
            this.f102563c.g(new org.bouncycastle.jce.j(x500Principal.getEncoded()));
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't process principal: " + e10);
        }
    }

    public void u(w1 w1Var) {
        this.f102563c.g(w1Var);
    }

    public void v(boolean[] zArr) {
        this.f102563c.h(e(zArr));
    }

    public void w(Date date) {
        this.f102563c.c(new j1(date));
    }

    public void x(Date date) {
        this.f102563c.l(new j1(date));
    }

    public void y(PublicKey publicKey) throws IllegalArgumentException {
        try {
            this.f102563c.o(c1.L(new s(publicKey.getEncoded()).r()));
        } catch (Exception e10) {
            throw new IllegalArgumentException("unable to process key - " + e10.toString());
        }
    }

    public void z(BigInteger bigInteger) {
        if (bigInteger.compareTo(BigInteger.ZERO) > 0) {
            this.f102563c.i(new t(bigInteger));
            return;
        }
        throw new IllegalArgumentException("serial number must be a positive integer");
    }
}
