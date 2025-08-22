package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.cryptopro.b;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.generators.p;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.h0;
import org.bouncycastle.crypto.params.i0;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.spec.l;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;

public class d extends KeyPairGenerator {

    /* renamed from: a  reason: collision with root package name */
    Object f98941a = null;

    /* renamed from: b  reason: collision with root package name */
    p f98942b = new p();

    /* renamed from: c  reason: collision with root package name */
    String f98943c = "ECGOST3410-2012";

    /* renamed from: d  reason: collision with root package name */
    i0 f98944d;

    /* renamed from: e  reason: collision with root package name */
    int f98945e = f.f95301r;

    /* renamed from: f  reason: collision with root package name */
    SecureRandom f98946f = null;

    /* renamed from: g  reason: collision with root package name */
    boolean f98947g = false;

    public d() {
        super("ECGOST3410-2012");
    }

    private void a(l lVar, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        org.bouncycastle.asn1.x9.l g10 = b.g(lVar.e());
        if (g10 != null) {
            this.f98941a = new org.bouncycastle.jce.spec.d(b.h(lVar.e()), g10.K(), g10.S(), g10.W(), g10.T(), g10.X());
            i0 i0Var = new i0(new h0(new k0(lVar.e(), g10), lVar.e(), lVar.b(), lVar.c()), secureRandom);
            this.f98944d = i0Var;
            this.f98942b.a(i0Var);
            this.f98947g = true;
            return;
        }
        throw new InvalidAlgorithmParameterException("unknown curve: " + lVar.e());
    }

    public KeyPair generateKeyPair() {
        if (this.f98947g) {
            c b10 = this.f98942b.b();
            m0 m0Var = (m0) b10.b();
            l0 l0Var = (l0) b10.a();
            Object obj = this.f98941a;
            if (obj instanceof e) {
                e eVar = (e) obj;
                BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = new BCECGOST3410_2012PublicKey(this.f98943c, m0Var, eVar);
                return new KeyPair(bCECGOST3410_2012PublicKey, new BCECGOST3410_2012PrivateKey(this.f98943c, l0Var, bCECGOST3410_2012PublicKey, eVar));
            } else if (obj == null) {
                return new KeyPair(new BCECGOST3410_2012PublicKey(this.f98943c, m0Var), new BCECGOST3410_2012PrivateKey(this.f98943c, l0Var));
            } else {
                ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
                BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey2 = new BCECGOST3410_2012PublicKey(this.f98943c, m0Var, eCParameterSpec);
                return new KeyPair(bCECGOST3410_2012PublicKey2, new BCECGOST3410_2012PrivateKey(this.f98943c, l0Var, bCECGOST3410_2012PublicKey2, eCParameterSpec));
            }
        } else {
            throw new IllegalStateException("EC Key Pair Generator not initialised");
        }
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f98945e = i10;
        this.f98946f = secureRandom;
        Object obj = this.f98941a;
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
        if (algorithmParameterSpec instanceof l) {
            a((l) algorithmParameterSpec, secureRandom);
            return;
        }
        if (algorithmParameterSpec instanceof e) {
            e eVar = (e) algorithmParameterSpec;
            this.f98941a = algorithmParameterSpec;
            i0Var = new i0(new g0(eVar.a(), eVar.b(), eVar.d(), eVar.c()), secureRandom);
        } else if (algorithmParameterSpec instanceof ECParameterSpec) {
            ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
            this.f98941a = algorithmParameterSpec;
            org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
            i0 i0Var2 = new i0(new g0(b10, h.f(b10, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor())), secureRandom);
            this.f98944d = i0Var2;
            this.f98942b.a(i0Var2);
            this.f98947g = true;
        } else {
            boolean z10 = algorithmParameterSpec instanceof ECGenParameterSpec;
            if (z10 || (algorithmParameterSpec instanceof org.bouncycastle.jce.spec.b)) {
                a(new l(z10 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((org.bouncycastle.jce.spec.b) algorithmParameterSpec).a()), secureRandom);
                return;
            }
            if (algorithmParameterSpec == null) {
                qo.c cVar = BouncyCastleProvider.CONFIGURATION;
                if (cVar.c() != null) {
                    e c10 = cVar.c();
                    this.f98941a = algorithmParameterSpec;
                    i0Var = new i0(new g0(c10.a(), c10.b(), c10.d(), c10.c()), secureRandom);
                }
            }
            if (algorithmParameterSpec == null && BouncyCastleProvider.CONFIGURATION.c() == null) {
                throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
            }
            throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: " + algorithmParameterSpec.getClass().getName());
        }
        this.f98944d = i0Var;
        this.f98942b.a(i0Var);
        this.f98947g = true;
    }
}
