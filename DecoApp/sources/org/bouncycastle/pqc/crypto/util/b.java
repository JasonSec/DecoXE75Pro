package org.bouncycastle.pqc.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.lms.a;
import org.bouncycastle.pqc.crypto.lms.f;
import org.bouncycastle.pqc.crypto.qtesla.e;
import org.bouncycastle.pqc.crypto.sphincs.i;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.bouncycastle.pqc.crypto.xmss.e0;
import org.bouncycastle.pqc.crypto.xmss.k0;
import org.bouncycastle.pqc.crypto.xmss.x;
import org.bouncycastle.util.o;
import yo.g;
import yo.k;
import yo.l;
import yo.m;
import yo.n;
import yo.p;

public class b {
    private b() {
    }

    public static u a(c cVar) throws IOException {
        return b(cVar, (h0) null);
    }

    public static u b(c cVar, h0 h0Var) throws IOException {
        if (cVar instanceof e) {
            e eVar = (e) cVar;
            return new u(e.d(eVar.g()), new f2(eVar.f()), h0Var);
        } else if (cVar instanceof i) {
            i iVar = (i) cVar;
            return new u(new org.bouncycastle.asn1.x509.b(g.f104523r, new k(e.f(iVar.f()))), new f2(iVar.g()));
        } else if (cVar instanceof org.bouncycastle.pqc.crypto.newhope.g) {
            org.bouncycastle.asn1.x509.b bVar = new org.bouncycastle.asn1.x509.b(g.f104527v);
            short[] f10 = ((org.bouncycastle.pqc.crypto.newhope.g) cVar).f();
            byte[] bArr = new byte[(f10.length * 2)];
            for (int i10 = 0; i10 != f10.length; i10++) {
                o.M(f10[i10], bArr, i10 * 2);
            }
            return new u(bVar, new f2(bArr));
        } else if (cVar instanceof org.bouncycastle.pqc.crypto.lms.u) {
            org.bouncycastle.pqc.crypto.lms.u uVar = (org.bouncycastle.pqc.crypto.lms.u) cVar;
            byte[] b10 = a.i().m(1).c(uVar).b();
            return new u(new org.bouncycastle.asn1.x509.b(s.J6), new f2(b10), h0Var, a.i().m(1).c(uVar.s()).b());
        } else if (cVar instanceof f) {
            f fVar = (f) cVar;
            byte[] b11 = a.i().m(fVar.l()).c(fVar).b();
            return new u(new org.bouncycastle.asn1.x509.b(s.J6), new f2(b11), h0Var, a.i().m(fVar.l()).c(fVar.n().h()).b());
        } else if (cVar instanceof e0) {
            e0 e0Var = (e0) cVar;
            return new u(new org.bouncycastle.asn1.x509.b(g.f104528w, new l(e0Var.k().b(), e.h(e0Var.f()))), c(e0Var), h0Var);
        } else if (cVar instanceof x) {
            x xVar = (x) cVar;
            return new u(new org.bouncycastle.asn1.x509.b(g.F, new m(xVar.k().a(), xVar.k().b(), e.h(xVar.f()))), d(xVar), h0Var);
        } else if (cVar instanceof org.bouncycastle.pqc.crypto.mceliece.g) {
            org.bouncycastle.pqc.crypto.mceliece.g gVar = (org.bouncycastle.pqc.crypto.mceliece.g) cVar;
            return new u(new org.bouncycastle.asn1.x509.b(g.f104519n), new yo.c(gVar.k(), gVar.j(), gVar.g(), gVar.h(), gVar.l(), e.a(gVar.f())));
        } else {
            throw new IOException("key parameters not recognized");
        }
    }

    private static p c(e0 e0Var) throws IOException {
        byte[] encoded = e0Var.getEncoded();
        int h10 = e0Var.k().h();
        int b10 = e0Var.k().b();
        int b11 = (int) k0.b(encoded, 0, 4);
        if (k0.n(b10, (long) b11)) {
            byte[] i10 = k0.i(encoded, 4, h10);
            int i11 = 4 + h10;
            byte[] i12 = k0.i(encoded, i11, h10);
            int i13 = i11 + h10;
            byte[] i14 = k0.i(encoded, i13, h10);
            int i15 = i13 + h10;
            byte[] i16 = k0.i(encoded, i15, h10);
            int i17 = i15 + h10;
            byte[] i18 = k0.i(encoded, i17, encoded.length - i17);
            try {
                BDS bds = (BDS) k0.g(i18, BDS.class);
                return bds.getMaxIndex() != (1 << b10) - 1 ? new p(b11, i10, i12, i14, i16, i18, bds.getMaxIndex()) : new p(b11, i10, i12, i14, i16, i18);
            } catch (ClassNotFoundException e10) {
                throw new IOException("cannot parse BDS: " + e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("index out of bounds");
        }
    }

    private static n d(x xVar) throws IOException {
        byte[] encoded = xVar.getEncoded();
        int g10 = xVar.k().g();
        int a10 = xVar.k().a();
        int i10 = (a10 + 7) / 8;
        long b10 = (long) ((int) k0.b(encoded, 0, i10));
        if (k0.n(a10, b10)) {
            int i11 = i10 + 0;
            byte[] i12 = k0.i(encoded, i11, g10);
            int i13 = i11 + g10;
            byte[] i14 = k0.i(encoded, i13, g10);
            int i15 = i13 + g10;
            byte[] i16 = k0.i(encoded, i15, g10);
            int i17 = i15 + g10;
            byte[] i18 = k0.i(encoded, i17, g10);
            int i19 = i17 + g10;
            byte[] i20 = k0.i(encoded, i19, encoded.length - i19);
            try {
                BDSStateMap bDSStateMap = (BDSStateMap) k0.g(i20, BDSStateMap.class);
                return bDSStateMap.getMaxIndex() != (1 << a10) - 1 ? new n(b10, i12, i14, i16, i18, i20, bDSStateMap.getMaxIndex()) : new n(b10, i12, i14, i16, i18, i20);
            } catch (ClassNotFoundException e10) {
                throw new IOException("cannot parse BDSStateMap: " + e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("index out of bounds");
        }
    }
}
