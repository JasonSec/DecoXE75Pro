package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.generators.k0;
import org.bouncycastle.crypto.macs.q;
import org.bouncycastle.jcajce.provider.symmetric.util.d;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class x {

    public static class a extends d {
        public a() {
            super("Poly1305", 256, new k0());
        }
    }

    public static class b extends e {
        public b() {
            super(new q());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99418a = x.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99418a;
            sb2.append(str);
            sb2.append("$Mac");
            aVar.addAlgorithm("Mac.POLY1305", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.POLY1305", str + "$KeyGen");
        }
    }

    private x() {
    }
}
