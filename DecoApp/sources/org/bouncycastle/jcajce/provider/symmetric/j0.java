package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.r;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public final class j0 {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public a() {
            super("SipHash128", 128, new j());
        }
    }

    public static class b extends e {
        public b() {
            super(new r());
        }
    }

    public static class c extends e {
        public c() {
            super(new r(4, 8));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99288a = j0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99288a;
            sb2.append(str);
            sb2.append("$Mac24");
            aVar.addAlgorithm("Mac.SIPHASH128-2-4", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.Mac.SIPHASH128", "SIPHASH128-2-4");
            aVar.addAlgorithm("Mac.SIPHASH128-4-8", str + "$Mac48");
            aVar.addAlgorithm("KeyGenerator.SIPHASH128", str + "$KeyGen");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.SIPHASH128-2-4", "SIPHASH128");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.SIPHASH128-4-8", "SIPHASH128");
        }
    }

    private j0() {
    }
}
