package org.bouncycastle.mozilla.jcajce;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import sn.b;

public class a extends org.bouncycastle.mozilla.a {

    /* renamed from: b  reason: collision with root package name */
    d f100511b;

    private a(b bVar, d dVar) {
        super(bVar);
        new c();
        this.f100511b = dVar;
    }

    public a(byte[] bArr) {
        super(bArr);
        this.f100511b = new c();
    }

    public PublicKey j() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        try {
            c1 Q = this.f100510a.K().Q();
            return this.f100511b.b(Q.J().J().d0()).generatePublic(new X509EncodedKeySpec(Q.getEncoded()));
        } catch (Exception unused) {
            throw new InvalidKeyException("error encoding public key");
        }
    }

    public a k(String str) {
        return new a(this.f100510a, new g(str));
    }

    public a l(Provider provider) {
        return new a(this.f100510a, new i(provider));
    }
}
