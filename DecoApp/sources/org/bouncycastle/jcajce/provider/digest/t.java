package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.macs.p;

public class t {

    public static class a extends a implements Cloneable {
        public a() {
            super(new f0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new f0((f0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public b() {
            super(new k(new f0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACSHA384", 384, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99141a = t.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99141a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.SHA-384", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA384", "SHA-384");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.nist.d.f96588d, "SHA-384");
            aVar.addAlgorithm("Mac.OLDHMACSHA384", str + "$OldSHA384");
            aVar.addAlgorithm("Mac.PBEWITHHMACSHA384", str + "$HashMac");
            b(aVar, "SHA384", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "SHA384", s.N5);
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new p(new f0()));
        }
    }

    private t() {
    }
}
