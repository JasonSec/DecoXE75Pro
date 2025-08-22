package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class g implements p {

    /* renamed from: g  reason: collision with root package name */
    j0 f67564g;

    /* renamed from: h  reason: collision with root package name */
    SecureRandom f67565h;

    public void a(boolean z10, k kVar) {
        j0 j0Var;
        if (!z10) {
            j0Var = (m0) kVar;
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f67565h = w1Var.b();
            this.f67564g = (l0) w1Var.a();
            return;
        } else {
            this.f67565h = n.f();
            j0Var = (l0) kVar;
        }
        this.f67564g = j0Var;
    }

    public BigInteger[] b(byte[] bArr) {
        BigInteger bigInteger = new BigInteger(1, a.L0(bArr));
        g0 f10 = this.f67564g.f();
        BigInteger e10 = f10.e();
        BigInteger g10 = ((l0) this.f67564g).g();
        h d10 = d();
        while (true) {
            BigInteger f11 = b.f(e10.bitLength(), this.f67565h);
            BigInteger bigInteger2 = d.f100194a;
            if (!f11.equals(bigInteger2)) {
                BigInteger mod = d10.a(f10.b(), f11).B().f().v().mod(e10);
                if (!mod.equals(bigInteger2)) {
                    BigInteger mod2 = f11.multiply(bigInteger).add(g10.multiply(mod)).mod(e10);
                    if (!mod2.equals(bigInteger2)) {
                        return new BigInteger[]{mod, mod2};
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public boolean c(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = new BigInteger(1, a.L0(bArr));
        BigInteger e10 = this.f67564g.f().e();
        BigInteger bigInteger4 = d.f100195b;
        if (bigInteger.compareTo(bigInteger4) < 0 || bigInteger.compareTo(e10) >= 0 || bigInteger2.compareTo(bigInteger4) < 0 || bigInteger2.compareTo(e10) >= 0) {
            return false;
        }
        BigInteger o10 = b.o(e10, bigInteger3);
        i B = c.v(this.f67564g.f().b(), bigInteger2.multiply(o10).mod(e10), ((m0) this.f67564g).g(), e10.subtract(bigInteger).multiply(o10).mod(e10)).B();
        if (B.v()) {
            return false;
        }
        return B.f().v().mod(e10).equals(bigInteger);
    }

    /* access modifiers changed from: protected */
    public h d() {
        return new org.bouncycastle.math.ec.k();
    }

    public BigInteger getOrder() {
        return this.f67564g.f().e();
    }
}
