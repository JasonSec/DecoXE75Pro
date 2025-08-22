package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;

public class m {

    public static class a extends a implements Cloneable {
        public a() {
            super(new z());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new z((z) this.f99122a);
            return aVar;
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public b() {
            super(new k(new z()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACRIPEMD160", 160, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99134a = m.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99134a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.RIPEMD160", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.teletrust.b.f97008b, "RIPEMD160");
            b(aVar, "RIPEMD160", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "RIPEMD160", ln.a.f93014q);
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHHMACRIPEMD160", str + "$PBEWithHmacKeyFactory");
            aVar.addAlgorithm("Mac.PBEWITHHMACRIPEMD160", str + "$PBEWithHmac");
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new k(new z()), 2, 2, 160);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public f() {
            super("PBEwithHmacRIPEMD160", (y) null, false, 2, 2, 160, 0);
        }
    }

    private m() {
    }
}
