package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.c0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.d;
import org.bouncycastle.jcajce.provider.symmetric.util.g;

public final class n {

    public static class a extends g {
        public a() {
            super(new c0(), 12);
        }
    }

    public static class b extends d {
        public b() {
            super("Grain128", 128, new j());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99303a = n.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99303a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.Grain128", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.Grain128", str + "$KeyGen");
        }
    }

    private n() {
    }
}
