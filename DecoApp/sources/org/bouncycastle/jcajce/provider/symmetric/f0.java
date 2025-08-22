package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.f1;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.g;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class f0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Salsa20 IV";
        }
    }

    public static class b extends g {
        public b() {
            super(new f1(), 8);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("Salsa20", 128, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99272a = f0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99272a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.SALSA20", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.SALSA20", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.SALSA20", str + "$AlgParams");
        }
    }

    private f0() {
    }
}
