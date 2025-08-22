package org.bouncycastle.jce.netscape;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    b f99594a;

    /* renamed from: b  reason: collision with root package name */
    b f99595b;

    /* renamed from: c  reason: collision with root package name */
    byte[] f99596c;

    /* renamed from: d  reason: collision with root package name */
    String f99597d;

    /* renamed from: e  reason: collision with root package name */
    u1 f99598e;

    /* renamed from: f  reason: collision with root package name */
    PublicKey f99599f;

    public a(String str, b bVar, PublicKey publicKey) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
        this.f99597d = str;
        this.f99594a = bVar;
        this.f99599f = publicKey;
        i iVar = new i();
        iVar.a(L());
        iVar.a(new c2(str));
        try {
            this.f99598e = new u1((h) new j2(iVar));
        } catch (IOException e10) {
            throw new InvalidKeySpecException("exception encoding key: " + e10.toString());
        }
    }

    public a(f0 f0Var) {
        try {
            if (f0Var.size() == 3) {
                this.f99594a = b.K(f0Var.c0(1));
                this.f99596c = ((u1) f0Var.c0(2)).d0();
                f0 f0Var2 = (f0) f0Var.c0(0);
                if (f0Var2.size() == 2) {
                    this.f99597d = ((r) f0Var2.c0(1)).getString();
                    this.f99598e = new u1((h) f0Var2);
                    c1 L = c1.L(f0Var2.c0(0));
                    X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(new u1((h) L).Z());
                    b J = L.J();
                    this.f99595b = J;
                    this.f99599f = KeyFactory.getInstance(J.J().d0(), BouncyCastleProvider.PROVIDER_NAME).generatePublic(x509EncodedKeySpec);
                    return;
                }
                throw new IllegalArgumentException("invalid PKAC (len): " + f0Var2.size());
            }
            throw new IllegalArgumentException("invalid SPKAC (size):" + f0Var.size());
        } catch (Exception e10) {
            throw new IllegalArgumentException(e10.toString());
        }
    }

    public a(byte[] bArr) throws IOException {
        this(S(bArr));
    }

    private c0 L() throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.f99599f.getEncoded());
            byteArrayOutputStream.close();
            return new s((InputStream) new ByteArrayInputStream(byteArrayOutputStream.toByteArray())).r();
        } catch (IOException e10) {
            throw new InvalidKeySpecException(e10.getMessage());
        }
    }

    private static f0 S(byte[] bArr) throws IOException {
        return f0.a0(new s((InputStream) new ByteArrayInputStream(bArr)).r());
    }

    public String J() {
        return this.f99597d;
    }

    public b K() {
        return this.f99595b;
    }

    public PublicKey Q() {
        return this.f99599f;
    }

    public b T() {
        return this.f99594a;
    }

    public void V(String str) {
        this.f99597d = str;
    }

    public void W(b bVar) {
        this.f99595b = bVar;
    }

    public void X(PublicKey publicKey) {
        this.f99599f = publicKey;
    }

    public void Y(b bVar) {
        this.f99594a = bVar;
    }

    public void Z(PrivateKey privateKey) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
        a0(privateKey, (SecureRandom) null);
    }

    public void a0(PrivateKey privateKey, SecureRandom secureRandom) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException {
        Signature instance = Signature.getInstance(this.f99594a.J().d0(), BouncyCastleProvider.PROVIDER_NAME);
        if (secureRandom != null) {
            instance.initSign(privateKey, secureRandom);
        } else {
            instance.initSign(privateKey);
        }
        i iVar = new i();
        iVar.a(L());
        iVar.a(new c2(this.f99597d));
        try {
            instance.update(new j2(iVar).G(j.f96487a));
            this.f99596c = instance.sign();
        } catch (IOException e10) {
            throw new SignatureException(e10.getMessage());
        }
    }

    public boolean b0(String str) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException {
        if (!str.equals(this.f99597d)) {
            return false;
        }
        Signature instance = Signature.getInstance(this.f99594a.J().d0(), BouncyCastleProvider.PROVIDER_NAME);
        instance.initVerify(this.f99599f);
        instance.update(this.f99598e.Z());
        return instance.verify(this.f99596c);
    }

    public c0 o() {
        i iVar = new i();
        i iVar2 = new i();
        try {
            iVar2.a(L());
        } catch (Exception unused) {
        }
        iVar2.a(new c2(this.f99597d));
        iVar.a(new j2(iVar2));
        iVar.a(this.f99594a);
        iVar.a(new u1(this.f99596c));
        return new j2(iVar);
    }
}
