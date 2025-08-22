package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.q;
import org.bouncycastle.asn1.cms.s;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.operator.d0;

public class u extends v {
    private t b(r0 r0Var, d0 d0Var) throws CMSException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            OutputStream b10 = d0Var.b(byteArrayOutputStream);
            r0Var.b(b10);
            b10.close();
            q qVar = new q(r0Var.getContentType(), d0Var.a(), new e1(byteArrayOutputStream.toByteArray()));
            d dVar = this.f22199a;
            return new t(new n(k.f95926y4, new s(qVar, dVar != null ? new l1(dVar.a(Collections.EMPTY_MAP).h()) : null)));
        } catch (IOException unused) {
            throw new CMSException("");
        }
    }

    public t c(r0 r0Var, d0 d0Var) throws CMSException {
        return b(r0Var, d0Var);
    }
}
