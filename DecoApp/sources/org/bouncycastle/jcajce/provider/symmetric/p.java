package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.e0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.g;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class p {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "HC128 IV";
        }
    }

    public static class b extends g {
        public b() {
            super(new e0(), 16);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HC128", 128, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99308a = p.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99308a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.HC128", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.HC128", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.HC128", str + "$AlgParams");
        }
    }

    private p() {
    }
}
