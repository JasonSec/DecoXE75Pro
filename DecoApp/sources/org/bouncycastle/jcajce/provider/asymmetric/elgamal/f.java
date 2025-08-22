package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.generators.s;
import org.bouncycastle.crypto.generators.t;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.t0;
import org.bouncycastle.crypto.params.v0;
import org.bouncycastle.crypto.params.w0;
import org.bouncycastle.crypto.params.x0;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.j;

public class f extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    t0 f98985a;

    /* renamed from: b  reason: collision with root package name */
    s f98986b = new s();

    /* renamed from: c  reason: collision with root package name */
    int f98987c = 1024;

    /* renamed from: d  reason: collision with root package name */
    int f98988d = 20;

    /* renamed from: e  reason: collision with root package name */
    SecureRandom f98989e = n.f();

    /* renamed from: f  reason: collision with root package name */
    boolean f98990f = false;

    public f() {
        super("ElGamal");
    }

    public KeyPair generateKeyPair() {
        t0 t0Var;
        if (!this.f98990f) {
            DHParameterSpec e10 = BouncyCastleProvider.CONFIGURATION.e(this.f98987c);
            if (e10 != null) {
                t0Var = new t0(this.f98989e, new v0(e10.getP(), e10.getG(), e10.getL()));
            } else {
                t tVar = new t();
                tVar.b(this.f98987c, this.f98988d, this.f98989e);
                t0Var = new t0(this.f98989e, tVar.a());
            }
            this.f98985a = t0Var;
            this.f98986b.a(this.f98985a);
            this.f98990f = true;
        }
        c b10 = this.f98986b.b();
        return new KeyPair(new BCElGamalPublicKey((x0) b10.b()), new BCElGamalPrivateKey((w0) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f98987c = i10;
        this.f98989e = secureRandom;
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        t0 t0Var;
        boolean z10 = algorithmParameterSpec instanceof j;
        if (z10 || (algorithmParameterSpec instanceof DHParameterSpec)) {
            if (z10) {
                j jVar = (j) algorithmParameterSpec;
                t0Var = new t0(secureRandom, new v0(jVar.b(), jVar.a()));
            } else {
                DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
                t0Var = new t0(secureRandom, new v0(dHParameterSpec.getP(), dHParameterSpec.getG(), dHParameterSpec.getL()));
            }
            this.f98985a = t0Var;
            this.f98986b.a(this.f98985a);
            this.f98990f = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec or an ElGamalParameterSpec");
    }
}
