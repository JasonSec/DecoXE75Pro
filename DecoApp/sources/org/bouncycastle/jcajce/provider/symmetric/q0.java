package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.o1;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.u;
import org.bouncycastle.jcajce.provider.symmetric.util.e;
import org.bouncycastle.jcajce.provider.symmetric.util.g;

public final class q0 {

    public static class a extends g {
        public a() {
            super(new o1(), 16);
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public b() {
            super("VMPC", 128, new j());
        }
    }

    public static class c extends e {
        public c() {
            super(new u());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99311a = q0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99311a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.VMPC", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.VMPC", str + "$KeyGen");
            aVar.addAlgorithm("Mac.VMPCMAC", str + "$Mac");
            aVar.addAlgorithm("Alg.Alias.Mac.VMPC", "VMPCMAC");
            aVar.addAlgorithm("Alg.Alias.Mac.VMPC-MAC", "VMPCMAC");
        }
    }

    private q0() {
    }
}
