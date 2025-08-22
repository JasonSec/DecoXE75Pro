package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.i0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.i;

public class g implements i0 {

    /* renamed from: a  reason: collision with root package name */
    l0 f34064a;

    private i e(m0 m0Var) {
        g0 f10 = this.f34064a.f();
        if (f10.equals(m0Var.f())) {
            BigInteger mod = f10.c().multiply(this.f34064a.g()).mod(f10.e());
            i a10 = c.a(f10.a(), m0Var.g());
            if (!a10.v()) {
                i B = a10.z(mod).B();
                if (!B.v()) {
                    return B;
                }
                throw new IllegalStateException("Infinity is not a valid agreement value for ECDHC");
            }
            throw new IllegalStateException("Infinity is not a valid public key for ECDHC");
        }
        throw new IllegalStateException("ECDHC public key has wrong domain parameters");
    }

    public void a(k kVar) {
        this.f34064a = (l0) kVar;
    }

    public int b() {
        return (this.f34064a.f().a().v() + 7) / 8;
    }

    public BigInteger c(k kVar) {
        return e((m0) kVar).f().v();
    }

    public org.bouncycastle.crypto.params.c d(k kVar) {
        return new m0(e((m0) kVar), this.f34064a.f());
    }
}
