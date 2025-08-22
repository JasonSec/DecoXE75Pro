package org.bouncycastle.jcajce.provider.symmetric;

import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.u0;
import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.modes.x;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public final class c {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f99335b == null) {
                this.f99335b = org.bouncycastle.crypto.n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("ARIA");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for ARIA parameter generation.");
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "ARIA IV";
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.c$c  reason: collision with other inner class name */
    public static class C0652c extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        private lo.a f99260a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || org.bouncycastle.jcajce.provider.symmetric.util.j.f(cls)) {
                return org.bouncycastle.jcajce.provider.symmetric.util.j.e() ? org.bouncycastle.jcajce.provider.symmetric.util.j.c(this.f99260a.o()) : new org.bouncycastle.jcajce.spec.a(this.f99260a.L(), this.f99260a.J() * 8);
            }
            if (cls == org.bouncycastle.jcajce.spec.a.class) {
                return new org.bouncycastle.jcajce.spec.a(this.f99260a.L(), this.f99260a.J() * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99260a.L());
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() throws IOException {
            return this.f99260a.getEncoded();
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                return this.f99260a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (org.bouncycastle.jcajce.provider.symmetric.util.j.g(algorithmParameterSpec)) {
                this.f99260a = lo.a.K(org.bouncycastle.jcajce.provider.symmetric.util.j.b(algorithmParameterSpec));
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.a) {
                org.bouncycastle.jcajce.spec.a aVar = (org.bouncycastle.jcajce.spec.a) algorithmParameterSpec;
                this.f99260a = new lo.a(aVar.c(), aVar.b() / 8);
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99260a = lo.a.K(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                this.f99260a = lo.a.K(bArr);
                return;
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "CCM";
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        private lo.c f99261a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || org.bouncycastle.jcajce.provider.symmetric.util.j.f(cls)) {
                return org.bouncycastle.jcajce.provider.symmetric.util.j.e() ? org.bouncycastle.jcajce.provider.symmetric.util.j.c(this.f99261a.o()) : new org.bouncycastle.jcajce.spec.a(this.f99261a.L(), this.f99261a.J() * 8);
            }
            if (cls == org.bouncycastle.jcajce.spec.a.class) {
                return new org.bouncycastle.jcajce.spec.a(this.f99261a.L(), this.f99261a.J() * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99261a.L());
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() throws IOException {
            return this.f99261a.getEncoded();
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                return this.f99261a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (org.bouncycastle.jcajce.provider.symmetric.util.j.g(algorithmParameterSpec)) {
                this.f99261a = org.bouncycastle.jcajce.provider.symmetric.util.j.b(algorithmParameterSpec);
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.a) {
                org.bouncycastle.jcajce.spec.a aVar = (org.bouncycastle.jcajce.spec.a) algorithmParameterSpec;
                this.f99261a = new lo.c(aVar.c(), aVar.b() / 8);
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99261a = lo.c.K(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                this.f99261a = lo.c.K(bArr);
                return;
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return CodePackage.GCM;
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public e() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.f()), 128);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.d(new org.bouncycastle.crypto.engines.f()), false, 12);
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public g() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.e(new org.bouncycastle.crypto.engines.f(), 128)), 128);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new org.bouncycastle.crypto.engines.f();
            }
        }

        public h() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public i() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.n(new org.bouncycastle.crypto.engines.f()));
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public j() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new org.bouncycastle.crypto.engines.f())));
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        public k() {
            super("ARIA", (y) null);
        }
    }

    public static class l extends o {
        public l() {
            super(128);
        }
    }

    public static class m extends o {
        public m() {
            super(192);
        }
    }

    public static class n extends o {
        public n() {
            super(256);
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public o() {
            this(256);
        }

        public o(int i10) {
            super("ARIA", i10, new org.bouncycastle.crypto.j());
        }
    }

    public static class p extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99262a = c.class.getName();

        public void a(qo.a aVar) {
            qo.a aVar2 = aVar;
            StringBuilder sb2 = new StringBuilder();
            String str = f99262a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar2.addAlgorithm("AlgorithmParameters.ARIA", sb2.toString());
            y yVar = tn.a.f98336h;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar, "ARIA");
            y yVar2 = tn.a.f98341m;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar2, "ARIA");
            y yVar3 = tn.a.f98346r;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar3, "ARIA");
            aVar2.addAlgorithm("AlgorithmParameterGenerator.ARIA", str + "$AlgParamGen");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar, "ARIA");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar2, "ARIA");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar3, "ARIA");
            y yVar4 = tn.a.f98338j;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar4, "ARIA");
            y yVar5 = tn.a.f98343o;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar5, "ARIA");
            y yVar6 = tn.a.f98348t;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar6, "ARIA");
            y yVar7 = tn.a.f98337i;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar7, "ARIA");
            y yVar8 = tn.a.f98342n;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar8, "ARIA");
            y yVar9 = tn.a.f98347s;
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", yVar9, "ARIA");
            aVar2.addAlgorithm("Cipher.ARIA", str + "$ECB");
            y yVar10 = tn.a.f98335g;
            aVar2.addAlgorithm("Cipher", yVar10, str + "$ECB");
            y yVar11 = tn.a.f98340l;
            aVar2.addAlgorithm("Cipher", yVar11, str + "$ECB");
            y yVar12 = tn.a.f98345q;
            y yVar13 = yVar11;
            aVar2.addAlgorithm("Cipher", yVar12, str + "$ECB");
            aVar2.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar2.addAlgorithm("Cipher", yVar2, str + "$CBC");
            aVar2.addAlgorithm("Cipher", yVar3, str + "$CBC");
            aVar2.addAlgorithm("Cipher", yVar7, str + "$CFB");
            aVar2.addAlgorithm("Cipher", yVar8, str + "$CFB");
            aVar2.addAlgorithm("Cipher", yVar9, str + "$CFB");
            aVar2.addAlgorithm("Cipher", yVar4, str + "$OFB");
            aVar2.addAlgorithm("Cipher", yVar5, str + "$OFB");
            aVar2.addAlgorithm("Cipher", yVar6, str + "$OFB");
            aVar2.addAlgorithm("Cipher.ARIARFC3211WRAP", str + "$RFC3211Wrap");
            aVar2.addAlgorithm("Cipher.ARIAWRAP", str + "$Wrap");
            y yVar14 = tn.a.H;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar14, "ARIAWRAP");
            y yVar15 = yVar6;
            y yVar16 = tn.a.I;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar16, "ARIAWRAP");
            y yVar17 = yVar5;
            y yVar18 = tn.a.J;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar18, "ARIAWRAP");
            y yVar19 = yVar4;
            aVar2.addAlgorithm("Alg.Alias.Cipher.ARIAKW", "ARIAWRAP");
            aVar2.addAlgorithm("Cipher.ARIAWRAPPAD", str + "$WrapPad");
            y yVar20 = tn.a.K;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar20, "ARIAWRAPPAD");
            y yVar21 = yVar9;
            y yVar22 = tn.a.L;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar22, "ARIAWRAPPAD");
            y yVar23 = yVar8;
            y yVar24 = tn.a.M;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar24, "ARIAWRAPPAD");
            aVar2.addAlgorithm("Alg.Alias.Cipher.ARIAKWP", "ARIAWRAPPAD");
            aVar2.addAlgorithm("KeyGenerator.ARIA", str + "$KeyGen");
            aVar2.addAlgorithm("KeyGenerator", yVar14, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar16, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar18, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar20, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar22, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar24, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar10, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar13, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar12, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar2, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar3, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar7, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar23, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar21, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar19, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar17, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar15, str + "$KeyGen256");
            y yVar25 = tn.a.E;
            aVar2.addAlgorithm("KeyGenerator", yVar25, str + "$KeyGen128");
            y yVar26 = tn.a.F;
            aVar2.addAlgorithm("KeyGenerator", yVar26, str + "$KeyGen192");
            y yVar27 = tn.a.G;
            aVar2.addAlgorithm("KeyGenerator", yVar27, str + "$KeyGen256");
            y yVar28 = tn.a.B;
            aVar2.addAlgorithm("KeyGenerator", yVar28, str + "$KeyGen128");
            y yVar29 = tn.a.C;
            aVar2.addAlgorithm("KeyGenerator", yVar29, str + "$KeyGen192");
            y yVar30 = tn.a.D;
            aVar2.addAlgorithm("KeyGenerator", yVar30, str + "$KeyGen256");
            aVar2.addAlgorithm("SecretKeyFactory.ARIA", str + "$KeyFactory");
            String str2 = "ARIA";
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar, str2);
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar2, str2);
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar3, str2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            String str3 = "$AlgParamGen";
            sb3.append(str3);
            aVar2.addAlgorithm("AlgorithmParameterGenerator.ARIACCM", sb3.toString());
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar25, "ARIACCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar26, "ARIACCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar27, "ARIACCM");
            aVar2.addAlgorithm("Cipher.ARIACCM", str + "$CCM");
            String str4 = "Alg.Alias.Cipher";
            aVar2.addAlgorithm(str4, yVar25, "CCM");
            aVar2.addAlgorithm(str4, yVar26, "CCM");
            aVar2.addAlgorithm(str4, yVar27, "CCM");
            aVar2.addAlgorithm("AlgorithmParameterGenerator.ARIAGCM", str + str3);
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar28, "ARIAGCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar29, "ARIAGCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar30, "ARIAGCM");
            aVar2.addAlgorithm("Cipher.ARIAGCM", str + "$GCM");
            aVar2.addAlgorithm(str4, yVar28, "ARIAGCM");
            aVar2.addAlgorithm(str4, yVar29, "ARIAGCM");
            aVar2.addAlgorithm(str4, yVar30, "ARIAGCM");
            c(aVar2, str2, str + "$GMAC", str + "$KeyGen");
            d(aVar2, str2, str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class q extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public q() {
            super(new org.bouncycastle.crypto.h(new x(new org.bouncycastle.crypto.engines.f(), 128)), 128);
        }
    }

    public static class r extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public r() {
            super(new org.bouncycastle.crypto.macs.q(new org.bouncycastle.crypto.engines.f()));
        }
    }

    public static class s extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public s() {
            super("Poly1305-ARIA", 256, new k0());
        }
    }

    public static class t extends BaseWrapCipher {
        public t() {
            super(new u0(new org.bouncycastle.crypto.engines.f()), 16);
        }
    }

    public static class u extends BaseWrapCipher {
        public u() {
            super(new org.bouncycastle.crypto.engines.g());
        }
    }

    public static class v extends BaseWrapCipher {
        public v() {
            super(new org.bouncycastle.crypto.engines.h());
        }
    }

    private c() {
    }
}
