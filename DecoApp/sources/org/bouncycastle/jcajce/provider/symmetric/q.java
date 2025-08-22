package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.f0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.g;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class q {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "HC256 IV";
        }
    }

    public static class b extends g {
        public b() {
            super(new f0(), 32);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HC256", 256, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99310a = q.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99310a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.HC256", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.HC256", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.HC256", str + "$AlgParams");
        }
    }

    private q() {
    }
}
