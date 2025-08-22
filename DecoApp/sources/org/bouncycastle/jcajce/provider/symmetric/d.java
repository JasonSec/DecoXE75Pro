package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.i;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class d {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Blowfish IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new i()), 64);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new org.bouncycastle.crypto.macs.e(new i()));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.d$d  reason: collision with other inner class name */
    public static class C0653d extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public C0653d() {
            super((org.bouncycastle.crypto.f) new i());
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public e() {
            super("Blowfish", 128, new j());
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99265a = d.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99265a;
            sb2.append(str);
            sb2.append("$CMAC");
            aVar.addAlgorithm("Mac.BLOWFISHCMAC", sb2.toString());
            aVar.addAlgorithm("Cipher.BLOWFISH", str + "$ECB");
            y yVar = org.bouncycastle.asn1.misc.c.A;
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar.addAlgorithm("KeyGenerator.BLOWFISH", str + "$KeyGen");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator", yVar, "BLOWFISH");
            aVar.addAlgorithm("AlgorithmParameters.BLOWFISH", str + "$AlgParams");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar, "BLOWFISH");
        }
    }

    private d() {
    }
}
