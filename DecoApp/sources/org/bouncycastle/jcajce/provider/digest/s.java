package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.digests.g0;
import org.bouncycastle.crypto.digests.j0;

public class s {

    public static class a extends e {
        public a() {
            super(p1.f96724s4);
        }
    }

    public static class b extends e {
        public b() {
            super(256);
        }
    }

    public static class c extends e {
        public c() {
            super(384);
        }
    }

    public static class d extends e {
        public d() {
            super(512);
        }
    }

    public static class e extends a implements Cloneable {
        public e(int i10) {
            super(new g0(i10));
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new g0((g0) this.f99122a);
            return aVar;
        }
    }

    public static class f extends a implements Cloneable {
        public f(int i10, int i11) {
            super(new j0(i10));
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new j0((j0) this.f99122a);
            return aVar;
        }
    }

    public static class g extends f {
        public g() {
            super(128, 256);
        }
    }

    public static class h extends f {
        public h() {
            super(256, 512);
        }
    }

    public static class i extends m {
        public i() {
            super(p1.f96724s4);
        }
    }

    public static class j extends m {
        public j() {
            super(256);
        }
    }

    public static class k extends m {
        public k() {
            super(384);
        }
    }

    public static class l extends m {
        public l() {
            super(512);
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public m(int i10) {
            super(new org.bouncycastle.crypto.macs.k(new g0(i10)));
        }
    }

    public static class n extends r {
        public n() {
            super(p1.f96724s4);
        }
    }

    public static class o extends r {
        public o() {
            super(256);
        }
    }

    public static class p extends r {
        public p() {
            super(384);
        }
    }

    public static class q extends r {
        public q() {
            super(512);
        }
    }

    public static class r extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public r(int i10) {
            super("HMACSHA3-" + i10, i10, new org.bouncycastle.crypto.j());
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.digest.s$s  reason: collision with other inner class name */
    public static class C0644s extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99140a = s.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99140a;
            sb2.append(str);
            sb2.append("$Digest224");
            aVar.addAlgorithm("MessageDigest.SHA3-224", sb2.toString());
            aVar.addAlgorithm("MessageDigest.SHA3-256", str + "$Digest256");
            aVar.addAlgorithm("MessageDigest.SHA3-384", str + "$Digest384");
            aVar.addAlgorithm("MessageDigest.SHA3-512", str + "$Digest512");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.nist.d.f96598i, str + "$Digest224");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.nist.d.f96600j, str + "$Digest256");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.nist.d.f96602k, str + "$Digest384");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.nist.d.f96604l, str + "$Digest512");
            aVar.addAlgorithm("MessageDigest.SHAKE256-512", str + "$DigestShake256_512");
            aVar.addAlgorithm("MessageDigest.SHAKE128-256", str + "$DigestShake128_256");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.nist.d.f96608n, str + "$DigestShake256_512");
            aVar.addAlgorithm("MessageDigest", org.bouncycastle.asn1.nist.d.f96606m, str + "$DigestShake128_256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHAKE256", "SHAKE256-512");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHAKE128", "SHAKE128-256");
            b(aVar, org.apache.commons.codec.digest.f.f94475j, str + "$HashMac224", str + "$KeyGenerator224");
            c(aVar, org.apache.commons.codec.digest.f.f94475j, org.bouncycastle.asn1.nist.d.f96609o);
            b(aVar, "SHA3-256", str + "$HashMac256", str + "$KeyGenerator256");
            c(aVar, "SHA3-256", org.bouncycastle.asn1.nist.d.f96610p);
            b(aVar, org.apache.commons.codec.digest.f.f94477l, str + "$HashMac384", str + "$KeyGenerator384");
            c(aVar, org.apache.commons.codec.digest.f.f94477l, org.bouncycastle.asn1.nist.d.f96611q);
            b(aVar, org.apache.commons.codec.digest.f.f94478m, str + "$HashMac512", str + "$KeyGenerator512");
            c(aVar, org.apache.commons.codec.digest.f.f94478m, org.bouncycastle.asn1.nist.d.f96612r);
        }
    }

    private s() {
    }
}
