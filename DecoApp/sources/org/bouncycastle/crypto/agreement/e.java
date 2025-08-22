package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.i;

public class e implements org.bouncycastle.crypto.e {

    /* renamed from: a  reason: collision with root package name */
    private l0 f34062a;

    public void a(k kVar) {
        this.f34062a = (l0) kVar;
    }

    public int b() {
        return (this.f34062a.f().a().v() + 7) / 8;
    }

    public BigInteger c(k kVar) {
        m0 m0Var = (m0) kVar;
        g0 f10 = this.f34062a.f();
        if (f10.equals(m0Var.f())) {
            BigInteger g10 = this.f34062a.g();
            i a10 = c.a(f10.a(), m0Var.g());
            if (!a10.v()) {
                BigInteger c10 = f10.c();
                if (!c10.equals(d.f100195b)) {
                    g10 = f10.d().multiply(g10).mod(f10.e());
                    a10 = c.s(a10, c10);
                }
                i B = a10.z(g10).B();
                if (!B.v()) {
                    return B.f().v();
                }
                throw new IllegalStateException("Infinity is not a valid agreement value for ECDH");
            }
            throw new IllegalStateException("Infinity is not a valid public key for ECDH");
        }
        throw new IllegalStateException("ECDH public key has wrong domain parameters");
    }
}
