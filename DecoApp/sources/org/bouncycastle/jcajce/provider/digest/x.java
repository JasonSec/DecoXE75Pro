package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.o0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.m;

public class x {

    public static class a extends a implements Cloneable {
        public a() {
            super(new o0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new o0((o0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public b() {
            super(new k(new o0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACTIGER", 192, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99145a = x.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99145a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.TIGER", sb2.toString());
            aVar.addAlgorithm("MessageDigest.Tiger", str + "$Digest");
            b(aVar, "TIGER", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "TIGER", ln.a.f93013p);
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHHMACTIGER", str + "$PBEWithMacKeyFactory");
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new k(new o0()), 2, 3, 192);
        }
    }

    public static class f extends m {
        public f() {
            super("PBEwithHmacTiger", (y) null, false, 2, 3, 192, 0);
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new k(new o0()));
        }
    }

    private x() {
    }
}
