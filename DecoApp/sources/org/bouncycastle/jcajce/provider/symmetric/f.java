package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.i;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.crypto.modes.n;
import org.bouncycastle.jcajce.provider.symmetric.util.h;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class f {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "CAST6 IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements h {
            a() {
            }

            public org.bouncycastle.crypto.f get() {
                return new org.bouncycastle.crypto.engines.k();
            }
        }

        public b() {
            super((h) new a());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new i(new n(new org.bouncycastle.crypto.engines.k())));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public d() {
            super("CAST6", 256, new j());
        }
    }

    public static class e extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99271a = f.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99271a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.CAST6", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.CAST6", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.CAST6", str + "$AlgParams");
            c(aVar, "CAST6", str + "$GMAC", str + "$KeyGen");
            d(aVar, "CAST6", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.f$f  reason: collision with other inner class name */
    public static class C0655f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public C0655f() {
            super(new q(new org.bouncycastle.crypto.engines.k()));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public g() {
            super("Poly1305-CAST6", 256, new k0());
        }
    }

    private f() {
    }
}
