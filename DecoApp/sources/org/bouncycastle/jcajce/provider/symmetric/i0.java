package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.s;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public final class i0 {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public a() {
            super("SipHash", 128, new j());
        }
    }

    public static class b extends e {
        public b() {
            super(new s());
        }
    }

    public static class c extends e {
        public c() {
            super(new s(4, 8));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99284a = i0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99284a;
            sb2.append(str);
            sb2.append("$Mac24");
            aVar.addAlgorithm("Mac.SIPHASH-2-4", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.Mac.SIPHASH", "SIPHASH-2-4");
            aVar.addAlgorithm("Mac.SIPHASH-4-8", str + "$Mac48");
            aVar.addAlgorithm("KeyGenerator.SIPHASH", str + "$KeyGen");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.SIPHASH-2-4", "SIPHASH");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.SIPHASH-4-8", "SIPHASH");
        }
    }

    private i0() {
    }
}
