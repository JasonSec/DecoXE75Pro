package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.q1;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.g;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class s0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "XSalsa20 IV";
        }
    }

    public static class b extends g {
        public b() {
            super(new q1(), 24);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("XSalsa20", 256, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99316a = s0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99316a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.XSALSA20", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.XSALSA20", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.XSALSA20", str + "$AlgParams");
        }
    }

    private s0() {
    }
}
