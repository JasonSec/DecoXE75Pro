package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.digests.t;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class j {

    public static class a extends a implements Cloneable {
        public a() {
            super(new t());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new t((t) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new t()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACMD4", 128, new org.bouncycastle.crypto.j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99131a = j.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99131a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.MD4", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + s.H5, "MD4");
            b(aVar, "MD4", str + "$HashMac", str + "$KeyGenerator");
        }
    }

    private j() {
    }
}
