package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.m;

public class r {

    public static class a extends a implements Cloneable {
        public a() {
            super(new e0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new e0((e0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public b() {
            super(new k(new e0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACSHA256", 256, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99139a = r.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99139a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.SHA-256", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA256", "SHA-256");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.MessageDigest.");
            y yVar = org.bouncycastle.asn1.nist.d.f96586c;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "SHA-256");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHHMACSHA256", str + "$PBEWithMacKeyFactory");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHHMACSHA-256", "PBEWITHHMACSHA256");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar, "PBEWITHHMACSHA256");
            aVar.addAlgorithm("Mac.PBEWITHHMACSHA256", str + "$HashMac");
            b(aVar, "SHA256", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "SHA256", s.L5);
            c(aVar, "SHA256", yVar);
        }
    }

    public static class e extends m {
        public e() {
            super("PBEwithHmacSHA256", (y) null, false, 2, 4, 256, 0);
        }
    }

    private r() {
    }
}
