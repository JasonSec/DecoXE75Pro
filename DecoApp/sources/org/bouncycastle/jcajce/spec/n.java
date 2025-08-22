package org.bouncycastle.jcajce.spec;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class n implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final PublicKey f99485a;

    /* renamed from: b  reason: collision with root package name */
    private final PrivateKey f99486b;

    /* renamed from: c  reason: collision with root package name */
    private final PublicKey f99487c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f99488d;

    public n(KeyPair keyPair, PublicKey publicKey) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, (byte[]) null);
    }

    public n(KeyPair keyPair, PublicKey publicKey, byte[] bArr) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, bArr);
    }

    public n(PrivateKey privateKey, PublicKey publicKey) {
        this((PublicKey) null, privateKey, publicKey, (byte[]) null);
    }

    public n(PrivateKey privateKey, PublicKey publicKey, byte[] bArr) {
        this((PublicKey) null, privateKey, publicKey, bArr);
    }

    public n(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2) {
        this(publicKey, privateKey, publicKey2, (byte[]) null);
    }

    public n(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2, byte[] bArr) {
        this.f99485a = publicKey;
        this.f99486b = privateKey;
        this.f99487c = publicKey2;
        this.f99488d = a.p(bArr);
    }

    public PrivateKey a() {
        return this.f99486b;
    }

    public PublicKey b() {
        return this.f99485a;
    }

    public PublicKey c() {
        return this.f99487c;
    }

    public byte[] d() {
        return a.p(this.f99488d);
    }
}
