package org.bouncycastle.jcajce.provider.symmetric;

import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.u0;
import org.bouncycastle.crypto.engines.w0;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public final class a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, String> f99248a;

    public static class a0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public a0() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 2, 1, 128, 16);
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.e {

        /* renamed from: org.bouncycastle.jcajce.provider.symmetric.a$b$a  reason: collision with other inner class name */
        private static class C0649a implements org.bouncycastle.crypto.a0 {

            /* renamed from: a  reason: collision with root package name */
            private final org.bouncycastle.crypto.modes.d f99249a;

            /* renamed from: b  reason: collision with root package name */
            private int f99250b;

            private C0649a() {
                this.f99249a = new org.bouncycastle.crypto.modes.d(new org.bouncycastle.crypto.engines.a());
                this.f99250b = 8;
            }

            public void a(org.bouncycastle.crypto.k kVar) throws IllegalArgumentException {
                this.f99249a.a(true, kVar);
                this.f99250b = this.f99249a.getMac().length;
            }

            public String b() {
                return this.f99249a.b() + "Mac";
            }

            public int c() {
                return this.f99250b;
            }

            public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
                try {
                    return this.f99249a.doFinal(bArr, 0);
                } catch (InvalidCipherTextException e10) {
                    throw new IllegalStateException("exception on doFinal(): " + e10.toString());
                }
            }

            public void reset() {
                this.f99249a.reset();
            }

            public void update(byte b10) throws IllegalStateException {
                this.f99249a.h(b10);
            }

            public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
                this.f99249a.i(bArr, i10, i11);
            }
        }

        public b() {
            super(new C0649a());
        }
    }

    public static class b0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b0() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 2, 1, 192, 16);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new org.bouncycastle.crypto.macs.e(new org.bouncycastle.crypto.engines.a()));
        }
    }

    public static class c0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c0() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 2, 1, 256, 16);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new org.bouncycastle.crypto.engines.a())));
        }
    }

    public static class d0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public d0() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 2, 4, 128, 16);
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.f99335b == null) {
                this.f99335b = org.bouncycastle.crypto.n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("AES");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class e0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public e0() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 2, 4, 192, 16);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[12];
            if (this.f99335b == null) {
                this.f99335b = new SecureRandom();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("CCM");
                a10.init(new lo.a(bArr, 12).getEncoded());
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class f0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f0() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 2, 4, 256, 16);
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[12];
            if (this.f99335b == null) {
                this.f99335b = new SecureRandom();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a(CodePackage.GCM);
                a10.init(new lo.c(bArr, 16).getEncoded());
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class g0 extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public g0() {
            super("PBEWithSHA256And128BitAES-CBC-BC", (org.bouncycastle.asn1.y) null, true, 2, 4, 128, 128);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "AES IV";
        }
    }

    public static class h0 extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public h0() {
            super("PBEWithSHA256And192BitAES-CBC-BC", (org.bouncycastle.asn1.y) null, true, 2, 4, 192, 128);
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        private lo.a f99251a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || org.bouncycastle.jcajce.provider.symmetric.util.j.f(cls)) {
                return org.bouncycastle.jcajce.provider.symmetric.util.j.e() ? org.bouncycastle.jcajce.provider.symmetric.util.j.c(this.f99251a.o()) : new org.bouncycastle.jcajce.spec.a(this.f99251a.L(), this.f99251a.J() * 8);
            }
            if (cls == org.bouncycastle.jcajce.spec.a.class) {
                return new org.bouncycastle.jcajce.spec.a(this.f99251a.L(), this.f99251a.J() * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99251a.L());
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() throws IOException {
            return this.f99251a.getEncoded();
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                return this.f99251a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (org.bouncycastle.jcajce.provider.symmetric.util.j.g(algorithmParameterSpec)) {
                this.f99251a = lo.a.K(org.bouncycastle.jcajce.provider.symmetric.util.j.b(algorithmParameterSpec));
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.a) {
                org.bouncycastle.jcajce.spec.a aVar = (org.bouncycastle.jcajce.spec.a) algorithmParameterSpec;
                this.f99251a = new lo.a(aVar.c(), aVar.b() / 8);
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99251a = lo.a.K(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                this.f99251a = lo.a.K(bArr);
                return;
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "CCM";
        }
    }

    public static class i0 extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public i0() {
            super("PBEWithSHA256And256BitAES-CBC-BC", (org.bouncycastle.asn1.y) null, true, 2, 4, 256, 128);
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        private lo.c f99252a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || org.bouncycastle.jcajce.provider.symmetric.util.j.f(cls)) {
                return org.bouncycastle.jcajce.provider.symmetric.util.j.e() ? org.bouncycastle.jcajce.provider.symmetric.util.j.c(this.f99252a.o()) : new org.bouncycastle.jcajce.spec.a(this.f99252a.L(), this.f99252a.J() * 8);
            }
            if (cls == org.bouncycastle.jcajce.spec.a.class) {
                return new org.bouncycastle.jcajce.spec.a(this.f99252a.L(), this.f99252a.J() * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99252a.L());
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() throws IOException {
            return this.f99252a.getEncoded();
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                return this.f99252a.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (org.bouncycastle.jcajce.provider.symmetric.util.j.g(algorithmParameterSpec)) {
                this.f99252a = org.bouncycastle.jcajce.provider.symmetric.util.j.b(algorithmParameterSpec);
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.a) {
                org.bouncycastle.jcajce.spec.a aVar = (org.bouncycastle.jcajce.spec.a) algorithmParameterSpec;
                this.f99252a = new lo.c(aVar.c(), aVar.b() / 8);
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99252a = lo.c.K(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                this.f99252a = lo.c.K(bArr);
                return;
            }
            throw new IOException("unknown format specified");
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return CodePackage.GCM;
        }
    }

    public static class j0 extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public j0() {
            super("PBEWithSHA1And128BitAES-CBC-BC", (org.bouncycastle.asn1.y) null, true, 2, 1, 128, 128);
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public k() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()), 128);
        }
    }

    public static class k0 extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public k0() {
            super("PBEWithSHA1And192BitAES-CBC-BC", (org.bouncycastle.asn1.y) null, true, 2, 1, 192, 128);
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public l() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.d(new org.bouncycastle.crypto.engines.a()), false, 12);
        }
    }

    public static class l0 extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public l0() {
            super("PBEWithSHA1And256BitAES-CBC-BC", (org.bouncycastle.asn1.y) null, true, 2, 1, 256, 128);
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public m() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.e(new org.bouncycastle.crypto.engines.a(), 128)), 128);
        }
    }

    public static class m0 extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public m0() {
            super(new org.bouncycastle.crypto.macs.q(new org.bouncycastle.crypto.engines.a()));
        }
    }

    public static class n extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        /* renamed from: org.bouncycastle.jcajce.provider.symmetric.a$n$a  reason: collision with other inner class name */
        class C0650a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            C0650a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new org.bouncycastle.crypto.engines.a();
            }
        }

        public n() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new C0650a());
        }
    }

    public static class n0 extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public n0() {
            super("Poly1305-AES", 256, new org.bouncycastle.crypto.generators.k0());
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public o() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.n(new org.bouncycastle.crypto.engines.a()));
        }
    }

    public static class o0 extends BaseWrapCipher {
        public o0() {
            super(new u0(new org.bouncycastle.crypto.engines.a()), 16);
        }
    }

    public static class p extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        public p() {
            super("AES", (org.bouncycastle.asn1.y) null);
        }
    }

    public static class p0 extends BaseWrapCipher {
        public p0() {
            super(new w0(new org.bouncycastle.crypto.engines.a()));
        }
    }

    public static class q extends t {
        public q() {
            super(128);
        }
    }

    public static class q0 extends BaseWrapCipher {
        public q0() {
            super(new org.bouncycastle.crypto.engines.d());
        }
    }

    public static class r extends t {
        public r() {
            super(192);
        }
    }

    public static class r0 extends BaseWrapCipher {
        public r0() {
            super(new org.bouncycastle.crypto.engines.e());
        }
    }

    public static class s extends t {
        public s() {
            super(256);
        }
    }

    public static class t extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public t() {
            this(192);
        }

        public t(int i10) {
            super("AES", i10, new org.bouncycastle.crypto.j());
        }
    }

    public static class u extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99253a = a.class.getName();

        /* renamed from: b  reason: collision with root package name */
        private static final String f99254b = "2.16.840.1.101.3.4.2";

        /* renamed from: c  reason: collision with root package name */
        private static final String f99255c = "2.16.840.1.101.3.4.22";

        /* renamed from: d  reason: collision with root package name */
        private static final String f99256d = "2.16.840.1.101.3.4.42";

        public void a(qo.a aVar) {
            qo.a aVar2 = aVar;
            StringBuilder sb2 = new StringBuilder();
            String str = f99253a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar2.addAlgorithm("AlgorithmParameters.AES", sb2.toString());
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.2", "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.22", "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.42", "AES");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar = org.bouncycastle.asn1.nist.d.f96619y;
            sb3.append(yVar);
            aVar2.addAlgorithm(sb3.toString(), "AES");
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar2 = org.bouncycastle.asn1.nist.d.G;
            sb4.append(yVar2);
            aVar2.addAlgorithm(sb4.toString(), "AES");
            StringBuilder sb5 = new StringBuilder();
            sb5.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar3 = org.bouncycastle.asn1.nist.d.O;
            sb5.append(yVar3);
            aVar2.addAlgorithm(sb5.toString(), "AES");
            aVar2.addAlgorithm("AlgorithmParameters.GCM", str + "$AlgParamsGCM");
            StringBuilder sb6 = new StringBuilder();
            sb6.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar4 = org.bouncycastle.asn1.nist.d.C;
            sb6.append(yVar4);
            aVar2.addAlgorithm(sb6.toString(), CodePackage.GCM);
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar5 = org.bouncycastle.asn1.nist.d.K;
            sb7.append(yVar5);
            aVar2.addAlgorithm(sb7.toString(), CodePackage.GCM);
            StringBuilder sb8 = new StringBuilder();
            sb8.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar6 = org.bouncycastle.asn1.nist.d.S;
            sb8.append(yVar6);
            aVar2.addAlgorithm(sb8.toString(), CodePackage.GCM);
            aVar2.addAlgorithm("AlgorithmParameters.CCM", str + "$AlgParamsCCM");
            StringBuilder sb9 = new StringBuilder();
            sb9.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar7 = org.bouncycastle.asn1.nist.d.D;
            sb9.append(yVar7);
            aVar2.addAlgorithm(sb9.toString(), "CCM");
            StringBuilder sb10 = new StringBuilder();
            sb10.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar8 = org.bouncycastle.asn1.nist.d.L;
            sb10.append(yVar8);
            aVar2.addAlgorithm(sb10.toString(), "CCM");
            StringBuilder sb11 = new StringBuilder();
            sb11.append("Alg.Alias.AlgorithmParameters.");
            org.bouncycastle.asn1.y yVar9 = org.bouncycastle.asn1.nist.d.T;
            sb11.append(yVar9);
            aVar2.addAlgorithm(sb11.toString(), "CCM");
            aVar2.addAlgorithm("AlgorithmParameterGenerator.AES", str + "$AlgParamGen");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.2", "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.22", "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.42", "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar, "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar2, "AES");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar3, "AES");
            org.bouncycastle.asn1.y yVar10 = yVar6;
            aVar2.addAttributes("Cipher.AES", a.f99248a);
            org.bouncycastle.asn1.y yVar11 = yVar5;
            aVar2.addAlgorithm("Cipher.AES", str + "$ECB");
            aVar2.addAlgorithm("Alg.Alias.Cipher.2.16.840.1.101.3.4.2", "AES");
            aVar2.addAlgorithm("Alg.Alias.Cipher.2.16.840.1.101.3.4.22", "AES");
            aVar2.addAlgorithm("Alg.Alias.Cipher.2.16.840.1.101.3.4.42", "AES");
            org.bouncycastle.asn1.y yVar12 = org.bouncycastle.asn1.nist.d.f96618x;
            aVar2.addAlgorithm("Cipher", yVar12, str + "$ECB");
            org.bouncycastle.asn1.y yVar13 = org.bouncycastle.asn1.nist.d.F;
            org.bouncycastle.asn1.y yVar14 = yVar12;
            aVar2.addAlgorithm("Cipher", yVar13, str + "$ECB");
            org.bouncycastle.asn1.y yVar15 = org.bouncycastle.asn1.nist.d.N;
            org.bouncycastle.asn1.y yVar16 = yVar13;
            aVar2.addAlgorithm("Cipher", yVar15, str + "$ECB");
            aVar2.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar2.addAlgorithm("Cipher", yVar2, str + "$CBC");
            aVar2.addAlgorithm("Cipher", yVar3, str + "$CBC");
            org.bouncycastle.asn1.y yVar17 = org.bouncycastle.asn1.nist.d.f96620z;
            StringBuilder sb12 = new StringBuilder();
            sb12.append(str);
            org.bouncycastle.asn1.y yVar18 = yVar3;
            sb12.append("$OFB");
            aVar2.addAlgorithm("Cipher", yVar17, sb12.toString());
            org.bouncycastle.asn1.y yVar19 = org.bouncycastle.asn1.nist.d.H;
            StringBuilder sb13 = new StringBuilder();
            sb13.append(str);
            org.bouncycastle.asn1.y yVar20 = yVar15;
            sb13.append("$OFB");
            aVar2.addAlgorithm("Cipher", yVar19, sb13.toString());
            org.bouncycastle.asn1.y yVar21 = org.bouncycastle.asn1.nist.d.P;
            StringBuilder sb14 = new StringBuilder();
            sb14.append(str);
            org.bouncycastle.asn1.y yVar22 = yVar19;
            sb14.append("$OFB");
            aVar2.addAlgorithm("Cipher", yVar21, sb14.toString());
            org.bouncycastle.asn1.y yVar23 = org.bouncycastle.asn1.nist.d.A;
            StringBuilder sb15 = new StringBuilder();
            sb15.append(str);
            org.bouncycastle.asn1.y yVar24 = yVar21;
            sb15.append("$CFB");
            aVar2.addAlgorithm("Cipher", yVar23, sb15.toString());
            org.bouncycastle.asn1.y yVar25 = org.bouncycastle.asn1.nist.d.I;
            StringBuilder sb16 = new StringBuilder();
            sb16.append(str);
            org.bouncycastle.asn1.y yVar26 = yVar2;
            sb16.append("$CFB");
            aVar2.addAlgorithm("Cipher", yVar25, sb16.toString());
            org.bouncycastle.asn1.y yVar27 = org.bouncycastle.asn1.nist.d.Q;
            StringBuilder sb17 = new StringBuilder();
            sb17.append(str);
            org.bouncycastle.asn1.y yVar28 = yVar25;
            sb17.append("$CFB");
            aVar2.addAlgorithm("Cipher", yVar27, sb17.toString());
            aVar2.addAttributes("Cipher.AESWRAP", a.f99248a);
            aVar2.addAlgorithm("Cipher.AESWRAP", str + "$Wrap");
            org.bouncycastle.asn1.y yVar29 = org.bouncycastle.asn1.nist.d.B;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar29, "AESWRAP");
            org.bouncycastle.asn1.y yVar30 = yVar29;
            org.bouncycastle.asn1.y yVar31 = org.bouncycastle.asn1.nist.d.J;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar31, "AESWRAP");
            org.bouncycastle.asn1.y yVar32 = yVar31;
            org.bouncycastle.asn1.y yVar33 = org.bouncycastle.asn1.nist.d.R;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar33, "AESWRAP");
            org.bouncycastle.asn1.y yVar34 = yVar33;
            aVar2.addAlgorithm("Alg.Alias.Cipher.AESKW", "AESWRAP");
            aVar2.addAttributes("Cipher.AESWRAPPAD", a.f99248a);
            aVar2.addAlgorithm("Cipher.AESWRAPPAD", str + "$WrapPad");
            org.bouncycastle.asn1.y yVar35 = org.bouncycastle.asn1.nist.d.E;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar35, "AESWRAPPAD");
            org.bouncycastle.asn1.y yVar36 = yVar35;
            org.bouncycastle.asn1.y yVar37 = org.bouncycastle.asn1.nist.d.M;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar37, "AESWRAPPAD");
            org.bouncycastle.asn1.y yVar38 = yVar37;
            org.bouncycastle.asn1.y yVar39 = org.bouncycastle.asn1.nist.d.U;
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar39, "AESWRAPPAD");
            org.bouncycastle.asn1.y yVar40 = yVar39;
            aVar2.addAlgorithm("Alg.Alias.Cipher.AESKWP", "AESWRAPPAD");
            aVar2.addAlgorithm("Cipher.AESRFC3211WRAP", str + "$RFC3211Wrap");
            aVar2.addAlgorithm("Cipher.AESRFC5649WRAP", str + "$RFC5649Wrap");
            aVar2.addAlgorithm("AlgorithmParameterGenerator.CCM", str + "$AlgParamGenCCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar7, "CCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar8, "CCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar9, "CCM");
            aVar2.addAttributes("Cipher.CCM", a.f99248a);
            aVar2.addAlgorithm("Cipher.CCM", str + "$CCM");
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar7, "CCM");
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar8, "CCM");
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar9, "CCM");
            aVar2.addAlgorithm("AlgorithmParameterGenerator.GCM", str + "$AlgParamGenGCM");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar4, CodePackage.GCM);
            StringBuilder sb18 = new StringBuilder();
            sb18.append("Alg.Alias.AlgorithmParameterGenerator.");
            org.bouncycastle.asn1.y yVar41 = yVar11;
            sb18.append(yVar41);
            aVar2.addAlgorithm(sb18.toString(), CodePackage.GCM);
            StringBuilder sb19 = new StringBuilder();
            sb19.append("Alg.Alias.AlgorithmParameterGenerator.");
            org.bouncycastle.asn1.y yVar42 = yVar10;
            sb19.append(yVar42);
            aVar2.addAlgorithm(sb19.toString(), CodePackage.GCM);
            aVar2.addAttributes("Cipher.GCM", a.f99248a);
            aVar2.addAlgorithm("Cipher.GCM", str + "$GCM");
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar4, CodePackage.GCM);
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar41, CodePackage.GCM);
            aVar2.addAlgorithm("Alg.Alias.Cipher", yVar42, CodePackage.GCM);
            aVar2.addAlgorithm("KeyGenerator.AES", str + "$KeyGen");
            aVar2.addAlgorithm("KeyGenerator.2.16.840.1.101.3.4.2", str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator.2.16.840.1.101.3.4.22", str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator.2.16.840.1.101.3.4.42", str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar14, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar17, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar23, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar16, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar26, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar22, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar28, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar20, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar18, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar24, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar27, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator.AESWRAP", str + "$KeyGen");
            aVar2.addAlgorithm("KeyGenerator", yVar30, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar32, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar34, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar4, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar41, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar42, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar7, str + "$KeyGen128");
            org.bouncycastle.asn1.y yVar43 = yVar8;
            aVar2.addAlgorithm("KeyGenerator", yVar43, str + "$KeyGen192");
            org.bouncycastle.asn1.y yVar44 = yVar9;
            aVar2.addAlgorithm("KeyGenerator", yVar44, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator.AESWRAPPAD", str + "$KeyGen");
            aVar2.addAlgorithm("KeyGenerator", yVar36, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar38, str + "$KeyGen192");
            aVar2.addAlgorithm("KeyGenerator", yVar40, str + "$KeyGen256");
            aVar2.addAlgorithm("Mac.AESCMAC", str + "$AESCMAC");
            aVar2.addAlgorithm("Mac.AESCCMMAC", str + "$AESCCMMAC");
            aVar2.addAlgorithm("Alg.Alias.Mac." + yVar7.d0(), "AESCCMMAC");
            aVar2.addAlgorithm("Alg.Alias.Mac." + yVar43.d0(), "AESCCMMAC");
            aVar2.addAlgorithm("Alg.Alias.Mac." + yVar44.d0(), "AESCCMMAC");
            org.bouncycastle.asn1.y yVar45 = dn.a.f87585l;
            String str2 = "Alg.Alias.Cipher";
            aVar2.addAlgorithm(str2, yVar45, "PBEWITHSHAAND128BITAES-CBC-BC");
            org.bouncycastle.asn1.y yVar46 = dn.a.f87586m;
            aVar2.addAlgorithm(str2, yVar46, "PBEWITHSHAAND192BITAES-CBC-BC");
            org.bouncycastle.asn1.y yVar47 = dn.a.f87587n;
            aVar2.addAlgorithm(str2, yVar47, "PBEWITHSHAAND256BITAES-CBC-BC");
            org.bouncycastle.asn1.y yVar48 = dn.a.f87588o;
            aVar2.addAlgorithm(str2, yVar48, "PBEWITHSHA256AND128BITAES-CBC-BC");
            org.bouncycastle.asn1.y yVar49 = dn.a.f87589p;
            aVar2.addAlgorithm(str2, yVar49, "PBEWITHSHA256AND192BITAES-CBC-BC");
            org.bouncycastle.asn1.y yVar50 = dn.a.f87590q;
            aVar2.addAlgorithm(str2, yVar50, "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Cipher.PBEWITHSHAAND128BITAES-CBC-BC", str + "$PBEWithSHA1AESCBC128");
            aVar2.addAlgorithm("Cipher.PBEWITHSHAAND192BITAES-CBC-BC", str + "$PBEWithSHA1AESCBC192");
            aVar2.addAlgorithm("Cipher.PBEWITHSHAAND256BITAES-CBC-BC", str + "$PBEWithSHA1AESCBC256");
            aVar2.addAlgorithm("Cipher.PBEWITHSHA256AND128BITAES-CBC-BC", str + "$PBEWithSHA256AESCBC128");
            aVar2.addAlgorithm("Cipher.PBEWITHSHA256AND192BITAES-CBC-BC", str + "$PBEWithSHA256AESCBC192");
            aVar2.addAlgorithm("Cipher.PBEWITHSHA256AND256BITAES-CBC-BC", str + "$PBEWithSHA256AESCBC256");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Cipher.PBEWITHMD5AND128BITAES-CBC-OPENSSL", str + "$PBEWithAESCBC");
            aVar2.addAlgorithm("Cipher.PBEWITHMD5AND192BITAES-CBC-OPENSSL", str + "$PBEWithAESCBC");
            aVar2.addAlgorithm("Cipher.PBEWITHMD5AND256BITAES-CBC-OPENSSL", str + "$PBEWithAESCBC");
            aVar2.addAlgorithm("SecretKeyFactory.AES", str + "$KeyFactory");
            aVar2.addAlgorithm("SecretKeyFactory", org.bouncycastle.asn1.nist.d.f96617w, str + "$KeyFactory");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHMD5AND128BITAES-CBC-OPENSSL", str + "$PBEWithMD5And128BitAESCBCOpenSSL");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHMD5AND192BITAES-CBC-OPENSSL", str + "$PBEWithMD5And192BitAESCBCOpenSSL");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHMD5AND256BITAES-CBC-OPENSSL", str + "$PBEWithMD5And256BitAESCBCOpenSSL");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND128BITAES-CBC-BC", str + "$PBEWithSHAAnd128BitAESBC");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND192BITAES-CBC-BC", str + "$PBEWithSHAAnd192BitAESBC");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND256BITAES-CBC-BC", str + "$PBEWithSHAAnd256BitAESBC");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHSHA256AND128BITAES-CBC-BC", str + "$PBEWithSHA256And128BitAESBC");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHSHA256AND192BITAES-CBC-BC", str + "$PBEWithSHA256And192BitAESBC");
            aVar2.addAlgorithm("SecretKeyFactory.PBEWITHSHA256AND256BITAES-CBC-BC", str + "$PBEWithSHA256And256BitAESBC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar45, "PBEWITHSHAAND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar46, "PBEWITHSHAAND192BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar47, "PBEWITHSHAAND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar48, "PBEWITHSHA256AND128BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar49, "PBEWITHSHA256AND192BITAES-CBC-BC");
            org.bouncycastle.asn1.y yVar51 = yVar50;
            aVar2.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar51, "PBEWITHSHA256AND256BITAES-CBC-BC");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND192BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND256BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND128BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND192BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND256BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND128BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND192BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND256BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND128BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND192BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND256BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND128BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND192BITAES-CBC-BC", "PKCS12PBE");
            aVar2.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND256BITAES-CBC-BC", "PKCS12PBE");
            StringBuilder sb20 = new StringBuilder();
            String str3 = "Alg.Alias.AlgorithmParameters.";
            sb20.append(str3);
            sb20.append(yVar45.d0());
            aVar2.addAlgorithm(sb20.toString(), "PKCS12PBE");
            aVar2.addAlgorithm(str3 + yVar46.d0(), "PKCS12PBE");
            aVar2.addAlgorithm(str3 + yVar47.d0(), "PKCS12PBE");
            aVar2.addAlgorithm(str3 + yVar48.d0(), "PKCS12PBE");
            aVar2.addAlgorithm(str3 + yVar49.d0(), "PKCS12PBE");
            aVar2.addAlgorithm(str3 + yVar51.d0(), "PKCS12PBE");
            String str4 = "AES";
            c(aVar2, str4, str + "$AESGMAC", str + "$KeyGen128");
            d(aVar2, str4, str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class v extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public v() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.x(new org.bouncycastle.crypto.engines.a(), 128)), 128);
        }
    }

    public static class w extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public w() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.a()));
        }
    }

    public static class x extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public x() {
            super("PBEWithMD5And128BitAES-CBC-OpenSSL", (org.bouncycastle.asn1.y) null, true, 3, 0, 128, 128);
        }
    }

    public static class y extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public y() {
            super("PBEWithMD5And192BitAES-CBC-OpenSSL", (org.bouncycastle.asn1.y) null, true, 3, 0, 192, 128);
        }
    }

    public static class z extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public z() {
            super("PBEWithMD5And256BitAES-CBC-OpenSSL", (org.bouncycastle.asn1.y) null, true, 3, 0, 256, 128);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f99248a = hashMap;
        hashMap.put("SupportedKeyClasses", "javax.crypto.SecretKey");
        hashMap.put("SupportedKeyFormats", "RAW");
    }

    private a() {
    }
}
