package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.k0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class v {

    public static class a extends a implements Cloneable {
        public a() {
            super(new k0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new k0((k0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new k0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACSM3", 256, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99143a = v.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99143a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.SM3", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SM3", "SM3");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.1.2.156.197.1.401", "SM3");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.gm.b.f96377b0, "SM3");
            b(aVar, "SM3", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "SM3", org.bouncycastle.asn1.gm.b.f96379c0);
        }
    }

    private v() {
    }
}
