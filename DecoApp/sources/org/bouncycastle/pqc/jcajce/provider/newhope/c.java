package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.crypto.newhope.e;
import org.bouncycastle.pqc.crypto.newhope.g;
import org.bouncycastle.pqc.crypto.newhope.h;

public class c extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    e f102145a = new e();

    /* renamed from: b  reason: collision with root package name */
    SecureRandom f102146b = n.f();

    /* renamed from: c  reason: collision with root package name */
    boolean f102147c = false;

    public c() {
        super("NH");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102147c) {
            this.f102145a.a(new y(this.f102146b, 1024));
            this.f102147c = true;
        }
        org.bouncycastle.crypto.c b10 = this.f102145a.b();
        return new KeyPair(new BCNHPublicKey((h) b10.b()), new BCNHPrivateKey((g) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        if (i10 == 1024) {
            this.f102145a.a(new y(secureRandom, 1024));
            this.f102147c = true;
            return;
        }
        throw new IllegalArgumentException("strength must be 1024 bits");
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("parameter object not recognised");
    }
}
