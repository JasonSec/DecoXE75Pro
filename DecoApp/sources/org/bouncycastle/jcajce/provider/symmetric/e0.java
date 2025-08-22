package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.engines.e1;
import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class e0 {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f99335b == null) {
                this.f99335b = n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("SM4");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for SM4 parameter generation.");
        }
    }

    public static class b extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "SM4 IV";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new org.bouncycastle.crypto.macs.e(new e1()));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new e1();
            }
        }

        public d() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new e1())));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public f() {
            super("SM4", 128, new j());
        }
    }

    public static class g extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99270a = e0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99270a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.SM4", sb2.toString());
            aVar.addAlgorithm("AlgorithmParameterGenerator.SM4", str + "$AlgParamGen");
            aVar.addAlgorithm("Cipher.SM4", str + "$ECB");
            aVar.addAlgorithm("KeyGenerator.SM4", str + "$KeyGen");
            b(aVar, "SM4", str + "$CMAC", str + "$KeyGen");
            c(aVar, "SM4", str + "$GMAC", str + "$KeyGen");
            d(aVar, "SM4", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public h() {
            super(new q(new e1()));
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            super("Poly1305-SM4", 256, new k0());
        }
    }

    private e0() {
    }
}
