package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.x9.q;
import org.bouncycastle.crypto.agreement.j;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.z1;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.spec.w;
import org.bouncycastle.jce.interfaces.ECPrivateKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;

public class KeyAgreementSpi extends org.bouncycastle.jcajce.provider.asymmetric.util.a {

    /* renamed from: m  reason: collision with root package name */
    private static final q f98928m = new q();

    /* renamed from: i  reason: collision with root package name */
    private String f98929i;

    /* renamed from: j  reason: collision with root package name */
    private g0 f98930j;

    /* renamed from: k  reason: collision with root package name */
    private j f98931k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f98932l;

    public static class a extends KeyAgreementSpi {
        public a() {
            super("ECGOST3410-2012-256", new j(new org.bouncycastle.crypto.digests.j()), (org.bouncycastle.crypto.q) null);
        }
    }

    public static class b extends KeyAgreementSpi {
        public b() {
            super("ECGOST3410-2012-512", new j(new org.bouncycastle.crypto.digests.j()), (org.bouncycastle.crypto.q) null);
        }
    }

    protected KeyAgreementSpi(String str, j jVar, org.bouncycastle.crypto.q qVar) {
        super(str, qVar);
        this.f98929i = str;
        this.f98931k = jVar;
    }

    static c f(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECGOST3410_2012PublicKey ? ((BCECGOST3410_2012PublicKey) publicKey).engineGetKeyParameters() : i.d(publicKey);
    }

    private static String g(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    private void h(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException {
        if (key instanceof PrivateKey) {
            l0 l0Var = (l0) i.c((PrivateKey) key);
            this.f98930j = l0Var.f();
            byte[] a10 = algorithmParameterSpec instanceof w ? ((w) algorithmParameterSpec).a() : null;
            this.f99070c = a10;
            this.f98931k.d(new z1(l0Var, a10));
            return;
        }
        throw new InvalidKeyException(this.f98929i + " key agreement requires " + g(ECPrivateKey.class) + " for initialisation");
    }

    /* access modifiers changed from: protected */
    public byte[] a() {
        return this.f98932l;
    }

    /* access modifiers changed from: protected */
    public Key engineDoPhase(Key key, boolean z10) throws InvalidKeyException, IllegalStateException {
        if (this.f98930j == null) {
            throw new IllegalStateException(this.f98929i + " not initialised.");
        } else if (!z10) {
            throw new IllegalStateException(this.f98929i + " can only be between two parties.");
        } else if (key instanceof PublicKey) {
            try {
                this.f98932l = this.f98931k.a(f((PublicKey) key));
                return null;
            } catch (Exception e10) {
                throw new InvalidKeyException("calculation failed: " + e10.getMessage()) {
                    public Throwable getCause() {
                        return e10;
                    }
                };
            }
        } else {
            throw new InvalidKeyException(this.f98929i + " key agreement requires " + g(ECPublicKey.class) + " for doPhase");
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        h(key, (AlgorithmParameterSpec) null);
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameterSpec == null || (algorithmParameterSpec instanceof w)) {
            h(key, algorithmParameterSpec);
            return;
        }
        throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
    }
}
