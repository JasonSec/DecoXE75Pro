package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.i;

public class f implements e {

    /* renamed from: a  reason: collision with root package name */
    l0 f34063a;

    public void a(k kVar) {
        this.f34063a = (l0) kVar;
    }

    public int b() {
        return (this.f34063a.f().a().v() + 7) / 8;
    }

    public BigInteger c(k kVar) {
        m0 m0Var = (m0) kVar;
        g0 f10 = this.f34063a.f();
        if (f10.equals(m0Var.f())) {
            BigInteger mod = f10.c().multiply(this.f34063a.g()).mod(f10.e());
            i a10 = c.a(f10.a(), m0Var.g());
            if (!a10.v()) {
                i B = a10.z(mod).B();
                if (!B.v()) {
                    return B.f().v();
                }
                throw new IllegalStateException("Infinity is not a valid agreement value for ECDHC");
            }
            throw new IllegalStateException("Infinity is not a valid public key for ECDHC");
        }
        throw new IllegalStateException("ECDHC public key has wrong domain parameters");
    }
}
