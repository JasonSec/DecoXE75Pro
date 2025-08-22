package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.c1;
import org.bouncycastle.crypto.engines.d1;
import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public final class d0 {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f99335b == null) {
                this.f99335b = n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("SEED");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for SEED parameter generation.");
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "SEED IV";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new c1()), 128);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.e(new c1()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new c1();
            }
        }

        public e() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public f() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new c1())));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        public g() {
            super("SEED", (y) null);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public h() {
            super("SEED", 128, new org.bouncycastle.crypto.j());
        }
    }

    public static class i extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99266a = d0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99266a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.SEED", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.AlgorithmParameters.");
            y yVar = qn.a.f98240a;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "SEED");
            aVar.addAlgorithm("AlgorithmParameterGenerator.SEED", str + "$AlgParamGen");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar, "SEED");
            aVar.addAlgorithm("Cipher.SEED", str + "$ECB");
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar.addAlgorithm("Cipher.SEEDWRAP", str + "$Wrap");
            y yVar2 = qn.a.f98243d;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar2, "SEEDWRAP");
            aVar.addAlgorithm("Alg.Alias.Cipher.SEEDKW", "SEEDWRAP");
            aVar.addAlgorithm("KeyGenerator.SEED", str + "$KeyGen");
            aVar.addAlgorithm("KeyGenerator", yVar, str + "$KeyGen");
            aVar.addAlgorithm("KeyGenerator", yVar2, str + "$KeyGen");
            aVar.addAlgorithm("SecretKeyFactory.SEED", str + "$KeyFactory");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar, "SEED");
            b(aVar, "SEED", str + "$CMAC", str + "$KeyGen");
            c(aVar, "SEED", str + "$GMAC", str + "$KeyGen");
            d(aVar, "SEED", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public j() {
            super(new q(new c1()));
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public k() {
            super("Poly1305-SEED", 256, new k0());
        }
    }

    public static class l extends BaseWrapCipher {
        public l() {
            super(new d1());
        }
    }

    private d0() {
    }
}
