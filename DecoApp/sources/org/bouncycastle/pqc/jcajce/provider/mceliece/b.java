package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.n;
import org.bouncycastle.pqc.crypto.mceliece.c;
import org.bouncycastle.pqc.crypto.mceliece.e;
import org.bouncycastle.pqc.crypto.mceliece.g;
import org.bouncycastle.pqc.crypto.mceliece.h;

public class b extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    private c f102128a;

    public b() {
        super("McEliece-CCA2");
    }

    public KeyPair generateKeyPair() {
        org.bouncycastle.crypto.c b10 = this.f102128a.b();
        return new KeyPair(new BCMcElieceCCA2PublicKey((h) b10.b()), new BCMcElieceCCA2PrivateKey((g) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f102128a = new c();
        this.f102128a.a(new org.bouncycastle.pqc.crypto.mceliece.b(secureRandom, new e()));
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        this.f102128a = new c();
        cp.e eVar = (cp.e) algorithmParameterSpec;
        this.f102128a.a(new org.bouncycastle.pqc.crypto.mceliece.b(n.f(), new e(eVar.c(), eVar.e(), eVar.a())));
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.f102128a = new c();
        cp.e eVar = (cp.e) algorithmParameterSpec;
        this.f102128a.a(new org.bouncycastle.pqc.crypto.mceliece.b(secureRandom, new e(eVar.c(), eVar.e(), eVar.a())));
    }
}
