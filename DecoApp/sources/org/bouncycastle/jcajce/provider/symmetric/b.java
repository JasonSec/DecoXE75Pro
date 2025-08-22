package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.q0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.m;

public final class b {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public a() {
            super(new q0(), 0);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.b$b  reason: collision with other inner class name */
    public static class C0651b extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public C0651b() {
            super("RC4", 128, new j());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99258a = b.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99258a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.ARC4", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.Cipher", s.D5, "ARC4");
            aVar.addAlgorithm("Alg.Alias.Cipher.ARCFOUR", "ARC4");
            aVar.addAlgorithm("Alg.Alias.Cipher.RC4", "ARC4");
            aVar.addAlgorithm("KeyGenerator.ARC4", str + "$KeyGen");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.RC4", "ARC4");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.1.2.840.113549.3.4", "ARC4");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND128BITRC4", str + "$PBEWithSHAAnd128BitKeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND40BITRC4", str + "$PBEWithSHAAnd40BitKeyFactory");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.AlgorithmParameters.");
            y yVar = s.N7;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "PKCS12PBE");
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Alg.Alias.AlgorithmParameters.");
            y yVar2 = s.O7;
            sb4.append(yVar2);
            aVar.addAlgorithm(sb4.toString(), "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND40BITRC4", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITRC4", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDRC4", "PKCS12PBE");
            aVar.addAlgorithm("Cipher.PBEWITHSHAAND128BITRC4", str + "$PBEWithSHAAnd128Bit");
            aVar.addAlgorithm("Cipher.PBEWITHSHAAND40BITRC4", str + "$PBEWithSHAAnd40Bit");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar, "PBEWITHSHAAND128BITRC4");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar2, "PBEWITHSHAAND40BITRC4");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITRC4", "PBEWITHSHAAND128BITRC4");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND40BITRC4", "PBEWITHSHAAND40BITRC4");
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar, "PBEWITHSHAAND128BITRC4");
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar2, "PBEWITHSHAAND40BITRC4");
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public d() {
            super(new q0(), 0, 128, 1);
        }
    }

    public static class e extends m {
        public e() {
            super("PBEWithSHAAnd128BitRC4", s.N7, true, 2, 1, 128, 0);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public f() {
            super(new q0(), 0, 40, 1);
        }
    }

    public static class g extends m {
        public g() {
            super("PBEWithSHAAnd128BitRC4", s.N7, true, 2, 1, 40, 0);
        }
    }

    private b() {
    }
}
