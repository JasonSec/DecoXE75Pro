package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.engines.r0;
import org.bouncycastle.crypto.engines.s0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class z {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f99335b == null) {
                this.f99335b = n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("RC5");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for RC5 parameter generation.");
        }
    }

    public static class b extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "RC5 IV";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new r0()), 64);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.d(new r0()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public e() {
            super((org.bouncycastle.crypto.f) new r0());
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f() {
            super((org.bouncycastle.crypto.f) new s0());
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public g() {
            super("RC5", 128, new org.bouncycastle.crypto.j());
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public h() {
            super("RC5-64", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public i() {
            super(new org.bouncycastle.crypto.macs.c(new r0()));
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99425a = z.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99425a;
            sb2.append(str);
            sb2.append("$ECB32");
            aVar.addAlgorithm("Cipher.RC5", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.Cipher.RC5-32", "RC5");
            aVar.addAlgorithm("Cipher.RC5-64", str + "$ECB64");
            aVar.addAlgorithm("KeyGenerator.RC5", str + "$KeyGen32");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.RC5-32", "RC5");
            aVar.addAlgorithm("KeyGenerator.RC5-64", str + "$KeyGen64");
            aVar.addAlgorithm("AlgorithmParameters.RC5", str + "$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.RC5-64", str + "$AlgParams");
            aVar.addAlgorithm("Mac.RC5MAC", str + "$Mac32");
            aVar.addAlgorithm("Alg.Alias.Mac.RC5", "RC5MAC");
            aVar.addAlgorithm("Mac.RC5MAC/CFB8", str + "$CFB8Mac32");
            aVar.addAlgorithm("Alg.Alias.Mac.RC5/CFB8", "RC5MAC/CFB8");
        }
    }

    private z() {
    }
}
