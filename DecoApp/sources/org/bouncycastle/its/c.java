package org.bouncycastle.its;

import java.io.IOException;
import java.io.OutputStream;
import oo.b;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.oer.its.c0;
import org.bouncycastle.oer.its.d2;
import org.bouncycastle.oer.its.e;
import org.bouncycastle.oer.its.e0;
import org.bouncycastle.oer.its.f;
import org.bouncycastle.oer.its.g;
import org.bouncycastle.oer.its.h;
import org.bouncycastle.oer.its.k2;
import org.bouncycastle.oer.its.n0;
import org.bouncycastle.oer.its.t1;
import wo.a;

public class c extends b {

    /* renamed from: f  reason: collision with root package name */
    private final b f16385f;

    public c(b bVar, d2.a aVar) {
        super(aVar);
        this.f16385f = bVar;
    }

    public a h(g gVar, e eVar) {
        return i(gVar, eVar, (ITSPublicEncryptionKey) null);
    }

    public a i(g gVar, e eVar, ITSPublicEncryptionKey iTSPublicEncryptionKey) {
        t1 t1Var;
        c0 c0Var;
        d2.a aVar = new d2.a(this.f16360a);
        aVar.g(gVar);
        if (iTSPublicEncryptionKey != null) {
            aVar.j(iTSPublicEncryptionKey.a());
        }
        aVar.m(k2.J().c(eVar.a()).a());
        d2 a10 = aVar.a();
        k2 n02 = this.f16385f.e() ? a10.n0() : this.f16385f.b().e().b().S().n0();
        OutputStream outputStream = this.f16385f.getOutputStream();
        try {
            outputStream.write(org.bouncycastle.oer.b.a(a10, a.L));
            outputStream.close();
            int K = n02.K();
            if (K == 0) {
                t1Var = oo.a.a(d.H, this.f16385f.getSignature());
            } else if (K == 1) {
                t1Var = oo.a.a(org.bouncycastle.asn1.teletrust.b.f97027u, this.f16385f.getSignature());
            } else if (K == 3) {
                t1Var = oo.a.a(org.bouncycastle.asn1.teletrust.b.f97031y, this.f16385f.getSignature());
            } else {
                throw new IllegalStateException("unknown key type");
            }
            f.a aVar2 = new f.a();
            n0.a J = n0.J();
            y J2 = this.f16385f.c().J();
            if (this.f16385f.e()) {
                if (J2.T(org.bouncycastle.asn1.nist.d.f96586c)) {
                    c0Var = c0.f100594b;
                } else if (J2.T(org.bouncycastle.asn1.nist.d.f96588d)) {
                    c0Var = c0.f100595c;
                } else {
                    throw new IllegalStateException("unknown digest");
                }
                J.c(c0Var);
            } else {
                byte[] d10 = this.f16385f.d();
                e0.d dVar = new e0.d(org.bouncycastle.util.a.W(d10, d10.length - 8, d10.length));
                if (J2.T(org.bouncycastle.asn1.nist.d.f96586c)) {
                    J.f(dVar);
                } else if (J2.T(org.bouncycastle.asn1.nist.d.f96588d)) {
                    J.g(dVar);
                } else {
                    throw new IllegalStateException("unknown digest");
                }
            }
            aVar2.f(this.f16362c);
            aVar2.e(h.f100684e);
            aVar2.b(J.a());
            aVar2.d(a10);
            aVar2.c(t1Var);
            e.a aVar3 = new e.a();
            aVar3.b(aVar2.a());
            return new a(aVar3.a());
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot produce certificate signature");
        }
    }
}
