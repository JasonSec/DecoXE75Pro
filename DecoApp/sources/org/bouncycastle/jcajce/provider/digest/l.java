package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.y;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class l {

    public static class a extends a implements Cloneable {
        public a() {
            super(new y());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new y((y) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new y()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACRIPEMD128", 128, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99133a = l.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99133a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.RIPEMD128", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.teletrust.b.f97009c, "RIPEMD128");
            b(aVar, "RIPEMD128", str + "$HashMac", str + "$KeyGenerator");
        }
    }

    private l() {
    }
}
