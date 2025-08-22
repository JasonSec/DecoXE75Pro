package org.bouncycastle.jcajce.provider.digest;

public class d {

    public static class a extends C0641d {
        public a() {
            super(256);
        }
    }

    public static class b extends C0641d {
        public b() {
            super(384);
        }
    }

    public static class c extends C0641d {
        public c() {
            super(512);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.digest.d$d  reason: collision with other inner class name */
    public static class C0641d extends a implements Cloneable {
        public C0641d(int i10) {
            super(new org.bouncycastle.crypto.digests.f(i10));
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new org.bouncycastle.crypto.digests.f((org.bouncycastle.crypto.digests.f) this.f99122a);
            return aVar;
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.g(256));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public f() {
            super(new org.bouncycastle.crypto.macs.g(384));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new org.bouncycastle.crypto.macs.g(512));
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public h() {
            super("HMACDSTU7564-256", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            super("HMACDSTU7564-384", 384, new org.bouncycastle.crypto.j());
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public j() {
            super("HMACDSTU7564-512", 512, new org.bouncycastle.crypto.j());
        }
    }

    public static class k extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99126a = d.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99126a;
            sb2.append(str);
            sb2.append("$Digest256");
            aVar.addAlgorithm("MessageDigest.DSTU7564-256", sb2.toString());
            aVar.addAlgorithm("MessageDigest.DSTU7564-384", str + "$Digest384");
            aVar.addAlgorithm("MessageDigest.DSTU7564-512", str + "$Digest512");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.ua.g.f97100d, str + "$Digest256");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.ua.g.f97101e, str + "$Digest384");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.ua.g.f97102f, str + "$Digest512");
            b(aVar, "DSTU7564-256", str + "$HashMac256", str + "$KeyGenerator256");
            b(aVar, "DSTU7564-384", str + "$HashMac384", str + "$KeyGenerator384");
            b(aVar, "DSTU7564-512", str + "$HashMac512", str + "$KeyGenerator512");
            c(aVar, "DSTU7564-256", org.bouncycastle.asn1.ua.g.f97103g);
            c(aVar, "DSTU7564-384", org.bouncycastle.asn1.ua.g.f97104h);
            c(aVar, "DSTU7564-512", org.bouncycastle.asn1.ua.g.f97105i);
        }
    }

    private d() {
    }
}
