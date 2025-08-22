package org.bouncycastle.operator.bc;

import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.signers.a;
import org.bouncycastle.crypto.signers.f;
import org.bouncycastle.operator.OperatorCreationException;

public class m extends f {
    public m(b bVar, b bVar2) {
        super(bVar, bVar2);
    }

    /* access modifiers changed from: protected */
    public e0 c(b bVar, b bVar2) throws OperatorCreationException {
        return new a(new f(), this.f101020d.a(bVar2));
    }
}
