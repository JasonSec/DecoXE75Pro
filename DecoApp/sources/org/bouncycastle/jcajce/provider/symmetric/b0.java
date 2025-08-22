package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.b1;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.h;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class b0 {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "Rijndael IV";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {

        class a implements h {
            a() {
            }

            public f get() {
                return new b1();
            }
        }

        public b() {
            super((h) new a());
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("Rijndael", 192, new j());
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99259a = b0.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99259a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.RIJNDAEL", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.RIJNDAEL", str + "$KeyGen");
            aVar.addAlgorithm("AlgorithmParameters.RIJNDAEL", str + "$AlgParams");
        }
    }

    private b0() {
    }
}
