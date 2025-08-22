package org.bouncycastle.operator.bc;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.digests.a0;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.g0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.digests.k0;
import org.bouncycastle.crypto.digests.y;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.operator.OperatorCreationException;

public class j implements l {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f101033a = b();

    /* renamed from: b  reason: collision with root package name */
    public static final l f101034b = new j();

    static class a implements l {
        a() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new j0(128);
        }
    }

    static class b implements l {
        b() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new j0(256);
        }
    }

    static class c implements l {
        c() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new x(new j0(128), org.bouncycastle.asn1.t.Z(bVar.Q()).i0());
        }
    }

    static class d implements l {
        d() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new x(new j0(256), org.bouncycastle.asn1.t.Z(bVar.Q()).i0());
        }
    }

    static class e implements l {
        e() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new org.bouncycastle.crypto.digests.u();
        }
    }

    static class f implements l {
        f() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new org.bouncycastle.crypto.digests.t();
        }
    }

    static class g implements l {
        g() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new org.bouncycastle.crypto.digests.s();
        }
    }

    static class h implements l {
        h() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new org.bouncycastle.crypto.digests.h();
        }
    }

    static class i implements l {
        i() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new org.bouncycastle.crypto.digests.j();
        }
    }

    /* renamed from: org.bouncycastle.operator.bc.j$j  reason: collision with other inner class name */
    static class C0679j implements l {
        C0679j() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new org.bouncycastle.crypto.digests.k();
        }
    }

    static class k implements l {
        k() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new c0();
        }
    }

    static class l implements l {
        l() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new y();
        }
    }

    static class m implements l {
        m() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new z();
        }
    }

    static class n implements l {
        n() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new a0();
        }
    }

    static class o implements l {
        o() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new k0();
        }
    }

    static class p implements l {
        p() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new d0();
        }
    }

    static class q implements l {
        q() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new e0();
        }
    }

    static class r implements l {
        r() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new f0();
        }
    }

    static class s implements l {
        s() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new h0();
        }
    }

    static class t implements l {
        t() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new g0((int) p1.f96724s4);
        }
    }

    static class u implements l {
        u() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new g0(256);
        }
    }

    static class v implements l {
        v() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new g0(384);
        }
    }

    static class w implements l {
        w() {
        }

        public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) {
            return new g0(512);
        }
    }

    private static class x implements m0 {

        /* renamed from: a  reason: collision with root package name */
        private final m0 f101035a;

        /* renamed from: b  reason: collision with root package name */
        private final int f101036b;

        x(m0 m0Var, int i10) {
            this.f101035a = m0Var;
            this.f101036b = i10;
        }

        public String b() {
            return this.f101035a.b() + "-" + this.f101036b;
        }

        public int doFinal(byte[] bArr, int i10) {
            return g(bArr, i10, e());
        }

        public int e() {
            return (this.f101036b + 7) / 8;
        }

        public int f(byte[] bArr, int i10, int i11) {
            return this.f101035a.f(bArr, i10, i11);
        }

        public int g(byte[] bArr, int i10, int i11) {
            return this.f101035a.g(bArr, i10, i11);
        }

        public int h() {
            return this.f101035a.h();
        }

        public void reset() {
            this.f101035a.reset();
        }

        public void update(byte b10) {
            this.f101035a.update(b10);
        }

        public void update(byte[] bArr, int i10, int i11) {
            this.f101035a.update(bArr, i10, i11);
        }
    }

    private j() {
    }

    private static Map b() {
        HashMap hashMap = new HashMap();
        hashMap.put(org.bouncycastle.asn1.oiw.b.f96700i, new k());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96592f, new p());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96586c, new q());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96588d, new r());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96590e, new s());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96598i, new t());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96600j, new u());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96602k, new v());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96604l, new w());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96606m, new a());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96608n, new b());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96613s, new c());
        hashMap.put(org.bouncycastle.asn1.nist.d.f96614t, new d());
        hashMap.put(org.bouncycastle.asn1.pkcs.s.I5, new e());
        hashMap.put(org.bouncycastle.asn1.pkcs.s.H5, new f());
        hashMap.put(org.bouncycastle.asn1.pkcs.s.F5, new g());
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96024b, new h());
        hashMap.put(vn.a.f98434c, new i());
        hashMap.put(vn.a.f98435d, new C0679j());
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97009c, new l());
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97008b, new m());
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97010d, new n());
        hashMap.put(org.bouncycastle.asn1.gm.b.f96377b0, new o());
        return Collections.unmodifiableMap(hashMap);
    }

    public org.bouncycastle.crypto.v a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
        l lVar = (l) f101033a.get(bVar.J());
        if (lVar != null) {
            return lVar.a(bVar);
        }
        throw new OperatorCreationException("cannot recognise digest");
    }
}
