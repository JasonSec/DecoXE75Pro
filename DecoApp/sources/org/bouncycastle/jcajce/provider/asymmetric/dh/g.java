package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.generators.h;
import org.bouncycastle.crypto.generators.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.m;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.r;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.jcajce.spec.c;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.j;

public class g extends KeyPairGenerator {

    /* renamed from: f  reason: collision with root package name */
    private static Hashtable f98832f = new Hashtable();

    /* renamed from: g  reason: collision with root package name */
    private static Object f98833g = new Object();

    /* renamed from: a  reason: collision with root package name */
    m f98834a;

    /* renamed from: b  reason: collision with root package name */
    h f98835b = new h();

    /* renamed from: c  reason: collision with root package name */
    int f98836c = 2048;

    /* renamed from: d  reason: collision with root package name */
    SecureRandom f98837d = n.f();

    /* renamed from: e  reason: collision with root package name */
    boolean f98838e = false;

    public g() {
        super("DH");
    }

    private m a(SecureRandom secureRandom, DHParameterSpec dHParameterSpec) {
        return dHParameterSpec instanceof c ? new m(secureRandom, ((c) dHParameterSpec).a()) : new m(secureRandom, new q(dHParameterSpec.getP(), dHParameterSpec.getG(), (BigInteger) null, dHParameterSpec.getL()));
    }

    public KeyPair generateKeyPair() {
        m a10;
        if (!this.f98838e) {
            Integer g10 = j.g(this.f98836c);
            if (f98832f.containsKey(g10)) {
                a10 = (m) f98832f.get(g10);
            } else {
                DHParameterSpec e10 = BouncyCastleProvider.CONFIGURATION.e(this.f98836c);
                if (e10 != null) {
                    a10 = a(this.f98837d, e10);
                } else {
                    synchronized (f98833g) {
                        if (f98832f.containsKey(g10)) {
                            this.f98834a = (m) f98832f.get(g10);
                        } else {
                            k kVar = new k();
                            int i10 = this.f98836c;
                            kVar.b(i10, org.bouncycastle.jcajce.provider.asymmetric.util.n.a(i10), this.f98837d);
                            m mVar = new m(this.f98837d, kVar.a());
                            this.f98834a = mVar;
                            f98832f.put(g10, mVar);
                        }
                    }
                    this.f98835b.a(this.f98834a);
                    this.f98838e = true;
                }
            }
            this.f98834a = a10;
            this.f98835b.a(this.f98834a);
            this.f98838e = true;
        }
        org.bouncycastle.crypto.c b10 = this.f98835b.b();
        return new KeyPair(new BCDHPublicKey((s) b10.b()), new BCDHPrivateKey((r) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f98836c = i10;
        this.f98837d = secureRandom;
        this.f98838e = false;
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof DHParameterSpec) {
            try {
                m a10 = a(secureRandom, (DHParameterSpec) algorithmParameterSpec);
                this.f98834a = a10;
                this.f98835b.a(a10);
                this.f98838e = true;
            } catch (IllegalArgumentException e10) {
                throw new InvalidAlgorithmParameterException(e10.getMessage(), e10);
            }
        } else {
            throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec");
        }
    }
}
