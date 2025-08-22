package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.q0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class y {

    public static class a extends a implements Cloneable {
        public a() {
            super(new q0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new q0((q0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new q0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACWHIRLPOOL", 512, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99146a = y.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99146a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.WHIRLPOOL", sb2.toString());
            aVar.addAlgorithm("MessageDigest", pn.a.f98233e, str + "$Digest");
            b(aVar, "WHIRLPOOL", str + "$HashMac", str + "$KeyGenerator");
        }
    }

    private y() {
    }
}
