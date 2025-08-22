package org.bouncycastle.tsp.cms;

import dp.c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.v;
import org.bouncycastle.asn1.cms.x0;
import org.bouncycastle.asn1.cms.y0;
import org.bouncycastle.asn1.cms.z0;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.tsp.h;

public class b extends d {
    public a f(h hVar) throws CMSException {
        return g(hVar, (InputStream) null);
    }

    public a g(h hVar, InputStream inputStream) throws CMSException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (inputStream != null) {
            try {
                c.b(inputStream, byteArrayOutputStream);
            } catch (IOException e10) {
                throw new CMSException("exception encapsulating content: " + e10.getMessage(), e10);
            }
        }
        c2 c2Var = null;
        e1 e1Var = byteArrayOutputStream.size() != 0 ? new e1(byteArrayOutputStream.toByteArray()) : null;
        x0 x0Var = new x0(hVar.l().q());
        if (this.f102302b != null) {
            c2Var = new c2(this.f102302b.toString());
        }
        return new a(new n(k.C4, new z0(c2Var, this.f102301a, e1Var, new v(new y0(x0Var)))));
    }

    public a h(h hVar, byte[] bArr) throws CMSException {
        return g(hVar, new ByteArrayInputStream(bArr));
    }
}
