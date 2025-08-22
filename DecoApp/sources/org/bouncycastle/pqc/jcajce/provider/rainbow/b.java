package org.bouncycastle.pqc.jcajce.provider.rainbow;

import cp.h;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.n;
import org.bouncycastle.pqc.crypto.rainbow.c;
import org.bouncycastle.pqc.crypto.rainbow.e;
import org.bouncycastle.pqc.crypto.rainbow.f;
import org.bouncycastle.pqc.crypto.rainbow.g;

public class b extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.pqc.crypto.rainbow.b f102159a;

    /* renamed from: b  reason: collision with root package name */
    c f102160b = new c();

    /* renamed from: c  reason: collision with root package name */
    int f102161c = 1024;

    /* renamed from: d  reason: collision with root package name */
    SecureRandom f102162d = n.f();

    /* renamed from: e  reason: collision with root package name */
    boolean f102163e = false;

    public b() {
        super("Rainbow");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102163e) {
            org.bouncycastle.pqc.crypto.rainbow.b bVar = new org.bouncycastle.pqc.crypto.rainbow.b(this.f102162d, new e(new h().d()));
            this.f102159a = bVar;
            this.f102160b.a(bVar);
            this.f102163e = true;
        }
        org.bouncycastle.crypto.c b10 = this.f102160b.b();
        return new KeyPair(new BCRainbowPublicKey((g) b10.b()), new BCRainbowPrivateKey((f) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f102161c = i10;
        this.f102162d = secureRandom;
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof h) {
            org.bouncycastle.pqc.crypto.rainbow.b bVar = new org.bouncycastle.pqc.crypto.rainbow.b(secureRandom, new e(((h) algorithmParameterSpec).d()));
            this.f102159a = bVar;
            this.f102160b.a(bVar);
            this.f102163e = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a RainbowParameterSpec");
    }
}
