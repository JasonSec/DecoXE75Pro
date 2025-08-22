package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.n1;
import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.crypto.modes.n;
import org.bouncycastle.jcajce.provider.symmetric.util.k;
import org.bouncycastle.jcajce.provider.symmetric.util.m;

public final class p0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Twofish IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new n1();
            }
        }

        public b() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new org.bouncycastle.crypto.macs.i(new n(new n1())));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public d() {
            super("Twofish", 256, new j());
        }
    }

    public static class e extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99309a = p0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99309a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.Twofish", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.Twofish", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.Twofish", str + "$AlgParams");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDTWOFISH-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Cipher.PBEWITHSHAANDTWOFISH-CBC", str + "$PBEWithSHA");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAANDTWOFISH-CBC", str + "$PBEWithSHAKeyFactory");
            c(aVar, "Twofish", str + "$GMAC", str + "$KeyGen");
            d(aVar, "Twofish", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f() {
            super(new org.bouncycastle.crypto.modes.c(new n1()), 2, 1, 256, 16);
        }
    }

    public static class g extends m {
        public g() {
            super("PBEwithSHAandTwofish-CBC", (y) null, true, 2, 1, 256, 128);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public h() {
            super(new q(new n1()));
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            super("Poly1305-Twofish", 256, new k0());
        }
    }

    private p0() {
    }
}
