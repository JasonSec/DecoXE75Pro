package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.generators.v;
import org.bouncycastle.crypto.params.b1;
import org.bouncycastle.crypto.params.c1;
import org.bouncycastle.crypto.params.d1;
import org.bouncycastle.crypto.params.z0;
import org.bouncycastle.jce.spec.n;
import org.bouncycastle.jce.spec.p;

public class e extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    z0 f99001a;

    /* renamed from: b  reason: collision with root package name */
    v f99002b = new v();

    /* renamed from: c  reason: collision with root package name */
    n f99003c;

    /* renamed from: d  reason: collision with root package name */
    int f99004d = 1024;

    /* renamed from: e  reason: collision with root package name */
    SecureRandom f99005e = null;

    /* renamed from: f  reason: collision with root package name */
    boolean f99006f = false;

    public e() {
        super("GOST3410");
    }

    private void a(n nVar, SecureRandom secureRandom) {
        p a10 = nVar.a();
        z0 z0Var = new z0(secureRandom, new b1(a10.b(), a10.c(), a10.a()));
        this.f99001a = z0Var;
        this.f99002b.a(z0Var);
        this.f99006f = true;
        this.f99003c = nVar;
    }

    public KeyPair generateKeyPair() {
        if (!this.f99006f) {
            a(new n(a.f96039q.d0()), org.bouncycastle.crypto.n.f());
        }
        c b10 = this.f99002b.b();
        return new KeyPair(new BCGOST3410PublicKey((d1) b10.b(), this.f99003c), new BCGOST3410PrivateKey((c1) b10.a(), this.f99003c));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f99004d = i10;
        this.f99005e = secureRandom;
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof n) {
            a((n) algorithmParameterSpec, secureRandom);
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a GOST3410ParameterSpec");
    }
}
