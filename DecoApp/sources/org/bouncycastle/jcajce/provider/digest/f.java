package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.symmetric.util.m;

public class f {

    public static class a extends a implements Cloneable {
        public a() {
            super(new org.bouncycastle.crypto.digests.j());
        }

        public Object clone() throws CloneNotSupportedException {
            a aVar = (a) super.clone();
            aVar.f99122a = new org.bouncycastle.crypto.digests.j((org.bouncycastle.crypto.digests.j) this.f99122a);
            return aVar;
        }
    }

    public static class b extends a implements Cloneable {
        public b() {
            super(new org.bouncycastle.crypto.digests.k());
        }

        public Object clone() throws CloneNotSupportedException {
            b bVar = (b) super.clone();
            bVar.f99122a = new org.bouncycastle.crypto.digests.k((org.bouncycastle.crypto.digests.k) this.f99122a);
            return bVar;
        }
    }

    public static class c extends a implements Cloneable {
        public c() {
            super(new org.bouncycastle.crypto.digests.h());
        }

        public Object clone() throws CloneNotSupportedException {
            c cVar = (c) super.clone();
            cVar.f99122a = new org.bouncycastle.crypto.digests.h((org.bouncycastle.crypto.digests.h) this.f99122a);
            return cVar;
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.j()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.k()));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.digest.f$f  reason: collision with other inner class name */
    public static class C0642f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public C0642f() {
            super(new org.bouncycastle.crypto.macs.k(new org.bouncycastle.crypto.digests.h()));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public g() {
            super("HMACGOST3411", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public h() {
            super("HMACGOST3411", 512, new org.bouncycastle.crypto.j());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            super("HMACGOST3411", 256, new org.bouncycastle.crypto.j());
        }
    }

    public static class j extends e {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99127a = f.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99127a;
            sb2.append(str);
            sb2.append("$Digest");
            aVar.addAlgorithm("MessageDigest.GOST3411", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.MessageDigest.GOST", "GOST3411");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.GOST-3411", "GOST3411");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.MessageDigest.");
            y yVar = org.bouncycastle.asn1.cryptopro.a.f96024b;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "GOST3411");
            b(aVar, "GOST3411", str + "$HashMac", str + "$KeyGenerator");
            c(aVar, "GOST3411", yVar);
            aVar.addAlgorithm("MessageDigest.GOST3411-2012-256", str + "$Digest2012_256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.GOST-2012-256", "GOST3411-2012-256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.GOST-3411-2012-256", "GOST3411-2012-256");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + vn.a.f98434c, "GOST3411-2012-256");
            b(aVar, "GOST3411-2012-256", str + "$HashMac2012_256", str + "$KeyGenerator2012_256");
            c(aVar, "GOST3411-2012-256", vn.a.f98436e);
            aVar.addAlgorithm("MessageDigest.GOST3411-2012-512", str + "$Digest2012_512");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.GOST-2012-512", "GOST3411-2012-512");
            aVar.addAlgorithm("Alg.Alias.MessageDigest.GOST-3411-2012-512", "GOST3411-2012-512");
            aVar.addAlgorithm("Alg.Alias.MessageDigest." + vn.a.f98435d, "GOST3411-2012-512");
            b(aVar, "GOST3411-2012-512", str + "$HashMac2012_512", str + "$KeyGenerator2012_512");
            c(aVar, "GOST3411-2012-512", vn.a.f98437f);
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHHMACGOST3411", str + "$PBEWithMacKeyFactory");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar, "PBEWITHHMACGOST3411");
        }
    }

    public static class k extends m {
        public k() {
            super("PBEwithHmacGOST3411", (y) null, false, 2, 6, 256, 0);
        }
    }

    private f() {
    }
}
