package org.bouncycastle.its;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.oer.its.d1;
import org.bouncycastle.oer.its.d2;
import org.bouncycastle.oer.its.e;
import org.bouncycastle.oer.its.e0;
import org.bouncycastle.oer.its.f;
import org.bouncycastle.oer.its.g;
import org.bouncycastle.oer.its.h;
import org.bouncycastle.oer.its.k2;
import org.bouncycastle.oer.its.n0;
import org.bouncycastle.oer.its.q;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.a;

public class d extends b {

    /* renamed from: f  reason: collision with root package name */
    private final n0 f16386f;

    public d(a aVar, p pVar, d2.a aVar2) {
        super(aVar, aVar2);
        y yVar = org.bouncycastle.asn1.nist.d.f96586c;
        b bVar = new b(yVar);
        y J = bVar.J();
        try {
            o a10 = pVar.a(bVar);
            try {
                OutputStream outputStream = a10.getOutputStream();
                outputStream.write(aVar.getEncoded());
                outputStream.close();
                byte[] c10 = a10.c();
                n0.a J2 = n0.J();
                e0.d dVar = new e0.d(a.W(c10, c10.length - 8, c10.length));
                if (J.T(yVar)) {
                    J2.f(dVar);
                } else if (J.T(org.bouncycastle.asn1.nist.d.f96588d)) {
                    J2.g(dVar);
                } else {
                    throw new IllegalStateException("unknown digest");
                }
                this.f16386f = J2.a();
            } catch (IOException e10) {
                throw new IllegalStateException(e10.getMessage(), e10);
            }
        } catch (OperatorCreationException e11) {
            throw new IllegalStateException(e11.getMessage(), e11);
        }
    }

    public a h(g gVar, BigInteger bigInteger, BigInteger bigInteger2) {
        return i(gVar, bigInteger, bigInteger2, (d1) null);
    }

    public a i(g gVar, BigInteger bigInteger, BigInteger bigInteger2, d1 d1Var) {
        q f10 = q.K().f(bigInteger, bigInteger2);
        d2.a aVar = new d2.a(this.f16360a);
        aVar.g(gVar);
        if (d1Var != null) {
            aVar.j(d1Var);
        }
        aVar.m(k2.J().d(f10).a());
        f.a aVar2 = new f.a();
        aVar2.f(this.f16362c);
        aVar2.e(h.f100685f);
        aVar2.b(this.f16386f);
        aVar2.d(aVar.a());
        e.a aVar3 = new e.a();
        aVar3.b(aVar2.a());
        return new a(aVar3.a());
    }
}
