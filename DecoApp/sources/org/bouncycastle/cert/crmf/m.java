package org.bouncycastle.cert.crmf;

import gn.q;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.cmp.r;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.operator.y;
import org.bouncycastle.util.a;

class m {

    /* renamed from: a  reason: collision with root package name */
    private final k f97911a;

    public m(k kVar) {
        this.f97911a = kVar;
    }

    public boolean a(q qVar, char[] cArr, c1 c1Var) throws CRMFException {
        this.f97911a.f(r.J(qVar.J().Q()));
        y b10 = this.f97911a.b(cArr);
        OutputStream outputStream = b10.getOutputStream();
        try {
            outputStream.write(c1Var.G(j.f96487a));
            outputStream.close();
            return a.I(b10.getMac(), qVar.Q().Z());
        } catch (IOException e10) {
            throw new CRMFException("exception encoding mac input: " + e10.getMessage(), e10);
        }
    }
}
