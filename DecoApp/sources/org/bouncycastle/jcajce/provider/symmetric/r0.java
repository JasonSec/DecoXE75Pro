package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.p1;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.d;
import org.bouncycastle.jcajce.provider.symmetric.util.g;

public final class r0 {

    public static class a extends g {
        public a() {
            super(new p1(), 16);
        }
    }

    public static class b extends d {
        public b() {
            super("VMPC-KSA3", 128, new j());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99314a = r0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99314a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.VMPC-KSA3", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.VMPC-KSA3", str + "$KeyGen");
        }
    }

    private r0() {
    }
}
