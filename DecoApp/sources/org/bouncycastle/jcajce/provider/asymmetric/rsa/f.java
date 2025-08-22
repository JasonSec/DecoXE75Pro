package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.generators.m0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;

public class f extends KeyPairGenerator {

    /* renamed from: d  reason: collision with root package name */
    private static final b f99031d = new b(s.Z4, d2.f96091b);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final b f99032e = new b(s.f96816i5);

    /* renamed from: f  reason: collision with root package name */
    static final BigInteger f99033f = BigInteger.valueOf(65537);

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.crypto.params.d2 f99034a;

    /* renamed from: b  reason: collision with root package name */
    m0 f99035b;

    /* renamed from: c  reason: collision with root package name */
    b f99036c;

    public static class a extends f {
        public a() {
            super("RSASSA-PSS", f.f99032e);
        }
    }

    public f() {
        this("RSA", f99031d);
    }

    public f(String str, b bVar) {
        super(str);
        this.f99036c = bVar;
        this.f99035b = new m0();
        org.bouncycastle.crypto.params.d2 d2Var = new org.bouncycastle.crypto.params.d2(f99033f, n.f(), 2048, org.bouncycastle.jcajce.provider.asymmetric.util.n.a(2048));
        this.f99034a = d2Var;
        this.f99035b.a(d2Var);
    }

    public KeyPair generateKeyPair() {
        c b10 = this.f99035b.b();
        return new KeyPair(new BCRSAPublicKey(this.f99036c, (e2) b10.b()), new BCRSAPrivateCrtKey(this.f99036c, (f2) b10.a()));
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        org.bouncycastle.crypto.params.d2 d2Var = new org.bouncycastle.crypto.params.d2(f99033f, secureRandom, i10, org.bouncycastle.jcajce.provider.asymmetric.util.n.a(i10));
        this.f99034a = d2Var;
        this.f99035b.a(d2Var);
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof RSAKeyGenParameterSpec) {
            RSAKeyGenParameterSpec rSAKeyGenParameterSpec = (RSAKeyGenParameterSpec) algorithmParameterSpec;
            org.bouncycastle.crypto.params.d2 d2Var = new org.bouncycastle.crypto.params.d2(rSAKeyGenParameterSpec.getPublicExponent(), secureRandom, rSAKeyGenParameterSpec.getKeysize(), org.bouncycastle.jcajce.provider.asymmetric.util.n.a(2048));
            this.f99034a = d2Var;
            this.f99035b.a(d2Var);
            return;
        }
        throw new InvalidAlgorithmParameterException("parameter object not a RSAKeyGenParameterSpec");
    }
}
