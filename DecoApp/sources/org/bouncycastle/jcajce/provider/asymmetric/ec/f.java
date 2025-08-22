package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.util.h;
import org.bouncycastle.jcajce.spec.o;
import org.bouncycastle.jcajce.spec.p;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class f extends org.bouncycastle.jcajce.provider.asymmetric.util.c implements org.bouncycastle.jcajce.provider.util.c {

    /* renamed from: a  reason: collision with root package name */
    String f98901a;

    /* renamed from: b  reason: collision with root package name */
    qo.c f98902b;

    public static class a extends f {
        public a() {
            super("EC", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class b extends f {
        public b() {
            super("ECDH", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class c extends f {
        public c() {
            super("ECDHC", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class d extends f {
        public d() {
            super("ECDSA", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class e extends f {
        public e() {
            super("ECGOST3410", BouncyCastleProvider.CONFIGURATION);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.ec.f$f  reason: collision with other inner class name */
    public static class C0627f extends f {
        public C0627f() {
            super("ECGOST3410-2012", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class g extends f {
        public g() {
            super("ECMQV", BouncyCastleProvider.CONFIGURATION);
        }
    }

    f(String str, qo.c cVar) {
        this.f98901a = str;
        this.f98902b = cVar;
    }

    public PrivateKey a(u uVar) throws IOException {
        y J = uVar.S().J();
        if (J.T(r.U8)) {
            return new BCECPrivateKey(this.f98901a, uVar, this.f98902b);
        }
        throw new IOException("algorithm identifier " + J + " in key not recognised");
    }

    public PublicKey b(c1 c1Var) throws IOException {
        y J = c1Var.J().J();
        if (J.T(r.U8)) {
            return new BCECPublicKey(this.f98901a, c1Var, this.f98902b);
        }
        throw new IOException("algorithm identifier " + J + " in key not recognised");
    }

    /* access modifiers changed from: protected */
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof org.bouncycastle.jce.spec.f) {
            return new BCECPrivateKey(this.f98901a, (org.bouncycastle.jce.spec.f) keySpec, this.f98902b);
        }
        if (keySpec instanceof ECPrivateKeySpec) {
            return new BCECPrivateKey(this.f98901a, (ECPrivateKeySpec) keySpec, this.f98902b);
        }
        if (!(keySpec instanceof o)) {
            return super.engineGeneratePrivate(keySpec);
        }
        org.bouncycastle.asn1.sec.a J = org.bouncycastle.asn1.sec.a.J(((o) keySpec).getEncoded());
        try {
            return new BCECPrivateKey(this.f98901a, new u(new org.bouncycastle.asn1.x509.b(r.U8, J.S()), J), this.f98902b);
        } catch (IOException e10) {
            throw new InvalidKeySpecException("bad encoding: " + e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        try {
            if (keySpec instanceof org.bouncycastle.jce.spec.g) {
                return new BCECPublicKey(this.f98901a, (org.bouncycastle.jce.spec.g) keySpec, this.f98902b);
            }
            if (keySpec instanceof ECPublicKeySpec) {
                return new BCECPublicKey(this.f98901a, (ECPublicKeySpec) keySpec, this.f98902b);
            }
            if (!(keySpec instanceof p)) {
                return super.engineGeneratePublic(keySpec);
            }
            org.bouncycastle.crypto.params.c c10 = h.c(((p) keySpec).getEncoded());
            if (c10 instanceof m0) {
                g0 f10 = ((m0) c10).f();
                return engineGeneratePublic(new org.bouncycastle.jce.spec.g(((m0) c10).g(), new org.bouncycastle.jce.spec.e(f10.a(), f10.b(), f10.e(), f10.c(), f10.f())));
            }
            throw new IllegalArgumentException("openssh key is not ec public key");
        } catch (Exception e10) {
            throw new InvalidKeySpecException("invalid KeySpec: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        Class<KeySpec> cls2 = KeySpec.class;
        if ((cls.isAssignableFrom(cls2) || cls.isAssignableFrom(ECPublicKeySpec.class)) && (key instanceof ECPublicKey)) {
            ECPublicKey eCPublicKey = (ECPublicKey) key;
            if (eCPublicKey.getParams() != null) {
                return new ECPublicKeySpec(eCPublicKey.getW(), eCPublicKey.getParams());
            }
            org.bouncycastle.jce.spec.e c10 = BouncyCastleProvider.CONFIGURATION.c();
            return new ECPublicKeySpec(eCPublicKey.getW(), org.bouncycastle.jcajce.provider.asymmetric.util.h.g(org.bouncycastle.jcajce.provider.asymmetric.util.h.a(c10.a(), c10.e()), c10));
        } else if ((cls.isAssignableFrom(cls2) || cls.isAssignableFrom(ECPrivateKeySpec.class)) && (key instanceof ECPrivateKey)) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) key;
            if (eCPrivateKey.getParams() != null) {
                return new ECPrivateKeySpec(eCPrivateKey.getS(), eCPrivateKey.getParams());
            }
            org.bouncycastle.jce.spec.e c11 = BouncyCastleProvider.CONFIGURATION.c();
            return new ECPrivateKeySpec(eCPrivateKey.getS(), org.bouncycastle.jcajce.provider.asymmetric.util.h.g(org.bouncycastle.jcajce.provider.asymmetric.util.h.a(c11.a(), c11.e()), c11));
        } else if (cls.isAssignableFrom(org.bouncycastle.jce.spec.g.class) && (key instanceof ECPublicKey)) {
            ECPublicKey eCPublicKey2 = (ECPublicKey) key;
            if (eCPublicKey2.getParams() != null) {
                return new org.bouncycastle.jce.spec.g(org.bouncycastle.jcajce.provider.asymmetric.util.h.e(eCPublicKey2.getParams(), eCPublicKey2.getW()), org.bouncycastle.jcajce.provider.asymmetric.util.h.h(eCPublicKey2.getParams()));
            }
            return new org.bouncycastle.jce.spec.g(org.bouncycastle.jcajce.provider.asymmetric.util.h.e(eCPublicKey2.getParams(), eCPublicKey2.getW()), BouncyCastleProvider.CONFIGURATION.c());
        } else if (cls.isAssignableFrom(org.bouncycastle.jce.spec.f.class) && (key instanceof ECPrivateKey)) {
            ECPrivateKey eCPrivateKey2 = (ECPrivateKey) key;
            if (eCPrivateKey2.getParams() != null) {
                return new org.bouncycastle.jce.spec.f(eCPrivateKey2.getS(), org.bouncycastle.jcajce.provider.asymmetric.util.h.h(eCPrivateKey2.getParams()));
            }
            return new org.bouncycastle.jce.spec.f(eCPrivateKey2.getS(), BouncyCastleProvider.CONFIGURATION.c());
        } else if (!cls.isAssignableFrom(p.class) || !(key instanceof ECPublicKey)) {
            if (!cls.isAssignableFrom(o.class) || !(key instanceof ECPrivateKey)) {
                return super.engineGetKeySpec(key, cls);
            }
            if (key instanceof BCECPrivateKey) {
                try {
                    return new o(u.K(key.getEncoded()).Y().o().getEncoded());
                } catch (IOException e10) {
                    throw new IllegalArgumentException("cannot encoded key: " + e10.getMessage());
                }
            } else {
                throw new IllegalArgumentException("invalid key type: " + key.getClass().getName());
            }
        } else if (key instanceof BCECPublicKey) {
            BCECPublicKey bCECPublicKey = (BCECPublicKey) key;
            org.bouncycastle.jce.spec.e parameters = bCECPublicKey.getParameters();
            try {
                return new p(h.a(new m0(bCECPublicKey.getQ(), new g0(parameters.a(), parameters.b(), parameters.d(), parameters.c(), parameters.e()))));
            } catch (IOException e11) {
                throw new IllegalArgumentException("unable to produce encoding: " + e11.getMessage());
            }
        } else {
            throw new IllegalArgumentException("invalid key type: " + key.getClass().getName());
        }
    }

    /* access modifiers changed from: protected */
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof ECPublicKey) {
            return new BCECPublicKey((ECPublicKey) key, this.f98902b);
        }
        if (key instanceof ECPrivateKey) {
            return new BCECPrivateKey((ECPrivateKey) key, this.f98902b);
        }
        throw new InvalidKeyException("key type unknown");
    }
}
