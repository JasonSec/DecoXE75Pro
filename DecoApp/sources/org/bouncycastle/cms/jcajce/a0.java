package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.cms.b0;
import org.bouncycastle.asn1.cms.h0;
import org.bouncycastle.asn1.cms.m0;
import org.bouncycastle.asn1.cms.p0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.h;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.e1;
import org.bouncycastle.jcajce.spec.n;
import org.bouncycastle.jcajce.spec.w;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.k;
import org.bouncycastle.operator.q;

public class a0 extends e1 {

    /* renamed from: m  reason: collision with root package name */
    private static l0 f21924m = new o0();

    /* renamed from: d  reason: collision with root package name */
    private f0 f21925d = new k();

    /* renamed from: e  reason: collision with root package name */
    private List f21926e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List f21927f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private PublicKey f21928g;

    /* renamed from: h  reason: collision with root package name */
    private PrivateKey f21929h;

    /* renamed from: i  reason: collision with root package name */
    private c f21930i = new c(new b());

    /* renamed from: j  reason: collision with root package name */
    private SecureRandom f21931j;

    /* renamed from: k  reason: collision with root package name */
    private KeyPair f21932k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f21933l;

    public a0(y yVar, PrivateKey privateKey, PublicKey publicKey, y yVar2) {
        super(yVar, c1.L(publicKey.getEncoded()), yVar2);
        this.f21928g = publicKey;
        this.f21929h = a.a(privateKey);
    }

    private void g(y yVar) throws CMSException {
        if (this.f21931j == null) {
            this.f21931j = new SecureRandom();
        }
        if (a.i(yVar) && this.f21932k == null) {
            try {
                c1 L = c1.L(this.f21928g.getEncoded());
                AlgorithmParameters c10 = this.f21930i.c(yVar);
                c10.init(L.J().Q().o().getEncoded());
                KeyPairGenerator l10 = this.f21930i.l(yVar);
                l10.initialize(c10.getParameterSpec(AlgorithmParameterSpec.class), this.f21931j);
                this.f21932k = l10.generateKeyPair();
            } catch (Exception e10) {
                throw new CMSException("cannot determine MQV ephemeral key pair parameters from public key: " + e10, e10);
            }
        }
    }

    public org.bouncycastle.asn1.f0 c(b bVar, b bVar2, q qVar) throws CMSException {
        AlgorithmParameterSpec algorithmParameterSpec;
        f2 f2Var;
        w wVar;
        if (!this.f21926e.isEmpty()) {
            g(bVar.J());
            PrivateKey privateKey = this.f21929h;
            y J = bVar.J();
            i iVar = new i();
            int i10 = 0;
            while (i10 != this.f21926e.size()) {
                PublicKey publicKey = (PublicKey) this.f21927f.get(i10);
                b0 b0Var = (b0) this.f21926e.get(i10);
                try {
                    y J2 = bVar2.J();
                    if (a.i(J)) {
                        algorithmParameterSpec = new n(this.f21932k, publicKey, this.f21933l);
                    } else {
                        if (a.g(J)) {
                            wVar = new w(f21924m.a(bVar2, this.f21925d.a(J2), this.f21933l));
                        } else if (a.j(J)) {
                            byte[] bArr = this.f21933l;
                            if (bArr != null) {
                                wVar = new w(bArr);
                            } else if (!J.T(s.Z7)) {
                                algorithmParameterSpec = null;
                            } else {
                                throw new CMSException("User keying material must be set for static keys.");
                            }
                        } else if (a.h(J)) {
                            byte[] bArr2 = this.f21933l;
                            if (bArr2 != null) {
                                wVar = new w(bArr2);
                            } else {
                                throw new CMSException("User keying material must be set for static keys.");
                            }
                        } else {
                            throw new CMSException("Unknown key agreement algorithm: " + J);
                        }
                        algorithmParameterSpec = wVar;
                    }
                    KeyAgreement i11 = this.f21930i.i(J);
                    i11.init(privateKey, algorithmParameterSpec, this.f21931j);
                    i11.doPhase(publicKey, true);
                    SecretKey generateSecret = i11.generateSecret(J2.d0());
                    Cipher f10 = this.f21930i.f(J2);
                    if (!J2.T(a.f96026d)) {
                        if (!J2.T(a.f96027e)) {
                            f10.init(3, generateSecret, this.f21931j);
                            f2Var = new f2(f10.wrap(this.f21930i.w(qVar)));
                            iVar.a(new m0(b0Var, f2Var));
                            i10++;
                        }
                    }
                    f10.init(3, generateSecret, new org.bouncycastle.jcajce.spec.k(a.f96030h, this.f21933l));
                    byte[] wrap = f10.wrap(this.f21930i.w(qVar));
                    f2Var = new f2(new h(org.bouncycastle.util.a.W(wrap, 0, wrap.length - 4), org.bouncycastle.util.a.W(wrap, wrap.length - 4, wrap.length)).G(j.f96487a));
                    iVar.a(new m0(b0Var, f2Var));
                    i10++;
                } catch (GeneralSecurityException e10) {
                    throw new CMSException("cannot perform agreement step: " + e10.getMessage(), e10);
                } catch (IOException e11) {
                    throw new CMSException("unable to encode wrapped key: " + e11.getMessage(), e11);
                }
            }
            return new j2(iVar);
        }
        throw new CMSException("No recipients associated with generator - use addRecipient()");
    }

    /* access modifiers changed from: protected */
    public byte[] d(b bVar) throws CMSException {
        g(bVar.J());
        KeyPair keyPair = this.f21932k;
        if (keyPair == null) {
            return this.f21933l;
        }
        h0 b10 = b(c1.L(keyPair.getPublic().getEncoded()));
        try {
            return this.f21933l != null ? new fn.b(b10, new f2(this.f21933l)).getEncoded() : new fn.b(b10, (z) null).getEncoded();
        } catch (IOException e10) {
            throw new CMSException("unable to encode user keying material: " + e10.getMessage(), e10);
        }
    }

    public a0 e(X509Certificate x509Certificate) throws CertificateEncodingException {
        this.f21926e.add(new b0(a.e(x509Certificate)));
        this.f21927f.add(x509Certificate.getPublicKey());
        return this;
    }

    public a0 f(byte[] bArr, PublicKey publicKey) throws CertificateEncodingException {
        this.f21926e.add(new b0(new p0(bArr)));
        this.f21927f.add(publicKey);
        return this;
    }

    public a0 h(String str) {
        this.f21930i = new c(new m0(str));
        return this;
    }

    public a0 i(Provider provider) {
        this.f21930i = new c(new n0(provider));
        return this;
    }

    public a0 j(SecureRandom secureRandom) {
        this.f21931j = secureRandom;
        return this;
    }

    public a0 k(byte[] bArr) {
        this.f21933l = org.bouncycastle.util.a.p(bArr);
        return this;
    }
}
