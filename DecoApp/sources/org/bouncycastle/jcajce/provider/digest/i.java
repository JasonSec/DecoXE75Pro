package org.bouncycastle.jcajce.provider.digest;

import org.apache.commons.codec.digest.f;
import org.bouncycastle.crypto.digests.s;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class i {

    public static class a extends a implements Cloneable {
        public a() {
            super(new s());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new s((s) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new s()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACMD2", 128, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99130a = i.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99130a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.MD2", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.pkcs.s.F5, f.f94466a);
            b(aVar, f.f94466a, str + "$HashMac", str + "$KeyGenerator");
        }
    }

    private i() {
    }
}
