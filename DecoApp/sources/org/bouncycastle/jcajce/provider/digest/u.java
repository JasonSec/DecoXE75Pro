package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.i0;
import org.bouncycastle.crypto.macs.p;

public class u {

    public static class a extends a implements Cloneable {
        public a() {
            super(new h0());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new h0((h0) this.f99122a);
            return aVar;
        }
    }

    public static class b extends d {
        public b() {
            super(p1.f96724s4);
        }
    }

    public static class c extends d {
        public c() {
            super(256);
        }
    }

    public static class d extends a implements Cloneable {
        public d(int i10) {
            super(new i0(i10));
        }

        public Object clone() throws CloneNotSupportedException {
            d dVar = (d) super.clone();
            dVar.f99122a = new i0((i0) this.f99122a);
            return dVar;
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.k(new h0()));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public f() {
            super(new org.bouncycastle.crypto.macs.k(new i0((int) p1.f96724s4)));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new org.bouncycastle.crypto.macs.k(new i0(256)));
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public h() {
            super("HMACSHA512", 512, new org.bouncycastle.crypto.j());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            super("HMACSHA512/224", p1.f96724s4, new org.bouncycastle.crypto.j());
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public j() {
            super("HMACSHA512/256", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class k extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99142a = u.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99142a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.SHA-512", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512", "SHA-512");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.nist.d.f96590e, "SHA-512");
            aVar.addAlgorithm("MessageDigest.SHA-512/224", str + "$DigestT224");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512/224", org.apache.commons.codec.digest.f.f94473h);
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512224", org.apache.commons.codec.digest.f.f94473h);
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA-512(224)", org.apache.commons.codec.digest.f.f94473h);
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512(224)", org.apache.commons.codec.digest.f.f94473h);
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.nist.d.f96594g, org.apache.commons.codec.digest.f.f94473h);
            aVar.addAlgorithm("MessageDigest.SHA-512/256", str + "$DigestT256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512/256", "SHA-512/256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512256", "SHA-512/256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA-512(256)", "SHA-512/256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.SHA512(256)", "SHA-512/256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + org.bouncycastle.asn1.nist.d.f96596h, "SHA-512/256");
            aVar.addAlgorithm("Mac.OLDHMACSHA512", str + "$OldSHA512");
            aVar.addAlgorithm("Mac.PBEWITHHMACSHA512", str + "$HashMac");
            b(aVar, "SHA512", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "SHA512", s.O5);
            b(aVar, "SHA512/224", str + "$HashMacT224", str + "$KeyGeneratorT224");
            b(aVar, "SHA512/256", str + "$HashMacT256", str + "$KeyGeneratorT256");
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public l() {
            super(new p(new h0()));
        }
    }

    private u() {
    }
}
