package org.bouncycastle.pqc.jcajce.provider.sphincs;

import cp.k;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.g0;
import org.bouncycastle.crypto.digests.i0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.pqc.crypto.sphincs.e;
import org.bouncycastle.pqc.crypto.sphincs.f;
import org.bouncycastle.pqc.crypto.sphincs.i;
import org.bouncycastle.pqc.crypto.sphincs.j;

public class c extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    y f102171a = d.f96596h;

    /* renamed from: b  reason: collision with root package name */
    e f102172b;

    /* renamed from: c  reason: collision with root package name */
    f f102173c = new f();

    /* renamed from: d  reason: collision with root package name */
    SecureRandom f102174d = n.f();

    /* renamed from: e  reason: collision with root package name */
    boolean f102175e = false;

    public c() {
        super("SPHINCS256");
    }

    public KeyPair generateKeyPair() {
        if (!this.f102175e) {
            e eVar = new e(this.f102174d, new i0(256));
            this.f102172b = eVar;
            this.f102173c.a(eVar);
            this.f102175e = true;
        }
        org.bouncycastle.crypto.c b10 = this.f102173c.b();
        return new KeyPair(new BCSphincs256PublicKey(this.f102171a, (j) b10.b()), new BCSphincs256PrivateKey(this.f102171a, (i) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        throw new IllegalArgumentException("use AlgorithmParameterSpec");
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        e eVar;
        if (algorithmParameterSpec instanceof k) {
            k kVar = (k) algorithmParameterSpec;
            if (kVar.a().equals(k.f98679b)) {
                this.f102171a = d.f96596h;
                eVar = new e(secureRandom, new i0(256));
            } else {
                if (kVar.a().equals("SHA3-256")) {
                    this.f102171a = d.f96600j;
                    eVar = new e(secureRandom, new g0(256));
                }
                this.f102173c.a(this.f102172b);
                this.f102175e = true;
                return;
            }
            this.f102172b = eVar;
            this.f102173c.a(this.f102172b);
            this.f102175e = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a SPHINCS256KeyGenParameterSpec");
    }
}
