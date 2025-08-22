package org.bouncycastle.operator.bc;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.c;
import org.bouncycastle.operator.q;

public abstract class d extends c {

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.crypto.params.c f101014b;

    public d(b bVar, org.bouncycastle.crypto.params.c cVar) {
        super(bVar);
        this.f101014b = cVar;
    }

    public q b(b bVar, byte[] bArr) throws OperatorException {
        org.bouncycastle.crypto.b c10 = c(a().J());
        c10.a(false, this.f101014b);
        try {
            byte[] d10 = c10.d(bArr, 0, bArr.length);
            return bVar.J().T(s.B5) ? new q(bVar, d10) : new q(bVar, d10);
        } catch (InvalidCipherTextException e10) {
            throw new OperatorException("unable to recover secret key: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract org.bouncycastle.crypto.b c(y yVar);
}
