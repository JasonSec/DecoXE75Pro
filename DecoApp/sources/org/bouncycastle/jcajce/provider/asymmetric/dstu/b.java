package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.generators.o;
import org.bouncycastle.crypto.generators.p;
import org.bouncycastle.crypto.params.d0;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.i0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.spec.g;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.d;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.math.ec.i;

public class b extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    Object f98858a = null;

    /* renamed from: b  reason: collision with root package name */
    p f98859b = new o();

    /* renamed from: c  reason: collision with root package name */
    String f98860c = "DSTU4145";

    /* renamed from: d  reason: collision with root package name */
    i0 f98861d;

    /* renamed from: e  reason: collision with root package name */
    SecureRandom f98862e = null;

    /* renamed from: f  reason: collision with root package name */
    boolean f98863f = false;

    public b() {
        super("DSTU4145");
    }

    public KeyPair generateKeyPair() {
        if (this.f98863f) {
            c b10 = this.f98859b.b();
            m0 m0Var = (m0) b10.b();
            l0 l0Var = (l0) b10.a();
            Object obj = this.f98858a;
            if (obj instanceof e) {
                e eVar = (e) obj;
                BCDSTU4145PublicKey bCDSTU4145PublicKey = new BCDSTU4145PublicKey(this.f98860c, m0Var, eVar);
                return new KeyPair(bCDSTU4145PublicKey, new BCDSTU4145PrivateKey(this.f98860c, l0Var, bCDSTU4145PublicKey, eVar));
            } else if (obj == null) {
                return new KeyPair(new BCDSTU4145PublicKey(this.f98860c, m0Var), new BCDSTU4145PrivateKey(this.f98860c, l0Var));
            } else {
                ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
                BCDSTU4145PublicKey bCDSTU4145PublicKey2 = new BCDSTU4145PublicKey(this.f98860c, m0Var, eCParameterSpec);
                return new KeyPair(bCDSTU4145PublicKey2, new BCDSTU4145PrivateKey(this.f98860c, l0Var, bCDSTU4145PublicKey2, eCParameterSpec));
            }
        } else {
            throw new IllegalStateException("DSTU Key Pair Generator not initialised");
        }
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f98862e = secureRandom;
        Object obj = this.f98858a;
        if (obj != null) {
            try {
                initialize((AlgorithmParameterSpec) (ECGenParameterSpec) obj, secureRandom);
            } catch (InvalidAlgorithmParameterException unused) {
                throw new InvalidParameterException("key size not configurable.");
            }
        } else {
            throw new InvalidParameterException("unknown key size.");
        }
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        i0 i0Var;
        if (algorithmParameterSpec instanceof e) {
            e eVar = (e) algorithmParameterSpec;
            this.f98858a = algorithmParameterSpec;
            i0Var = new i0(new g0(eVar.a(), eVar.b(), eVar.d(), eVar.c()), secureRandom);
        } else {
            if (algorithmParameterSpec instanceof ECParameterSpec) {
                ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
                this.f98858a = algorithmParameterSpec;
                org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
                i f10 = h.f(b10, eCParameterSpec.getGenerator());
                if (eCParameterSpec instanceof g) {
                    this.f98861d = new i0(new d0(new g0(b10, f10, eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor())), ((g) eCParameterSpec).a()), secureRandom);
                } else {
                    this.f98861d = new i0(new g0(b10, f10, eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor())), secureRandom);
                }
                this.f98859b.a(this.f98861d);
            } else {
                boolean z10 = algorithmParameterSpec instanceof ECGenParameterSpec;
                if (z10 || (algorithmParameterSpec instanceof org.bouncycastle.jce.spec.b)) {
                    String name = z10 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((org.bouncycastle.jce.spec.b) algorithmParameterSpec).a();
                    g0 a10 = org.bouncycastle.asn1.ua.c.a(new y(name));
                    if (a10 != null) {
                        d dVar = new d(name, a10.a(), a10.b(), a10.e(), a10.c(), a10.f());
                        this.f98858a = dVar;
                        ECParameterSpec eCParameterSpec2 = dVar;
                        org.bouncycastle.math.ec.e b11 = h.b(eCParameterSpec2.getCurve());
                        i0 i0Var2 = new i0(new g0(b11, h.f(b11, eCParameterSpec2.getGenerator()), eCParameterSpec2.getOrder(), BigInteger.valueOf((long) eCParameterSpec2.getCofactor())), secureRandom);
                        this.f98861d = i0Var2;
                        this.f98859b.a(i0Var2);
                    } else {
                        throw new InvalidAlgorithmParameterException("unknown curve name: " + name);
                    }
                } else {
                    if (algorithmParameterSpec == null) {
                        qo.c cVar = BouncyCastleProvider.CONFIGURATION;
                        if (cVar.c() != null) {
                            e c10 = cVar.c();
                            this.f98858a = algorithmParameterSpec;
                            i0Var = new i0(new g0(c10.a(), c10.b(), c10.d(), c10.c()), secureRandom);
                        }
                    }
                    if (algorithmParameterSpec == null && BouncyCastleProvider.CONFIGURATION.c() == null) {
                        throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
                    }
                    throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: " + algorithmParameterSpec.getClass().getName());
                }
            }
            this.f98863f = true;
        }
        this.f98861d = i0Var;
        this.f98859b.a(i0Var);
        this.f98863f = true;
    }
}
