package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.m;
import org.bouncycastle.crypto.digests.n;

public class g {

    public static class a extends a implements Cloneable {
        public a() {
            super(new m());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new m((m) this.f99122a);
            return aVar;
        }
    }

    public static class b extends a implements Cloneable {
        public b() {
            super(new n());
        }

        public Object clone() throws CloneNotSupportedException {
            b bVar = (b) super.clone();
            bVar.f99122a = new n((n) this.f99122a);
            return bVar;
        }
    }

    public static class c extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99128a = g.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99128a;
            sb2.append(str);
            sb2.append("$Digest256");
            aVar.addAlgorithm("MessageDigest.HARAKA-256", sb2.toString());
            aVar.addAlgorithm("MessageDigest.HARAKA-512", str + "$Digest512");
        }
    }

    private g() {
    }
}
