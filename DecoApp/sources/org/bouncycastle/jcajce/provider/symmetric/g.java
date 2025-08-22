package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.u0;
import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public final class g {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f99335b == null) {
                this.f99335b = org.bouncycastle.crypto.n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("Camellia");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for Camellia parameter generation.");
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Camellia IV";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.l()), 128);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new org.bouncycastle.crypto.engines.l();
            }
        }

        public d() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new org.bouncycastle.crypto.engines.l())));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        public f() {
            super("Camellia", (y) null);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.g$g  reason: collision with other inner class name */
    public static class C0656g extends j {
        public C0656g() {
            super(128);
        }
    }

    public static class h extends j {
        public h() {
            super(192);
        }
    }

    public static class i extends j {
        public i() {
            super(256);
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public j() {
            this(256);
        }

        public j(int i10) {
            super("Camellia", i10, new org.bouncycastle.crypto.j());
        }
    }

    public static class k extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99273a = g.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99273a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.CAMELLIA", sb2.toString());
            y yVar = un.a.f98372a;
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar, "CAMELLIA");
            y yVar2 = un.a.f98373b;
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar2, "CAMELLIA");
            y yVar3 = un.a.f98374c;
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar3, "CAMELLIA");
            aVar.addAlgorithm("AlgorithmParameterGenerator.CAMELLIA", str + "$AlgParamGen");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar, "CAMELLIA");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar2, "CAMELLIA");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar3, "CAMELLIA");
            aVar.addAlgorithm("Cipher.CAMELLIA", str + "$ECB");
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar.addAlgorithm("Cipher", yVar2, str + "$CBC");
            aVar.addAlgorithm("Cipher", yVar3, str + "$CBC");
            aVar.addAlgorithm("Cipher.CAMELLIARFC3211WRAP", str + "$RFC3211Wrap");
            aVar.addAlgorithm("Cipher.CAMELLIAWRAP", str + "$Wrap");
            y yVar4 = un.a.f98375d;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar4, "CAMELLIAWRAP");
            y yVar5 = un.a.f98376e;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar5, "CAMELLIAWRAP");
            y yVar6 = un.a.f98377f;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar6, "CAMELLIAWRAP");
            aVar.addAlgorithm("SecretKeyFactory.CAMELLIA", str + "$KeyFactory");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar, "CAMELLIA");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar2, "CAMELLIA");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar3, "CAMELLIA");
            aVar.addAlgorithm("KeyGenerator.CAMELLIA", str + "$KeyGen");
            aVar.addAlgorithm("KeyGenerator", yVar4, str + "$KeyGen128");
            aVar.addAlgorithm("KeyGenerator", yVar5, str + "$KeyGen192");
            aVar.addAlgorithm("KeyGenerator", yVar6, str + "$KeyGen256");
            aVar.addAlgorithm("KeyGenerator", yVar, str + "$KeyGen128");
            aVar.addAlgorithm("KeyGenerator", yVar2, str + "$KeyGen192");
            aVar.addAlgorithm("KeyGenerator", yVar3, str + "$KeyGen256");
            c(aVar, "CAMELLIA", str + "$GMAC", str + "$KeyGen");
            d(aVar, "CAMELLIA", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public l() {
            super(new q(new org.bouncycastle.crypto.engines.l()));
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public m() {
            super("Poly1305-Camellia", 256, new k0());
        }
    }

    public static class n extends BaseWrapCipher {
        public n() {
            super(new u0(new org.bouncycastle.crypto.engines.l()), 16);
        }
    }

    public static class o extends BaseWrapCipher {
        public o() {
            super(new org.bouncycastle.crypto.engines.n());
        }
    }

    private g() {
    }
}
