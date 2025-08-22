package org.bouncycastle.operator.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.i0;
import org.bouncycastle.operator.q;

public class v extends i0 {

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f101050b;

    /* renamed from: c  reason: collision with root package name */
    private l0 f101051c;

    /* renamed from: d  reason: collision with root package name */
    private n1 f101052d;

    public v(b bVar, l0 l0Var, n1 n1Var) {
        super(bVar);
        this.f101051c = l0Var;
        this.f101052d = n1Var;
    }

    public byte[] b(q qVar) throws OperatorException {
        byte[] a10 = x.a(qVar);
        SecureRandom secureRandom = this.f101050b;
        if (secureRandom == null) {
            this.f101051c.a(true, this.f101052d);
        } else {
            this.f101051c.a(true, new w1(this.f101052d, secureRandom));
        }
        return this.f101051c.c(a10, 0, a10.length);
    }

    public v c(SecureRandom secureRandom) {
        this.f101050b = secureRandom;
        return this;
    }
}
