package org.bouncycastle.cert.crmf;

import gn.q;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.operator.y;

class l {

    /* renamed from: a  reason: collision with root package name */
    private k f97910a;

    public l(k kVar) {
        this.f97910a = kVar;
    }

    public q a(char[] cArr, c1 c1Var) throws CRMFException {
        y b10 = this.f97910a.b(cArr);
        OutputStream outputStream = b10.getOutputStream();
        try {
            outputStream.write(c1Var.G(j.f96487a));
            outputStream.close();
            return new q(b10.a(), new u1(b10.getMac()));
        } catch (IOException e10) {
            throw new CRMFException("exception encoding mac input: " + e10.getMessage(), e10);
        }
    }
}
