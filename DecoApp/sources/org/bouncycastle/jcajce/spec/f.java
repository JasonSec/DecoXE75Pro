package org.bouncycastle.jcajce.spec;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class f implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final PublicKey f99454a;

    /* renamed from: b  reason: collision with root package name */
    private final PrivateKey f99455b;

    /* renamed from: c  reason: collision with root package name */
    private final PublicKey f99456c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f99457d;

    public f(KeyPair keyPair, PublicKey publicKey) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, (byte[]) null);
    }

    public f(KeyPair keyPair, PublicKey publicKey, byte[] bArr) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, bArr);
    }

    public f(PrivateKey privateKey, PublicKey publicKey) {
        this((PublicKey) null, privateKey, publicKey, (byte[]) null);
    }

    public f(PrivateKey privateKey, PublicKey publicKey, byte[] bArr) {
        this((PublicKey) null, privateKey, publicKey, bArr);
    }

    public f(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2) {
        this(publicKey, privateKey, publicKey2, (byte[]) null);
    }

    public f(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2, byte[] bArr) {
        if (privateKey == null) {
            throw new IllegalArgumentException("ephemeral private key cannot be null");
        } else if (publicKey2 != null) {
            this.f99454a = publicKey;
            this.f99455b = privateKey;
            this.f99456c = publicKey2;
            this.f99457d = a.p(bArr);
        } else {
            throw new IllegalArgumentException("other party ephemeral key cannot be null");
        }
    }

    public PrivateKey a() {
        return this.f99455b;
    }

    public PublicKey b() {
        return this.f99454a;
    }

    public PublicKey c() {
        return this.f99456c;
    }

    public byte[] d() {
        return a.p(this.f99457d);
    }
}
