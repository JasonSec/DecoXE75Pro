package org.bouncycastle.operator.bc;

import java.io.IOException;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.signers.a;
import org.bouncycastle.crypto.signers.f;
import org.bouncycastle.operator.OperatorCreationException;

public class n extends g {

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.operator.n f101043b;

    public n(org.bouncycastle.operator.n nVar) {
        this.f101043b = nVar;
    }

    /* access modifiers changed from: protected */
    public e0 e(b bVar) throws OperatorCreationException {
        return new a(new f(), this.f101024a.a(this.f101043b.c(bVar)));
    }

    /* access modifiers changed from: protected */
    public c f(c1 c1Var) throws IOException {
        return org.bouncycastle.crypto.util.n.c(c1Var);
    }
}
