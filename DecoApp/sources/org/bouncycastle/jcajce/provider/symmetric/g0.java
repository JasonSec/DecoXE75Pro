package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.g1;
import org.bouncycastle.crypto.engines.m1;
import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.crypto.modes.x;

public final class g0 {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Serpent IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new g1()), 128);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super(new org.bouncycastle.crypto.h(new org.bouncycastle.crypto.modes.e(new g1(), 128)), 128);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new g1();
            }
        }

        public d() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public e() {
            super("Serpent", 192, new org.bouncycastle.crypto.j());
        }
    }

    public static class f extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99274a = g0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99274a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.Serpent", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.Serpent", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.Serpent", str + "$AlgParams");
            aVar.addAlgorithm("Cipher.Tnepres", str + "$TECB");
            aVar.addAlgorithm("KeyGenerator.Tnepres", str + "$TKeyGen");
            aVar.addAlgorithm("AlgorithmParameters.Tnepres", str + "$TAlgParams");
            aVar.addAlgorithm("Cipher", kn.a.f92220j, str + "$ECB");
            aVar.addAlgorithm("Cipher", kn.a.f92224n, str + "$ECB");
            aVar.addAlgorithm("Cipher", kn.a.f92228r, str + "$ECB");
            aVar.addAlgorithm("Cipher", kn.a.f92221k, str + "$CBC");
            aVar.addAlgorithm("Cipher", kn.a.f92225o, str + "$CBC");
            aVar.addAlgorithm("Cipher", kn.a.f92229s, str + "$CBC");
            aVar.addAlgorithm("Cipher", kn.a.f92223m, str + "$CFB");
            aVar.addAlgorithm("Cipher", kn.a.f92227q, str + "$CFB");
            aVar.addAlgorithm("Cipher", kn.a.f92231u, str + "$CFB");
            aVar.addAlgorithm("Cipher", kn.a.f92222l, str + "$OFB");
            aVar.addAlgorithm("Cipher", kn.a.f92226p, str + "$OFB");
            aVar.addAlgorithm("Cipher", kn.a.f92230t, str + "$OFB");
            c(aVar, "SERPENT", str + "$SerpentGMAC", str + "$KeyGen");
            c(aVar, "TNEPRES", str + "$TSerpentGMAC", str + "$TKeyGen");
            d(aVar, "SERPENT", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public g() {
            super(new org.bouncycastle.crypto.h(new x(new g1(), 128)), 128);
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public h() {
            super(new q(new g1()));
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            super("Poly1305-Serpent", 256, new k0());
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public j() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new g1())));
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Tnepres IV";
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements org.bouncycastle.jcajce.provider.symmetric.util.h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new m1();
            }
        }

        public l() {
            super((org.bouncycastle.jcajce.provider.symmetric.util.h) new a());
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public m() {
            super("Tnepres", 192, new org.bouncycastle.crypto.j());
        }
    }

    public static class n extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public n() {
            super(new org.bouncycastle.crypto.macs.i(new org.bouncycastle.crypto.modes.n(new m1())));
        }
    }

    private g0() {
    }
}
