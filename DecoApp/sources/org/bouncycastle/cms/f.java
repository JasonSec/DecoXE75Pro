package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import org.bouncycastle.asn1.b3;
import org.bouncycastle.asn1.cms.d;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.b0;
import org.bouncycastle.operator.q;

public class f extends g {
    private e f(r0 r0Var, b0 b0Var) throws CMSException {
        l2 l2Var;
        i iVar = new i();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            OutputStream b10 = b0Var.b(byteArrayOutputStream);
            r0Var.b(b10);
            d dVar = this.f21890z;
            b3 b3Var = null;
            if (dVar != null) {
                l2Var = new l2(dVar.a(Collections.EMPTY_MAP).h());
                b0Var.c().write(l2Var.G(j.f96487a));
            } else {
                l2Var = null;
            }
            b10.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] d10 = b0Var.d();
            b a10 = b0Var.a();
            e1 e1Var = new e1(byteArray);
            q key = b0Var.getKey();
            for (w1 a11 : this.f21889y) {
                iVar.a(a11.a(key));
            }
            org.bouncycastle.asn1.cms.q qVar = new org.bouncycastle.asn1.cms.q(r0Var.getContentType(), a10, e1Var);
            d dVar2 = this.A;
            if (dVar2 != null) {
                b3Var = new b3(dVar2.a(Collections.EMPTY_MAP).h());
            }
            return new e(new n(k.B4, new d(this.B, new l2(iVar), qVar, l2Var, new f2(d10), b3Var)));
        } catch (IOException e10) {
            throw new CMSException("unable to process authenticated content: " + e10.getMessage(), e10);
        }
    }

    public e g(r0 r0Var, b0 b0Var) throws CMSException {
        return f(r0Var, b0Var);
    }
}
