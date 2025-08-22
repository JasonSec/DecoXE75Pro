package org.bouncycastle.operator.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.q;

public class u extends h0 {

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f101047b;

    /* renamed from: c  reason: collision with root package name */
    private l0 f101048c;

    /* renamed from: d  reason: collision with root package name */
    private n1 f101049d;

    public u(b bVar, l0 l0Var, n1 n1Var) {
        super(bVar);
        this.f101048c = l0Var;
        this.f101049d = n1Var;
    }

    public q b(b bVar, byte[] bArr) throws OperatorException {
        this.f101048c.a(false, this.f101049d);
        try {
            return new q(bVar, this.f101048c.d(bArr, 0, bArr.length));
        } catch (InvalidCipherTextException e10) {
            throw new OperatorException("unable to unwrap key: " + e10.getMessage(), e10);
        }
    }

    public u c(SecureRandom secureRandom) {
        this.f101047b = secureRandom;
        return this;
    }
}
