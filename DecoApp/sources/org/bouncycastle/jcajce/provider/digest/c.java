package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.p1;

public class c {

    public static class a extends a implements Cloneable {
        public a() {
            super(new org.bouncycastle.crypto.digests.b(128));
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new org.bouncycastle.crypto.digests.b((org.bouncycastle.crypto.digests.b) this.f99122a);
            return aVar;
        }
    }

    public static class b extends a implements Cloneable {
        public b() {
            super(new org.bouncycastle.crypto.digests.b(160));
        }

        public Object clone() throws CloneNotSupportedException {
            b bVar = (b) super.clone();
            bVar.f99122a = new org.bouncycastle.crypto.digests.b((org.bouncycastle.crypto.digests.b) this.f99122a);
            return bVar;
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.digest.c$c  reason: collision with other inner class name */
    public static class C0640c extends a implements Cloneable {
        public C0640c() {
            super(new org.bouncycastle.crypto.digests.b((int) p1.f96724s4));
        }

        public Object clone() throws CloneNotSupportedException {
            C0640c cVar = (C0640c) super.clone();
            cVar.f99122a = new org.bouncycastle.crypto.digests.b((org.bouncycastle.crypto.digests.b) this.f99122a);
            return cVar;
        }
    }

    public static class d extends a implements Cloneable {
        public d() {
            super(new org.bouncycastle.crypto.digests.b(256));
        }

        public Object clone() throws CloneNotSupportedException {
            d dVar = (d) super.clone();
            dVar.f99122a = new org.bouncycastle.crypto.digests.b((org.bouncycastle.crypto.digests.b) this.f99122a);
            return dVar;
        }
    }

    public static class e extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99125a = c.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99125a;
            sb2.append(str);
            sb2.append("$Blake2s256");
            aVar.addAlgorithm("MessageDigest.BLAKE2S-256", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.L, "BLAKE2S-256");
            aVar.addAlgorithm("MessageDigest.BLAKE2S-224", str + "$Blake2s224");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.K, "BLAKE2S-224");
            aVar.addAlgorithm("MessageDigest.BLAKE2S-160", str + "$Blake2s160");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.J, "BLAKE2S-160");
            aVar.addAlgorithm("MessageDigest.BLAKE2S-128", str + "$Blake2s128");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.misc.c.I, "BLAKE2S-128");
        }
    }

    private c() {
    }
}
