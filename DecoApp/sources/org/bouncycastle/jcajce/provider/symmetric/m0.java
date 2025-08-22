package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.k1;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class m0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "TEA IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super((f) new k1());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("TEA", 128, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99302a = m0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99302a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.TEA", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.TEA", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.TEA", str + "$AlgParams");
        }
    }

    private m0() {
    }
}
