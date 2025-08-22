package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.t1;
import org.bouncycastle.crypto.engines.v1;
import org.bouncycastle.crypto.macs.v;
import org.bouncycastle.crypto.macs.w;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public class u0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Zuc IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public b() {
            super("ZUC128", 128, new org.bouncycastle.crypto.j());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("ZUC256", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class d extends l0 {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99321a = u0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99321a;
            sb2.append(str);
            sb2.append("$Zuc128");
            aVar.addAlgorithm("Cipher.ZUC-128", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.ZUC-128", str + "$KeyGen128");
            aVar.addAlgorithm("AlgorithmParameters.ZUC-128", str + "$AlgParams");
            aVar.addAlgorithm("Cipher.ZUC-256", str + "$Zuc256");
            aVar.addAlgorithm("KeyGenerator.ZUC-256", str + "$KeyGen256");
            aVar.addAlgorithm("AlgorithmParameters.ZUC-256", str + "$AlgParams");
            aVar.addAlgorithm("Mac.ZUC-128", str + "$ZucMac128");
            aVar.addAlgorithm("Mac.ZUC-256", str + "$ZucMac256");
            aVar.addAlgorithm("Alg.Alias.Mac.ZUC-256-128", "ZUC-256");
            aVar.addAlgorithm("Mac.ZUC-256-64", str + "$ZucMac256_64");
            aVar.addAlgorithm("Mac.ZUC-256-32", str + "$ZucMac256_32");
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public e() {
            super(new t1(), 16, 128);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public f() {
            super(new v1(), 25, 256);
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new v());
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public h() {
            super(new w(128));
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public i() {
            super(new w(32));
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public j() {
            super(new w(64));
        }
    }

    private u0() {
    }
}
