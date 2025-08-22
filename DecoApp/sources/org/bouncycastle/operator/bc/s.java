package org.bouncycastle.operator.bc;

import java.io.IOException;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.signers.w;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.n;

public class s extends g {

    /* renamed from: b  reason: collision with root package name */
    private n f101045b;

    public s(n nVar) {
        this.f101045b = nVar;
    }

    /* access modifiers changed from: protected */
    public e0 e(b bVar) throws OperatorCreationException {
        return new w(this.f101024a.a(this.f101045b.c(bVar)));
    }

    /* access modifiers changed from: protected */
    public c f(c1 c1Var) throws IOException {
        return org.bouncycastle.crypto.util.n.c(c1Var);
    }
}
