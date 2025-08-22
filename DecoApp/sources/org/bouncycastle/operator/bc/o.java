package org.bouncycastle.operator.bc;

import java.io.IOException;
import jn.a;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.signers.j;
import org.bouncycastle.crypto.signers.m;
import org.bouncycastle.crypto.util.n;
import org.bouncycastle.operator.OperatorCreationException;

public class o extends g {

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f101044b = new byte[0];

    /* access modifiers changed from: protected */
    public e0 e(b bVar) throws OperatorCreationException {
        return bVar.J().T(a.f92163e) ? new m(f101044b) : new j();
    }

    /* access modifiers changed from: protected */
    public c f(c1 c1Var) throws IOException {
        return n.c(c1Var);
    }
}
