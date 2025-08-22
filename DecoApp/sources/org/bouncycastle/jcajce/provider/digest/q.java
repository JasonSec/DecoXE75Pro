package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class q {

    public static class a extends a implements Cloneable {
        public a() {
            super(new d0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new d0((d0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new d0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACSHA224", p1.f96724s4, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99138a = q.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99138a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.SHA-224", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA224", "SHA-224");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.nist.d.f96592f, "SHA-224");
            aVar.addAlgorithm("Mac.PBEWITHHMACSHA224", str + "$HashMac");
            b(aVar, "SHA224", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "SHA224", s.K5);
        }
    }

    private q() {
    }
}
