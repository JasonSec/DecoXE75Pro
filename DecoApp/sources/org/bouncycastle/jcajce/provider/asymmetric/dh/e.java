package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class e extends org.bouncycastle.jcajce.provider.asymmetric.util.a {

    /* renamed from: q  reason: collision with root package name */
    private static final BigInteger f98822q = BigInteger.valueOf(1);

    /* renamed from: r  reason: collision with root package name */
    private static final BigInteger f98823r = BigInteger.valueOf(2);

    /* renamed from: i  reason: collision with root package name */
    private final org.bouncycastle.crypto.agreement.d f98824i;

    /* renamed from: j  reason: collision with root package name */
    private final org.bouncycastle.crypto.e f98825j;

    /* renamed from: k  reason: collision with root package name */
    private org.bouncycastle.jcajce.spec.f f98826k;

    /* renamed from: l  reason: collision with root package name */
    private org.bouncycastle.jcajce.spec.n f98827l;

    /* renamed from: m  reason: collision with root package name */
    private BigInteger f98828m;

    /* renamed from: n  reason: collision with root package name */
    private BigInteger f98829n;

    /* renamed from: o  reason: collision with root package name */
    private BigInteger f98830o;

    /* renamed from: p  reason: collision with root package name */
    private byte[] f98831p;

    public static class a extends e {
        public a() {
            super("DHUwithSHA1CKDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class a0 extends e {
        public a0() {
            super("MQVwithSHA256KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class b extends e {
        public b() {
            super("DHUwithSHA1KDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class b0 extends e {
        public b0() {
            super("MQVwithSHA384CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class c extends e {
        public c() {
            super("DHUwithSHA224CKDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class c0 extends e {
        public c0() {
            super("MQVwithSHA384KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class d extends e {
        public d() {
            super("DHUwithSHA224KDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class d0 extends e {
        public d0() {
            super("MQVwithSHA512CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.dh.e$e  reason: collision with other inner class name */
    public static class C0623e extends e {
        public C0623e() {
            super("DHUwithSHA256CKDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class e0 extends e {
        public e0() {
            super("MQVwithSHA512KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class f extends e {
        public f() {
            super("DHUwithSHA256KDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class g extends e {
        public g() {
            super("DHUwithSHA384CKDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class h extends e {
        public h() {
            super("DHUwithSHA384KDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class i extends e {
        public i() {
            super("DHUwithSHA512CKDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class j extends e {
        public j() {
            super("DHUwithSHA512KDF", new org.bouncycastle.crypto.agreement.d(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class k extends e {
        public k() {
            super("DHwithRFC2631KDF", new ao.c(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class l extends e {
        public l() {
            super("DHwithSHA1CKDF", new ao.a(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class m extends e {
        public m() {
            super("DHwithSHA1CKDF", new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class n extends e {
        public n() {
            super("DHwithSHA224CKDF", new ao.a(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class o extends e {
        public o() {
            super("DHwithSHA224CKDF", new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class p extends e {
        public p() {
            super("DHwithSHA256CKDF", new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class q extends e {
        public q() {
            super("DHwithSHA256CKDF", new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class r extends e {
        public r() {
            super("DHwithSHA384CKDF", new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class s extends e {
        public s() {
            super("DHwithSHA384KDF", new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class t extends e {
        public t() {
            super("DHwithSHA512CKDF", new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class u extends e {
        public u() {
            super("DHwithSHA512KDF", new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class v extends e {
        public v() {
            super("MQVwithSHA1CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class w extends e {
        public w() {
            super("MQVwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class x extends e {
        public x() {
            super("MQVwithSHA224CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class y extends e {
        public y() {
            super("MQVwithSHA224KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class z extends e {
        public z() {
            super("MQVwithSHA256CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.k(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public e() {
        this("Diffie-Hellman", (org.bouncycastle.crypto.q) null);
    }

    public e(String str, org.bouncycastle.crypto.agreement.d dVar, org.bouncycastle.crypto.q qVar) {
        super(str, qVar);
        this.f98824i = dVar;
        this.f98825j = null;
    }

    public e(String str, org.bouncycastle.crypto.e eVar, org.bouncycastle.crypto.q qVar) {
        super(str, qVar);
        this.f98824i = null;
        this.f98825j = eVar;
    }

    public e(String str, org.bouncycastle.crypto.q qVar) {
        super(str, qVar);
        this.f98824i = null;
        this.f98825j = null;
    }

    private org.bouncycastle.crypto.params.r g(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof DHPrivateKey)) {
            throw new InvalidKeyException("private key not a DHPrivateKey");
        } else if (privateKey instanceof BCDHPrivateKey) {
            return ((BCDHPrivateKey) privateKey).engineGetKeyParameters();
        } else {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) privateKey;
            DHParameterSpec params = dHPrivateKey.getParams();
            return new org.bouncycastle.crypto.params.r(dHPrivateKey.getX(), new org.bouncycastle.crypto.params.q(params.getP(), params.getG(), (BigInteger) null, params.getL()));
        }
    }

    private org.bouncycastle.crypto.params.s h(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof DHPublicKey)) {
            throw new InvalidKeyException("public key not a DHPublicKey");
        } else if (publicKey instanceof BCDHPublicKey) {
            return ((BCDHPublicKey) publicKey).engineGetKeyParameters();
        } else {
            DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
            DHParameterSpec params = dHPublicKey.getParams();
            return params instanceof org.bouncycastle.jcajce.spec.c ? new org.bouncycastle.crypto.params.s(dHPublicKey.getY(), ((org.bouncycastle.jcajce.spec.c) params).a()) : new org.bouncycastle.crypto.params.s(dHPublicKey.getY(), new org.bouncycastle.crypto.params.q(params.getP(), params.getG(), (BigInteger) null, params.getL()));
        }
    }

    /* access modifiers changed from: protected */
    public byte[] a() {
        return this.f98831p;
    }

    /* access modifiers changed from: protected */
    public Key engineDoPhase(Key key, boolean z10) throws InvalidKeyException, IllegalStateException {
        if (this.f98828m == null) {
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        } else if (key instanceof DHPublicKey) {
            DHPublicKey dHPublicKey = (DHPublicKey) key;
            if (!dHPublicKey.getParams().getG().equals(this.f98830o) || !dHPublicKey.getParams().getP().equals(this.f98829n)) {
                throw new InvalidKeyException("DHPublicKey not for this KeyAgreement!");
            }
            BigInteger y10 = dHPublicKey.getY();
            if (y10 != null && y10.compareTo(f98823r) >= 0) {
                BigInteger bigInteger = this.f98829n;
                BigInteger bigInteger2 = f98822q;
                if (y10.compareTo(bigInteger.subtract(bigInteger2)) < 0) {
                    if (this.f98824i != null) {
                        if (z10) {
                            this.f98831p = this.f98824i.a(new org.bouncycastle.crypto.params.u(h((PublicKey) key), h(this.f98826k.c())));
                            return null;
                        }
                        throw new IllegalStateException("unified Diffie-Hellman can use only two key pairs");
                    } else if (this.f98825j == null) {
                        BigInteger modPow = y10.modPow(this.f98828m, this.f98829n);
                        if (modPow.compareTo(bigInteger2) != 0) {
                            this.f98831p = f(modPow);
                            if (z10) {
                                return null;
                            }
                            return new BCDHPublicKey(modPow, dHPublicKey.getParams());
                        }
                        throw new InvalidKeyException("Shared key can't be 1");
                    } else if (z10) {
                        this.f98831p = f(this.f98825j.c(new org.bouncycastle.crypto.params.p(h((PublicKey) key), h(this.f98827l.c()))));
                        return null;
                    } else {
                        throw new IllegalStateException("MQV Diffie-Hellman can use only two key pairs");
                    }
                }
            }
            throw new InvalidKeyException("Invalid DH PublicKey");
        } else {
            throw new InvalidKeyException("DHKeyAgreement doPhase requires DHPublicKey");
        }
    }

    /* access modifiers changed from: protected */
    public int engineGenerateSecret(byte[] bArr, int i10) throws IllegalStateException, ShortBufferException {
        if (this.f98828m != null) {
            return super.engineGenerateSecret(bArr, i10);
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    /* access modifiers changed from: protected */
    public SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        if (this.f98828m != null) {
            return str.equals("TlsPremasterSecret") ? new SecretKeySpec(org.bouncycastle.jcajce.provider.asymmetric.util.a.e(this.f98831p), str) : super.engineGenerateSecret(str);
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    /* access modifiers changed from: protected */
    public byte[] engineGenerateSecret() throws IllegalStateException {
        if (this.f98828m != null) {
            return super.engineGenerateSecret();
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        if (key instanceof DHPrivateKey) {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            this.f98829n = dHPrivateKey.getParams().getP();
            this.f98830o = dHPrivateKey.getParams().getG();
            BigInteger x10 = dHPrivateKey.getX();
            this.f98828m = x10;
            this.f98831p = f(x10);
            return;
        }
        throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey");
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        org.bouncycastle.crypto.params.o oVar;
        org.bouncycastle.crypto.e eVar;
        org.bouncycastle.crypto.params.t tVar;
        org.bouncycastle.crypto.agreement.d dVar;
        if (key instanceof DHPrivateKey) {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            if (algorithmParameterSpec == null) {
                this.f98829n = dHPrivateKey.getParams().getP();
                this.f98830o = dHPrivateKey.getParams().getG();
            } else if (algorithmParameterSpec instanceof DHParameterSpec) {
                DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
                this.f98829n = dHParameterSpec.getP();
                this.f98830o = dHParameterSpec.getG();
                this.f98826k = null;
                this.f99070c = null;
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.f) {
                if (this.f98824i != null) {
                    this.f98829n = dHPrivateKey.getParams().getP();
                    this.f98830o = dHPrivateKey.getParams().getG();
                    org.bouncycastle.jcajce.spec.f fVar = (org.bouncycastle.jcajce.spec.f) algorithmParameterSpec;
                    this.f98826k = fVar;
                    this.f99070c = fVar.d();
                    if (this.f98826k.b() != null) {
                        dVar = this.f98824i;
                        tVar = new org.bouncycastle.crypto.params.t(g(dHPrivateKey), g(this.f98826k.a()), h(this.f98826k.b()));
                    } else {
                        dVar = this.f98824i;
                        tVar = new org.bouncycastle.crypto.params.t(g(dHPrivateKey), g(this.f98826k.a()));
                    }
                    dVar.c(tVar);
                } else {
                    throw new InvalidAlgorithmParameterException("agreement algorithm not DHU based");
                }
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.n) {
                if (this.f98825j != null) {
                    this.f98829n = dHPrivateKey.getParams().getP();
                    this.f98830o = dHPrivateKey.getParams().getG();
                    org.bouncycastle.jcajce.spec.n nVar = (org.bouncycastle.jcajce.spec.n) algorithmParameterSpec;
                    this.f98827l = nVar;
                    this.f99070c = nVar.d();
                    if (this.f98827l.b() != null) {
                        eVar = this.f98825j;
                        oVar = new org.bouncycastle.crypto.params.o(g(dHPrivateKey), g(this.f98827l.a()), h(this.f98827l.b()));
                    } else {
                        eVar = this.f98825j;
                        oVar = new org.bouncycastle.crypto.params.o(g(dHPrivateKey), g(this.f98827l.a()));
                    }
                    eVar.a(oVar);
                } else {
                    throw new InvalidAlgorithmParameterException("agreement algorithm not MQV based");
                }
            } else if (!(algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.w)) {
                throw new InvalidAlgorithmParameterException("DHKeyAgreement only accepts DHParameterSpec");
            } else if (this.f99069b != null) {
                this.f98829n = dHPrivateKey.getParams().getP();
                this.f98830o = dHPrivateKey.getParams().getG();
                this.f98826k = null;
                this.f99070c = ((org.bouncycastle.jcajce.spec.w) algorithmParameterSpec).a();
            } else {
                throw new InvalidAlgorithmParameterException("no KDF specified for UserKeyingMaterialSpec");
            }
            BigInteger x10 = dHPrivateKey.getX();
            this.f98828m = x10;
            this.f98831p = f(x10);
            return;
        }
        throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey for initialisation");
    }

    /* access modifiers changed from: protected */
    public byte[] f(BigInteger bigInteger) {
        int bitLength = (this.f98829n.bitLength() + 7) / 8;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == bitLength) {
            return byteArray;
        }
        if (byteArray[0] == 0 && byteArray.length == bitLength + 1) {
            int length = byteArray.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(byteArray, 1, bArr, 0, length);
            return bArr;
        }
        byte[] bArr2 = new byte[bitLength];
        System.arraycopy(byteArray, 0, bArr2, bitLength - byteArray.length, byteArray.length);
        return bArr2;
    }
}
