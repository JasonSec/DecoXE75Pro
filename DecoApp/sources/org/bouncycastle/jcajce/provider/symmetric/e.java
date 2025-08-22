package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.j;
import org.bouncycastle.crypto.n;

public final class e {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f99335b == null) {
                this.f99335b = n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("CAST5");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for CAST5 parameter generation.");
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f99267a;

        /* renamed from: b  reason: collision with root package name */
        private int f99268b = 128;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return new IvParameterSpec(this.f99267a);
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to CAST5 parameters object.");
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() {
            byte[] bArr = this.f99267a;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                return new org.bouncycastle.asn1.misc.a(engineGetEncoded(), this.f99268b).getEncoded();
            }
            if (str.equals("RAW")) {
                return engineGetEncoded();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.f99267a = ((IvParameterSpec) algorithmParameterSpec).getIV();
                return;
            }
            throw new InvalidParameterSpecException("IvParameterSpec required to initialise a CAST5 parameters algorithm parameters object");
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            byte[] bArr2 = new byte[bArr.length];
            this.f99267a = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                org.bouncycastle.asn1.misc.a K = org.bouncycastle.asn1.misc.a.K(new s(bArr).r());
                this.f99268b = K.L();
                this.f99267a = K.J();
            } else if (str.equals("RAW")) {
                engineInit(bArr);
            } else {
                throw new IOException("Unknown parameters format in IV parameters object");
            }
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "CAST5 Parameters";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new j()), 64);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public d() {
            super((org.bouncycastle.crypto.f) new j());
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.e$e  reason: collision with other inner class name */
    public static class C0654e extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public C0654e() {
            super("CAST5", 128, new org.bouncycastle.crypto.j());
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99269a = e.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99269a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.CAST5", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113533.7.66.10", "CAST5");
            aVar.addAlgorithm("AlgorithmParameterGenerator.CAST5", str + "$AlgParamGen");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.1.2.840.113533.7.66.10", "CAST5");
            aVar.addAlgorithm("Cipher.CAST5", str + "$ECB");
            y yVar = org.bouncycastle.asn1.misc.c.f96542u;
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar.addAlgorithm("KeyGenerator.CAST5", str + "$KeyGen");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator", yVar, "CAST5");
        }
    }

    private e() {
    }
}
