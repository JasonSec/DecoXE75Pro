package org.bouncycastle.operator.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.d;
import org.bouncycastle.operator.q;

public abstract class e extends d {

    /* renamed from: b  reason: collision with root package name */
    private c f101015b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f101016c;

    public e(b bVar, c cVar) {
        super(bVar);
        this.f101015b = cVar;
    }

    public byte[] b(q qVar) throws OperatorException {
        org.bouncycastle.crypto.b c10 = c(a().J());
        k kVar = this.f101015b;
        SecureRandom secureRandom = this.f101016c;
        if (secureRandom != null) {
            kVar = new w1(kVar, secureRandom);
        }
        try {
            byte[] a10 = x.a(qVar);
            c10.a(true, kVar);
            return c10.d(a10, 0, a10.length);
        } catch (InvalidCipherTextException e10) {
            throw new OperatorException("unable to encrypt contents key", e10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract org.bouncycastle.crypto.b c(y yVar);

    public e d(SecureRandom secureRandom) {
        this.f101016c = secureRandom;
        return this;
    }
}
