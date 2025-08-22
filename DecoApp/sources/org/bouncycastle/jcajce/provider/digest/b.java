package org.bouncycastle.jcajce.provider.digest;

public class b {

    public static class a extends a implements Cloneable {
        public a() {
            super(new org.bouncycastle.crypto.digests.a(160));
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new org.bouncycastle.crypto.digests.a((org.bouncycastle.crypto.digests.a) this.f99122a);
            return aVar;
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.digest.b$b  reason: collision with other inner class name */
    public static class C0639b extends a implements Cloneable {
        public C0639b() {
            super(new org.bouncycastle.crypto.digests.a(256));
        }

        public Object clone() throws CloneNotSupportedException {
            C0639b bVar = (C0639b) super.clone();
            bVar.f99122a = new org.bouncycastle.crypto.digests.a((org.bouncycastle.crypto.digests.a) this.f99122a);
            return bVar;
        }
    }

    public static class c extends a implements Cloneable {
        public c() {
            super(new org.bouncycastle.crypto.digests.a(384));
        }

        public Object clone() throws CloneNotSupportedException {
            c cVar = (c) super.clone();
            cVar.f99122a = new org.bouncycastle.crypto.digests.a((org.bouncycastle.crypto.digests.a) this.f99122a);
            return cVar;
        }
    }

    public static class d extends a implements Cloneable {
        public d() {
            super(new org.bouncycastle.crypto.digests.a(512));
        }

        public Object clone() throws CloneNotSupportedException {
            d dVar = (d) super.clone();
            dVar.f99122a = new org.bouncycastle.crypto.digests.a((org.bouncycastle.crypto.digests.a) this.f99122a);
            return dVar;
        }
    }

    public static class e extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99124a = b.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99124a;
            sb2.append(str);
            sb2.append("$Blake2b512");
            aVar.addAlgorithm("MessageDigest.BLAKE2B-512", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.H, "BLAKE2B-512");
            aVar.addAlgorithm("MessageDigest.BLAKE2B-384", str + "$Blake2b384");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.G, "BLAKE2B-384");
            aVar.addAlgorithm("MessageDigest.BLAKE2B-256", str + "$Blake2b256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.F, "BLAKE2B-256");
            aVar.addAlgorithm("MessageDigest.BLAKE2B-160", str + "$Blake2b160");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.E, "BLAKE2B-160");
        }
    }

    private b() {
    }
}
