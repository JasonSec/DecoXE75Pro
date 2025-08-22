package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.engines.i1;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.provider.symmetric.util.h;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class h0 {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[32];
            if (this.f99335b == null) {
                this.f99335b = n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("Shacal2");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for Shacal2 parameter generation.");
        }
    }

    public static class b extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Shacal2 IV";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new i1()), 256);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.e(new i1()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new i1();
            }
        }

        public e() {
            super((h) new a());
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public f() {
            super("SHACAL-2", 128, new j());
        }
    }

    public static class g extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99276a = h0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99276a;
            sb2.append(str);
            sb2.append("$CMAC");
            aVar.addAlgorithm("Mac.Shacal-2CMAC", sb2.toString());
            aVar.addAlgorithm("Cipher.Shacal2", str + "$ECB");
            aVar.addAlgorithm("Cipher.SHACAL-2", str + "$ECB");
            aVar.addAlgorithm("KeyGenerator.Shacal2", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameterGenerator.Shacal2", str + "$AlgParamGen");
            aVar.addAlgorithm("AlgorithmParameters.Shacal2", str + "$AlgParams");
            aVar.addAlgorithm("KeyGenerator.SHACAL-2", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameterGenerator.SHACAL-2", str + "$AlgParamGen");
            aVar.addAlgorithm("AlgorithmParameters.SHACAL-2", str + "$AlgParams");
        }
    }

    private h0() {
    }
}
