package org.bouncycastle.jcajce.provider.digest;

import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthType;
import org.bouncycastle.crypto.digests.b0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.jcajce.provider.symmetric.util.e;

public class o {

    public static class a extends a implements Cloneable {
        public a() {
            super(new b0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new b0((b0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends e {
        public b() {
            super(new k(new b0()));
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public c() {
            super("HMACRIPEMD320", BandwidthType.BANDWIDTH320, new j());
        }
    }

    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99136a = o.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99136a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.RIPEMD320", sb2.toString());
            b(aVar, "RIPEMD320", str + "$HashMac", str + "$KeyGenerator");
        }
    }

    private o() {
    }
}
