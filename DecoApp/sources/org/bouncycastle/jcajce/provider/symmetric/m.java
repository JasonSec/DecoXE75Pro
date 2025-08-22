package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.b0;
import org.bouncycastle.crypto.modes.j;
import org.bouncycastle.crypto.modes.k;
import org.bouncycastle.crypto.modes.l;

public class m {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public a() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.i(new b0()), false, 128);
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super(new org.bouncycastle.crypto.h(new k(new b0())), true, 64);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new b0());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public d() {
            super(new org.bouncycastle.crypto.h(new j(new b0(), 8)), false, 128);
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public e() {
            super(new org.bouncycastle.crypto.h(new j(new b0())), false, 128);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public f() {
            this(256);
        }

        public f(int i10) {
            super("GOST3412-2015", i10, new org.bouncycastle.crypto.j());
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new org.bouncycastle.crypto.macs.e(new b0()));
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99301a = m.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99301a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.GOST3412-2015", sb2.toString());
            aVar.addAlgorithm("Cipher.GOST3412-2015/CFB", str + "$GCFB");
            aVar.addAlgorithm("Cipher.GOST3412-2015/CFB8", str + "$GCFB8");
            aVar.addAlgorithm("Cipher.GOST3412-2015/OFB", str + "$OFB");
            aVar.addAlgorithm("Cipher.GOST3412-2015/CBC", str + "$CBC");
            aVar.addAlgorithm("Cipher.GOST3412-2015/CTR", str + "$CTR");
            aVar.addAlgorithm("KeyGenerator.GOST3412-2015", str + "$KeyGen");
            aVar.addAlgorithm("Mac.GOST3412MAC", str + "$Mac");
            aVar.addAlgorithm("Alg.Alias.Mac.GOST3412-2015", "GOST3412MAC");
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public i() {
            super(new org.bouncycastle.crypto.h(new l(new b0())), false, 128);
        }
    }
}
