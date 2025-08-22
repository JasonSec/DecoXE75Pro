package org.bouncycastle.pqc.jcajce.provider.mceliece;

import cp.f;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.c;
import org.bouncycastle.pqc.crypto.mceliece.k;
import org.bouncycastle.pqc.crypto.mceliece.l;
import org.bouncycastle.pqc.crypto.mceliece.o;
import org.bouncycastle.pqc.crypto.mceliece.q;
import org.bouncycastle.pqc.crypto.mceliece.r;

public class g extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    l f102133a;

    public g() {
        super("McEliece");
    }

    public KeyPair generateKeyPair() {
        c b10 = this.f102133a.b();
        return new KeyPair(new BCMcEliecePublicKey((r) b10.b()), new BCMcEliecePrivateKey((q) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        try {
            initialize((AlgorithmParameterSpec) new f(), secureRandom);
        } catch (InvalidAlgorithmParameterException unused) {
        }
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.f102133a = new l();
        f fVar = (f) algorithmParameterSpec;
        this.f102133a.a(new k(secureRandom, new o(fVar.b(), fVar.d())));
    }
}
