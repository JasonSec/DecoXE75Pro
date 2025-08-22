package org.bouncycastle.cms.bc;

import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.y0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.bc.u;
import org.bouncycastle.operator.h0;

public abstract class e implements y0 {

    /* renamed from: c  reason: collision with root package name */
    private h0 f21780c;

    public e(u uVar) {
        this.f21780c = uVar;
    }

    /* access modifiers changed from: protected */
    public k g(b bVar, b bVar2, byte[] bArr) throws CMSException {
        try {
            return o.a(this.f21780c.b(bVar2, bArr));
        } catch (OperatorException e10) {
            throw new CMSException("exception unwrapping key: " + e10.getMessage(), e10);
        }
    }
}
