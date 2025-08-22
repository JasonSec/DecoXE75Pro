package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.r1;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class t0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "XTEA IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super((f) new r1());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("XTEA", 128, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99318a = t0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99318a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.XTEA", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.XTEA", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.XTEA", str + "$AlgParams");
        }
    }

    private t0() {
    }
}
