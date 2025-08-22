package org.bouncycastle.cms.bc;

import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.g1;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.bc.p;

public abstract class g implements g1 {

    /* renamed from: c  reason: collision with root package name */
    private c f21781c;

    public g(c cVar) {
        this.f21781c = cVar;
    }

    /* access modifiers changed from: protected */
    public k g(b bVar, b bVar2, byte[] bArr) throws CMSException {
        try {
            return o.a(new p(bVar, this.f21781c).b(bVar2, bArr));
        } catch (OperatorException e10) {
            throw new CMSException("exception unwrapping key: " + e10.getMessage(), e10);
        }
    }
}
