package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class k {

    public static class a extends d {
        public a() {
            super(128);
        }
    }

    public static class a0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public a0() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(512)));
        }
    }

    public static class b extends d {
        public b() {
            super(256);
        }
    }

    public static class b0 extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public b0() {
            super(new org.bouncycastle.crypto.macs.m(new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(128)), 128));
        }
    }

    public static class c extends d {
        public c() {
            super(512);
        }
    }

    public static class c0 extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c0() {
            super(new org.bouncycastle.crypto.macs.m(new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(256)), 256));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.a {

        /* renamed from: d  reason: collision with root package name */
        private final int f99289d;

        public d(int i10) {
            this.f99289d = i10 / 8;
        }

        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[this.f99289d];
            if (this.f99335b == null) {
                this.f99335b = org.bouncycastle.crypto.n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("DSTU7624");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSTU7624 parameter generation.");
        }
    }

    public static class d0 extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d0() {
            super(new org.bouncycastle.crypto.macs.m(new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(512)), 512));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "DSTU7624 IV";
        }
    }

    public static class e0 extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e0() {
            super(new org.bouncycastle.crypto.macs.m(new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(128)), 128));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.v(128)), 128);
        }
    }

    public static class f0 extends i0 {
        public f0() {
            super(128);
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public g() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.v(256)), 256);
        }
    }

    public static class g0 extends i0 {
        public g0() {
            super(256);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public h() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.v(512)), 512);
        }
    }

    public static class h0 extends i0 {
        public h0() {
            super(512);
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public i() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.r(new org.bouncycastle.crypto.engines.v(128)));
        }
    }

    public static class i0 extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i0() {
            this(256);
        }

        public i0(int i10) {
            super("DSTU7624", i10, new org.bouncycastle.crypto.j());
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public j() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.r(new org.bouncycastle.crypto.engines.v(256)));
        }
    }

    public static class j0 extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99290a = k.class.getName();

        public void a(qo.a aVar) {
            qo.a aVar2 = aVar;
            StringBuilder sb2 = new StringBuilder();
            String str = f99290a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar2.addAlgorithm("AlgorithmParameters.DSTU7624", sb2.toString());
            org.bouncycastle.asn1.y yVar = org.bouncycastle.asn1.ua.g.f97118v;
            aVar2.addAlgorithm("AlgorithmParameters", yVar, str + "$AlgParams");
            org.bouncycastle.asn1.y yVar2 = org.bouncycastle.asn1.ua.g.f97119w;
            aVar2.addAlgorithm("AlgorithmParameters", yVar2, str + "$AlgParams");
            org.bouncycastle.asn1.y yVar3 = org.bouncycastle.asn1.ua.g.f97120x;
            aVar2.addAlgorithm("AlgorithmParameters", yVar3, str + "$AlgParams");
            aVar2.addAlgorithm("AlgorithmParameterGenerator.DSTU7624", str + "$AlgParamGen128");
            aVar2.addAlgorithm("AlgorithmParameterGenerator", yVar, str + "$AlgParamGen128");
            aVar2.addAlgorithm("AlgorithmParameterGenerator", yVar2, str + "$AlgParamGen256");
            aVar2.addAlgorithm("AlgorithmParameterGenerator", yVar3, str + "$AlgParamGen512");
            aVar2.addAlgorithm("Cipher.DSTU7624", str + "$ECB_128");
            aVar2.addAlgorithm("Cipher.DSTU7624-128", str + "$ECB_128");
            aVar2.addAlgorithm("Cipher.DSTU7624-256", str + "$ECB_256");
            aVar2.addAlgorithm("Cipher.DSTU7624-512", str + "$ECB_512");
            org.bouncycastle.asn1.y yVar4 = org.bouncycastle.asn1.ua.g.f97106j;
            aVar2.addAlgorithm("Cipher", yVar4, str + "$ECB128");
            org.bouncycastle.asn1.y yVar5 = org.bouncycastle.asn1.ua.g.f97107k;
            aVar2.addAlgorithm("Cipher", yVar5, str + "$ECB256");
            org.bouncycastle.asn1.y yVar6 = org.bouncycastle.asn1.ua.g.f97108l;
            aVar2.addAlgorithm("Cipher", yVar6, str + "$ECB512");
            aVar2.addAlgorithm("Cipher", yVar, str + "$CBC128");
            aVar2.addAlgorithm("Cipher", yVar2, str + "$CBC256");
            aVar2.addAlgorithm("Cipher", yVar3, str + "$CBC512");
            org.bouncycastle.asn1.y yVar7 = org.bouncycastle.asn1.ua.g.f97121y;
            aVar2.addAlgorithm("Cipher", yVar7, str + "$OFB128");
            org.bouncycastle.asn1.y yVar8 = org.bouncycastle.asn1.ua.g.f97122z;
            aVar2.addAlgorithm("Cipher", yVar8, str + "$OFB256");
            org.bouncycastle.asn1.y yVar9 = org.bouncycastle.asn1.ua.g.A;
            aVar2.addAlgorithm("Cipher", yVar9, str + "$OFB512");
            org.bouncycastle.asn1.y yVar10 = org.bouncycastle.asn1.ua.g.f97112p;
            aVar2.addAlgorithm("Cipher", yVar10, str + "$CFB128");
            org.bouncycastle.asn1.y yVar11 = org.bouncycastle.asn1.ua.g.f97113q;
            aVar2.addAlgorithm("Cipher", yVar11, str + "$CFB256");
            org.bouncycastle.asn1.y yVar12 = org.bouncycastle.asn1.ua.g.f97114r;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            org.bouncycastle.asn1.y yVar13 = yVar11;
            sb3.append("$CFB512");
            aVar2.addAlgorithm("Cipher", yVar12, sb3.toString());
            org.bouncycastle.asn1.y yVar14 = org.bouncycastle.asn1.ua.g.f97109m;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            org.bouncycastle.asn1.y yVar15 = yVar12;
            sb4.append("$CTR128");
            aVar2.addAlgorithm("Cipher", yVar14, sb4.toString());
            org.bouncycastle.asn1.y yVar16 = org.bouncycastle.asn1.ua.g.f97110n;
            StringBuilder sb5 = new StringBuilder();
            sb5.append(str);
            org.bouncycastle.asn1.y yVar17 = yVar14;
            sb5.append("$CTR256");
            aVar2.addAlgorithm("Cipher", yVar16, sb5.toString());
            org.bouncycastle.asn1.y yVar18 = org.bouncycastle.asn1.ua.g.f97111o;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            org.bouncycastle.asn1.y yVar19 = yVar16;
            sb6.append("$CTR512");
            aVar2.addAlgorithm("Cipher", yVar18, sb6.toString());
            org.bouncycastle.asn1.y yVar20 = org.bouncycastle.asn1.ua.g.E;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            org.bouncycastle.asn1.y yVar21 = yVar18;
            sb7.append("$CCM128");
            aVar2.addAlgorithm("Cipher", yVar20, sb7.toString());
            org.bouncycastle.asn1.y yVar22 = org.bouncycastle.asn1.ua.g.F;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            org.bouncycastle.asn1.y yVar23 = yVar20;
            sb8.append("$CCM256");
            aVar2.addAlgorithm("Cipher", yVar22, sb8.toString());
            org.bouncycastle.asn1.y yVar24 = org.bouncycastle.asn1.ua.g.G;
            aVar2.addAlgorithm("Cipher", yVar24, str + "$CCM512");
            aVar2.addAlgorithm("Cipher.DSTU7624KW", str + "$Wrap");
            aVar2.addAlgorithm("Alg.Alias.Cipher.DSTU7624WRAP", "DSTU7624KW");
            aVar2.addAlgorithm("Cipher.DSTU7624-128KW", str + "$Wrap128");
            StringBuilder sb9 = new StringBuilder();
            sb9.append("Alg.Alias.Cipher.");
            org.bouncycastle.asn1.y yVar25 = org.bouncycastle.asn1.ua.g.K;
            org.bouncycastle.asn1.y yVar26 = yVar24;
            sb9.append(yVar25.d0());
            aVar2.addAlgorithm(sb9.toString(), "DSTU7624-128KW");
            aVar2.addAlgorithm("Alg.Alias.Cipher.DSTU7624-128WRAP", "DSTU7624-128KW");
            aVar2.addAlgorithm("Cipher.DSTU7624-256KW", str + "$Wrap256");
            StringBuilder sb10 = new StringBuilder();
            sb10.append("Alg.Alias.Cipher.");
            org.bouncycastle.asn1.y yVar27 = org.bouncycastle.asn1.ua.g.L;
            org.bouncycastle.asn1.y yVar28 = yVar10;
            sb10.append(yVar27.d0());
            aVar2.addAlgorithm(sb10.toString(), "DSTU7624-256KW");
            aVar2.addAlgorithm("Alg.Alias.Cipher.DSTU7624-256WRAP", "DSTU7624-256KW");
            aVar2.addAlgorithm("Cipher.DSTU7624-512KW", str + "$Wrap512");
            StringBuilder sb11 = new StringBuilder();
            sb11.append("Alg.Alias.Cipher.");
            org.bouncycastle.asn1.y yVar29 = org.bouncycastle.asn1.ua.g.M;
            sb11.append(yVar29.d0());
            aVar2.addAlgorithm(sb11.toString(), "DSTU7624-512KW");
            aVar2.addAlgorithm("Alg.Alias.Cipher.DSTU7624-512WRAP", "DSTU7624-512KW");
            aVar2.addAlgorithm("Mac.DSTU7624GMAC", str + "$GMAC");
            aVar2.addAlgorithm("Mac.DSTU7624-128GMAC", str + "$GMAC128");
            StringBuilder sb12 = new StringBuilder();
            sb12.append("Alg.Alias.Mac.");
            org.bouncycastle.asn1.y yVar30 = yVar9;
            org.bouncycastle.asn1.y yVar31 = org.bouncycastle.asn1.ua.g.B;
            org.bouncycastle.asn1.y yVar32 = yVar8;
            sb12.append(yVar31.d0());
            aVar2.addAlgorithm(sb12.toString(), "DSTU7624-128GMAC");
            aVar2.addAlgorithm("Mac.DSTU7624-256GMAC", str + "$GMAC256");
            StringBuilder sb13 = new StringBuilder();
            sb13.append("Alg.Alias.Mac.");
            org.bouncycastle.asn1.y yVar33 = org.bouncycastle.asn1.ua.g.C;
            org.bouncycastle.asn1.y yVar34 = yVar31;
            sb13.append(yVar33.d0());
            aVar2.addAlgorithm(sb13.toString(), "DSTU7624-256GMAC");
            aVar2.addAlgorithm("Mac.DSTU7624-512GMAC", str + "$GMAC512");
            StringBuilder sb14 = new StringBuilder();
            sb14.append("Alg.Alias.Mac.");
            org.bouncycastle.asn1.y yVar35 = org.bouncycastle.asn1.ua.g.D;
            sb14.append(yVar35.d0());
            aVar2.addAlgorithm(sb14.toString(), "DSTU7624-512GMAC");
            aVar2.addAlgorithm("KeyGenerator.DSTU7624", str + "$KeyGen");
            aVar2.addAlgorithm("KeyGenerator", yVar25, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar27, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar29, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar4, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar5, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar6, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar2, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar3, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar7, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar32, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar30, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar28, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar13, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar15, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar17, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar19, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar21, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar23, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar22, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar26, str + "$KeyGen512");
            aVar2.addAlgorithm("KeyGenerator", yVar34, str + "$KeyGen128");
            aVar2.addAlgorithm("KeyGenerator", yVar33, str + "$KeyGen256");
            aVar2.addAlgorithm("KeyGenerator", yVar35, str + "$KeyGen512");
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.k$k  reason: collision with other inner class name */
    public static class C0660k extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public C0660k() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.r(new org.bouncycastle.crypto.engines.v(512)));
        }
    }

    public static class k0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public k0() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.x(new org.bouncycastle.crypto.engines.v(128), 128)), 128);
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public l() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.e(new org.bouncycastle.crypto.engines.v(128), 128)), 128);
        }
    }

    public static class l0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public l0() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.x(new org.bouncycastle.crypto.engines.v(256), 256)), 256);
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public m() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.e(new org.bouncycastle.crypto.engines.v(256), 256)), 256);
        }
    }

    public static class m0 extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public m0() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.x(new org.bouncycastle.crypto.engines.v(512), 512)), 512);
        }
    }

    public static class n extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public n() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.e(new org.bouncycastle.crypto.engines.v(512), 512)), 512);
        }
    }

    public static class n0 extends BaseWrapCipher {
        public n0() {
            super(new org.bouncycastle.crypto.engines.w(128));
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public o() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.s(new org.bouncycastle.crypto.engines.v(128))), 128);
        }
    }

    public static class o0 extends BaseWrapCipher {
        public o0() {
            super(new org.bouncycastle.crypto.engines.w(256));
        }
    }

    public static class p extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public p() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.s(new org.bouncycastle.crypto.engines.v(256))), 256);
        }
    }

    public static class p0 extends BaseWrapCipher {
        public p0() {
            super(new org.bouncycastle.crypto.engines.w(512));
        }
    }

    public static class q extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public q() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.s(new org.bouncycastle.crypto.engines.v(512))), 512);
        }
    }

    public static class q0 extends BaseWrapCipher {
        public q0() {
            super(new org.bouncycastle.crypto.engines.w(128));
        }
    }

    public static class r extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new org.bouncycastle.crypto.engines.v(128);
            }
        }

        public r() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class s extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public s() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.v(128));
        }
    }

    public static class t extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public t() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.v(256));
        }
    }

    public static class u extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public u() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.v(512));
        }
    }

    public static class v extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public v() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.v(128));
        }
    }

    public static class w extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public w() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.v(256));
        }
    }

    public static class x extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public x() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.v(512));
        }
    }

    public static class y extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public y() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(128)));
        }
    }

    public static class z extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public z() {
            super((org.bouncycastle.crypto.modes.a) new org.bouncycastle.crypto.modes.t(new org.bouncycastle.crypto.engines.v(256)));
        }
    }

    private k() {
    }
}
