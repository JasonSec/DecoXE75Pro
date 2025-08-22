package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.m;

public class p {

    public static class a extends a implements Cloneable {
        public a() {
            super(new c0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new c0((c0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public b() {
            super(new k(new c0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACSHA1", 160, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99137a = p.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99137a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.SHA-1", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA1", "SHA-1");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA", "SHA-1");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.MessageDigest.");
            y yVar = org.bouncycastle.asn1.oiw.b.f96700i;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "SHA-1");
            b(aVar, "SHA1", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "SHA1", s.J5);
            c(aVar, "SHA1", ln.a.f93012o);
            aVar.addAlgorithm("Mac.PBEWITHHMACSHA", str + "$SHA1Mac");
            aVar.addAlgorithm("Mac.PBEWITHHMACSHA1", str + "$SHA1Mac");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHHMACSHA", "PBEWITHHMACSHA1");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar, "PBEWITHHMACSHA1");
            aVar.addAlgorithm("Alg.Alias.Mac." + yVar, "PBEWITHHMACSHA");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHHMACSHA1", str + "$PBEWithMacKeyFactory");
        }
    }

    public static class e extends m {
        public e() {
            super("PBEwithHmacSHA", (y) null, false, 2, 1, 160, 0);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public f() {
            super(new k(new c0()));
        }
    }

    private p() {
    }
}
