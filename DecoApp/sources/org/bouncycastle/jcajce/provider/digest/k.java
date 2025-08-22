package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.digests.u;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class k {

    public static class a extends a implements Cloneable {
        public a() {
            super(new u());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new u((u) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new org.bouncycastle.crypto.macs.k(new u()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACMD5", 128, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99132a = k.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99132a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.MD5", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + s.I5, "MD5");
            b(aVar, "MD5", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "MD5", ln.a.f93011n);
        }
    }

    private k() {
    }
}
