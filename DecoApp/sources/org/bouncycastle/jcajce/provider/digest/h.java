package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.p1;

public class h {

    public static class a extends f {
        public a() {
            super(p1.f96724s4);
        }
    }

    public static class b extends f {
        public b() {
            super(256);
        }
    }

    public static class c extends f {
        public c() {
            super(288);
        }
    }

    public static class d extends f {
        public d() {
            super(384);
        }
    }

    public static class e extends f {
        public e() {
            super(512);
        }
    }

    public static class f extends a implements Cloneable {
        public f(int i10) {
            super(new org.bouncycastle.crypto.digests.q(i10));
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new org.bouncycastle.crypto.digests.q((org.bouncycastle.crypto.digests.q) this.f99122a);
            return aVar;
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.q((int) p1.f96724s4)));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.digest.h$h  reason: collision with other inner class name */
    public static class C0643h extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public C0643h() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.q(256)));
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public i() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.q(288)));
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public j() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.q(384)));
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public k() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.q(512)));
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public l() {
            super("HMACKECCAK224", p1.f96724s4, new org.bouncycastle.crypto.j());
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public m() {
            super("HMACKECCAK256", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class n extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public n() {
            super("HMACKECCAK288", 288, new org.bouncycastle.crypto.j());
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public o() {
            super("HMACKECCAK384", 384, new org.bouncycastle.crypto.j());
        }
    }

    public static class p extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public p() {
            super("HMACKECCAK512", 512, new org.bouncycastle.crypto.j());
        }
    }

    public static class q extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99129a = h.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99129a;
            sb2.append(str);
            sb2.append("$Digest224");
            aVar.addAlgorithm("MessageDigest.KECCAK-224", sb2.toString());
            aVar.addAlgorithm("MessageDigest.KECCAK-288", str + "$Digest288");
            aVar.addAlgorithm("MessageDigest.KECCAK-256", str + "$Digest256");
            aVar.addAlgorithm("MessageDigest.KECCAK-384", str + "$Digest384");
            aVar.addAlgorithm("MessageDigest.KECCAK-512", str + "$Digest512");
            b(aVar, "KECCAK224", str + "$HashMac224", str + "$KeyGenerator224");
            b(aVar, "KECCAK256", str + "$HashMac256", str + "$KeyGenerator256");
            b(aVar, "KECCAK288", str + "$HashMac288", str + "$KeyGenerator288");
            b(aVar, "KECCAK384", str + "$HashMac384", str + "$KeyGenerator384");
            b(aVar, "KECCAK512", str + "$HashMac512", str + "$KeyGenerator512");
        }
    }

    private h() {
    }
}
