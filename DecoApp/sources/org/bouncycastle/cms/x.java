package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.t;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.b0;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.q;

public class x extends a0 {
    private w d(r0 r0Var, d0 d0Var) throws CMSException {
        i iVar = new i();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            OutputStream b10 = d0Var.b(byteArrayOutputStream);
            r0Var.b(b10);
            b10.close();
            if (d0Var instanceof b0) {
                byte[] d10 = ((b0) d0Var).d();
                byteArrayOutputStream.write(d10, 0, d10.length);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            b a10 = d0Var.a();
            e1 e1Var = new e1(byteArray);
            q key = d0Var.getKey();
            for (w1 a11 : this.f21729a) {
                iVar.a(a11.a(key));
            }
            org.bouncycastle.asn1.cms.q qVar = new org.bouncycastle.asn1.cms.q(r0Var.getContentType(), a10, e1Var);
            d dVar = this.f21730b;
            return new w(new n(k.f95923v4, new t(this.f21731c, (h0) new l2(iVar), qVar, (h0) dVar != null ? new l1(dVar.a(Collections.EMPTY_MAP).h()) : null)));
        } catch (IOException unused) {
            throw new CMSException("");
        }
    }

    public w e(r0 r0Var, d0 d0Var) throws CMSException {
        return d(r0Var, d0Var);
    }
}
