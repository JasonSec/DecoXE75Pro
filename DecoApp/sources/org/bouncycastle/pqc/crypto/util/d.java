package org.bouncycastle.pqc.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.lms.a;
import org.bouncycastle.pqc.crypto.lms.v;
import org.bouncycastle.pqc.crypto.newhope.h;
import org.bouncycastle.pqc.crypto.qtesla.f;
import org.bouncycastle.pqc.crypto.sphincs.j;
import org.bouncycastle.pqc.crypto.xmss.f0;
import org.bouncycastle.pqc.crypto.xmss.y;
import yo.g;
import yo.k;
import yo.l;
import yo.m;
import yo.o;
import yo.q;

public class d {
    private d() {
    }

    public static c1 a(c cVar) throws IOException {
        if (cVar instanceof f) {
            f fVar = (f) cVar;
            return new c1(e.d(fVar.g()), fVar.f());
        } else if (cVar instanceof j) {
            j jVar = (j) cVar;
            return new c1(new b(g.f104523r, new k(e.f(jVar.f()))), jVar.g());
        } else if (cVar instanceof h) {
            return new c1(new b(g.f104527v), ((h) cVar).f());
        } else {
            if (cVar instanceof v) {
                return new c1(new b(s.J6), (org.bouncycastle.asn1.h) new f2(a.i().m(1).c((v) cVar).b()));
            } else if (cVar instanceof org.bouncycastle.pqc.crypto.lms.g) {
                org.bouncycastle.pqc.crypto.lms.g gVar = (org.bouncycastle.pqc.crypto.lms.g) cVar;
                return new c1(new b(s.J6), (org.bouncycastle.asn1.h) new f2(a.i().m(gVar.g()).c(gVar.h()).b()));
            } else if (cVar instanceof f0) {
                f0 f0Var = (f0) cVar;
                byte[] h10 = f0Var.h();
                byte[] i10 = f0Var.i();
                byte[] encoded = f0Var.getEncoded();
                return encoded.length > h10.length + i10.length ? new c1(new b(mn.a.f93015a), (org.bouncycastle.asn1.h) new f2(encoded)) : new c1(new b(g.f104528w, new l(f0Var.g().b(), e.h(f0Var.f()))), (org.bouncycastle.asn1.h) new q(h10, i10));
            } else if (cVar instanceof y) {
                y yVar = (y) cVar;
                byte[] h11 = yVar.h();
                byte[] i11 = yVar.i();
                byte[] encoded2 = yVar.getEncoded();
                return encoded2.length > h11.length + i11.length ? new c1(new b(mn.a.f93016b), (org.bouncycastle.asn1.h) new f2(encoded2)) : new c1(new b(g.F, new m(yVar.g().a(), yVar.g().b(), e.h(yVar.f()))), (org.bouncycastle.asn1.h) new o(yVar.h(), yVar.i()));
            } else if (cVar instanceof org.bouncycastle.pqc.crypto.mceliece.h) {
                org.bouncycastle.pqc.crypto.mceliece.h hVar = (org.bouncycastle.pqc.crypto.mceliece.h) cVar;
                return new c1(new b(g.f104519n), (org.bouncycastle.asn1.h) new yo.d(hVar.i(), hVar.j(), hVar.g(), e.a(hVar.f())));
            } else {
                throw new IOException("key parameters not recognized");
            }
        }
    }
}
