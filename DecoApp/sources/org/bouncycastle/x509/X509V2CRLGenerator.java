package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.x509.o1;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.v1;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.j;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.h0;

public class X509V2CRLGenerator {

    /* renamed from: a  reason: collision with root package name */
    private final d f102462a = new b();

    /* renamed from: b  reason: collision with root package name */
    private o1 f102463b = new o1();

    /* renamed from: c  reason: collision with root package name */
    private y f102464c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f102465d;

    /* renamed from: e  reason: collision with root package name */
    private String f102466e;

    /* renamed from: f  reason: collision with root package name */
    private v1 f102467f = new v1();

    private static class ExtCRLException extends CRLException {
        Throwable cause;

        ExtCRLException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    private d1 m() {
        if (!this.f102467f.d()) {
            this.f102463b.k(this.f102467f.c());
        }
        return this.f102463b.h();
    }

    private X509CRL n(d1 d1Var, byte[] bArr) throws CRLException {
        i iVar = new i();
        iVar.a(d1Var);
        iVar.a(this.f102465d);
        iVar.a(new u1(bArr));
        return new h0(p.J(new j2(iVar)));
    }

    public void a(X509CRL x509crl) throws CRLException {
        Set<? extends X509CRLEntry> revokedCertificates = x509crl.getRevokedCertificates();
        if (revokedCertificates != null) {
            for (X509CRLEntry encoded : revokedCertificates) {
                try {
                    this.f102463b.e(f0.a0(new s(encoded.getEncoded()).r()));
                } catch (IOException e10) {
                    throw new CRLException("exception processing encoding of CRL: " + e10.toString());
                }
            }
        }
    }

    public void b(BigInteger bigInteger, Date date, int i10) {
        this.f102463b.b(new t(bigInteger), new j1(date), i10);
    }

    public void c(BigInteger bigInteger, Date date, int i10, Date date2) {
        this.f102463b.c(new t(bigInteger), new j1(date), i10, new o(date2));
    }

    public void d(BigInteger bigInteger, Date date, org.bouncycastle.asn1.x509.u1 u1Var) {
        this.f102463b.d(new t(bigInteger), new j1(date), z.X(u1Var));
    }

    public void e(String str, boolean z10, h hVar) {
        g(new y(str), z10, hVar);
    }

    public void f(String str, boolean z10, byte[] bArr) {
        h(new y(str), z10, bArr);
    }

    public void g(y yVar, boolean z10, h hVar) {
        this.f102467f.a(new y(yVar.d0()), z10, hVar);
    }

    public void h(y yVar, boolean z10, byte[] bArr) {
        this.f102467f.b(new y(yVar.d0()), z10, bArr);
    }

    public X509CRL i(PrivateKey privateKey) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return l(privateKey, (SecureRandom) null);
    }

    public X509CRL j(PrivateKey privateKey, String str) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        return k(privateKey, str, (SecureRandom) null);
    }

    public X509CRL k(PrivateKey privateKey, String str, SecureRandom secureRandom) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        d1 m10 = m();
        try {
            return n(m10, w.a(this.f102464c, this.f102466e, str, privateKey, secureRandom, m10));
        } catch (IOException e10) {
            throw new ExtCRLException("cannot generate CRL encoding", e10);
        }
    }

    public X509CRL l(PrivateKey privateKey, SecureRandom secureRandom) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        d1 m10 = m();
        try {
            return n(m10, w.b(this.f102464c, this.f102466e, privateKey, secureRandom, m10));
        } catch (IOException e10) {
            throw new ExtCRLException("cannot generate CRL encoding", e10);
        }
    }

    public X509CRL o(PrivateKey privateKey) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return q(privateKey, BouncyCastleProvider.PROVIDER_NAME, (SecureRandom) null);
        } catch (NoSuchProviderException unused) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public X509CRL p(PrivateKey privateKey, String str) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        return q(privateKey, str, (SecureRandom) null);
    }

    public X509CRL q(PrivateKey privateKey, String str, SecureRandom secureRandom) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
        try {
            return k(privateKey, str, secureRandom);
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

    public X509CRL r(PrivateKey privateKey, SecureRandom secureRandom) throws SecurityException, SignatureException, InvalidKeyException {
        try {
            return q(privateKey, BouncyCastleProvider.PROVIDER_NAME, secureRandom);
        } catch (NoSuchProviderException unused) {
            throw new SecurityException("BC provider not installed!");
        }
    }

    public Iterator s() {
        return w.e();
    }

    public void t() {
        this.f102463b = new o1();
        this.f102467f.e();
    }

    public void u(X500Principal x500Principal) {
        try {
            this.f102463b.m(new j(x500Principal.getEncoded()));
        } catch (IOException e10) {
            throw new IllegalArgumentException("can't process principal: " + e10);
        }
    }

    public void v(w1 w1Var) {
        this.f102463b.m(w1Var);
    }

    public void w(Date date) {
        this.f102463b.o(new j1(date));
    }

    public void x(String str) {
        this.f102466e = str;
        try {
            y f10 = w.f(str);
            this.f102464c = f10;
            org.bouncycastle.asn1.x509.b j10 = w.j(f10, str);
            this.f102465d = j10;
            this.f102463b.p(j10);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Unknown signature type requested");
        }
    }

    public void y(Date date) {
        this.f102463b.r(new j1(date));
    }
}
