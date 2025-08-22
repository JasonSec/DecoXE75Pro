package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.j1;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class k0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Skipjack IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super((org.bouncycastle.crypto.f) new j1());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("Skipjack", 80, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.c(new j1()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.d(new j1()));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99291a = k0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99291a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.SKIPJACK", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.SKIPJACK", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.SKIPJACK", str + "$AlgParams");
            aVar.addAlgorithm("Mac.SKIPJACKMAC", str + "$Mac");
            aVar.addAlgorithm("Alg.Alias.Mac.SKIPJACK", "SKIPJACKMAC");
            aVar.addAlgorithm("Mac.SKIPJACKMAC/CFB8", str + "$MacCFB8");
            aVar.addAlgorithm("Alg.Alias.Mac.SKIPJACK/CFB8", "SKIPJACKMAC/CFB8");
        }
    }

    private k0() {
    }
}
