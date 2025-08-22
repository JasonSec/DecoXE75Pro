package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Hashtable;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.generators.p;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.i0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.j;

public abstract class g extends KeyPairGenerator {

    public static class a extends g {

        /* renamed from: i  reason: collision with root package name */
        private static Hashtable f98903i;

        /* renamed from: a  reason: collision with root package name */
        i0 f98904a;

        /* renamed from: b  reason: collision with root package name */
        p f98905b;

        /* renamed from: c  reason: collision with root package name */
        Object f98906c;

        /* renamed from: d  reason: collision with root package name */
        int f98907d;

        /* renamed from: e  reason: collision with root package name */
        SecureRandom f98908e;

        /* renamed from: f  reason: collision with root package name */
        boolean f98909f;

        /* renamed from: g  reason: collision with root package name */
        String f98910g;

        /* renamed from: h  reason: collision with root package name */
        qo.c f98911h;

        static {
            Hashtable hashtable = new Hashtable();
            f98903i = hashtable;
            hashtable.put(j.g(192), new ECGenParameterSpec("prime192v1"));
            f98903i.put(j.g(f.f95301r), new ECGenParameterSpec("prime239v1"));
            f98903i.put(j.g(256), new ECGenParameterSpec("prime256v1"));
            f98903i.put(j.g(p1.f96724s4), new ECGenParameterSpec("P-224"));
            f98903i.put(j.g(384), new ECGenParameterSpec("P-384"));
            f98903i.put(j.g(521), new ECGenParameterSpec("P-521"));
        }

        public a() {
            super("EC");
            this.f98905b = new p();
            this.f98906c = null;
            this.f98907d = f.f95301r;
            this.f98908e = n.f();
            this.f98909f = false;
            this.f98910g = "EC";
            this.f98911h = BouncyCastleProvider.CONFIGURATION;
        }

        public a(String str, qo.c cVar) {
            super(str);
            this.f98905b = new p();
            this.f98906c = null;
            this.f98907d = f.f95301r;
            this.f98908e = n.f();
            this.f98909f = false;
            this.f98910g = str;
            this.f98911h = cVar;
        }

        /* access modifiers changed from: protected */
        public i0 a(org.bouncycastle.jce.spec.e eVar, SecureRandom secureRandom) {
            return new i0(new g0(eVar.a(), eVar.b(), eVar.d(), eVar.c()), secureRandom);
        }

        /* access modifiers changed from: protected */
        public i0 b(ECParameterSpec eCParameterSpec, SecureRandom secureRandom) {
            l d10;
            if ((eCParameterSpec instanceof org.bouncycastle.jce.spec.d) && (d10 = b.d(((org.bouncycastle.jce.spec.d) eCParameterSpec).c(), this.f98911h)) != null) {
                return c(d10, secureRandom);
            }
            org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
            return new i0(new g0(b10, h.f(b10, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor())), secureRandom);
        }

        /* access modifiers changed from: protected */
        public i0 c(l lVar, SecureRandom secureRandom) {
            return new i0(new g0(lVar.K(), lVar.S(), lVar.W(), lVar.T()), secureRandom);
        }

        /* access modifiers changed from: protected */
        public void d(String str, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            l d10 = b.d(str, this.f98911h);
            if (d10 != null) {
                this.f98906c = new org.bouncycastle.jce.spec.d(str, d10.K(), d10.S(), d10.W(), d10.T(), (byte[]) null);
                this.f98904a = c(d10, secureRandom);
                return;
            }
            throw new InvalidAlgorithmParameterException("unknown curve name: " + str);
        }

        public KeyPair generateKeyPair() {
            if (!this.f98909f) {
                initialize(this.f98907d, new SecureRandom());
            }
            org.bouncycastle.crypto.c b10 = this.f98905b.b();
            m0 m0Var = (m0) b10.b();
            l0 l0Var = (l0) b10.a();
            Object obj = this.f98906c;
            if (obj instanceof org.bouncycastle.jce.spec.e) {
                org.bouncycastle.jce.spec.e eVar = (org.bouncycastle.jce.spec.e) obj;
                BCECPublicKey bCECPublicKey = new BCECPublicKey(this.f98910g, m0Var, eVar, this.f98911h);
                return new KeyPair(bCECPublicKey, new BCECPrivateKey(this.f98910g, l0Var, bCECPublicKey, eVar, this.f98911h));
            } else if (obj == null) {
                return new KeyPair(new BCECPublicKey(this.f98910g, m0Var, this.f98911h), new BCECPrivateKey(this.f98910g, l0Var, this.f98911h));
            } else {
                ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
                BCECPublicKey bCECPublicKey2 = new BCECPublicKey(this.f98910g, m0Var, eCParameterSpec, this.f98911h);
                return new KeyPair(bCECPublicKey2, new BCECPrivateKey(this.f98910g, l0Var, bCECPublicKey2, eCParameterSpec, this.f98911h));
            }
        }

        public void initialize(int i10, SecureRandom secureRandom) {
            this.f98907d = i10;
            this.f98908e = secureRandom;
            ECGenParameterSpec eCGenParameterSpec = (ECGenParameterSpec) f98903i.get(j.g(i10));
            if (eCGenParameterSpec != null) {
                try {
                    initialize((AlgorithmParameterSpec) eCGenParameterSpec, secureRandom);
                } catch (InvalidAlgorithmParameterException unused) {
                    throw new InvalidParameterException("key size not configurable.");
                }
            } else {
                throw new InvalidParameterException("unknown key size.");
            }
        }

        public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            i0 i0Var;
            org.bouncycastle.jce.spec.e eVar;
            String a10;
            if (algorithmParameterSpec == null) {
                eVar = this.f98911h.c();
                if (eVar != null) {
                    this.f98906c = null;
                } else {
                    throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
                }
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jce.spec.e) {
                this.f98906c = algorithmParameterSpec;
                eVar = (org.bouncycastle.jce.spec.e) algorithmParameterSpec;
            } else if (algorithmParameterSpec instanceof ECParameterSpec) {
                this.f98906c = algorithmParameterSpec;
                i0Var = b((ECParameterSpec) algorithmParameterSpec, secureRandom);
                this.f98904a = i0Var;
                this.f98905b.a(this.f98904a);
                this.f98909f = true;
            } else {
                if (algorithmParameterSpec instanceof ECGenParameterSpec) {
                    a10 = ((ECGenParameterSpec) algorithmParameterSpec).getName();
                } else if (algorithmParameterSpec instanceof org.bouncycastle.jce.spec.b) {
                    a10 = ((org.bouncycastle.jce.spec.b) algorithmParameterSpec).a();
                } else {
                    String h10 = i.h(algorithmParameterSpec);
                    if (h10 != null) {
                        d(h10, secureRandom);
                        this.f98905b.a(this.f98904a);
                        this.f98909f = true;
                    }
                    throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + algorithmParameterSpec);
                }
                d(a10, secureRandom);
                this.f98905b.a(this.f98904a);
                this.f98909f = true;
            }
            i0Var = a(eVar, secureRandom);
            this.f98904a = i0Var;
            this.f98905b.a(this.f98904a);
            this.f98909f = true;
        }
    }

    public static class b extends a {
        public b() {
            super("ECDH", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class c extends a {
        public c() {
            super("ECDHC", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class d extends a {
        public d() {
            super("ECDSA", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class e extends a {
        public e() {
            super("ECMQV", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public g(String str) {
        super(str);
    }
}
