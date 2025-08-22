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
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class e implements p {

    /* renamed from: i  reason: collision with root package name */
    private static final BigInteger f67558i = BigInteger.valueOf(1);

    /* renamed from: g  reason: collision with root package name */
    private j0 f67559g;

    /* renamed from: h  reason: collision with root package name */
    private SecureRandom f67560h;

    private static BigInteger e(BigInteger bigInteger, f fVar) {
        return h(fVar.v(), bigInteger.bitLength() - 1);
    }

    private static BigInteger f(BigInteger bigInteger, SecureRandom secureRandom) {
        return b.f(bigInteger.bitLength() - 1, secureRandom);
    }

    private static f g(org.bouncycastle.math.ec.e eVar, byte[] bArr) {
        return eVar.n(h(new BigInteger(1, a.L0(bArr)), eVar.v()));
    }

    private static BigInteger h(BigInteger bigInteger, int i10) {
        return bigInteger.bitLength() > i10 ? bigInteger.mod(f67558i.shiftLeft(i10)) : bigInteger;
    }

    public void a(boolean z10, k kVar) {
        j0 j0Var;
        if (z10) {
            if (kVar instanceof w1) {
                w1 w1Var = (w1) kVar;
                this.f67560h = w1Var.b();
                kVar = w1Var.a();
            } else {
                this.f67560h = n.f();
            }
            j0Var = (l0) kVar;
        } else {
            j0Var = (m0) kVar;
        }
        this.f67559g = j0Var;
    }

    public BigInteger[] b(byte[] bArr) {
        g0 f10 = this.f67559g.f();
        org.bouncycastle.math.ec.e a10 = f10.a();
        f g10 = g(a10, bArr);
        if (g10.j()) {
            g10 = a10.n(f67558i);
        }
        BigInteger e10 = f10.e();
        BigInteger g11 = ((l0) this.f67559g).g();
        h d10 = d();
        while (true) {
            BigInteger f11 = f(e10, this.f67560h);
            f f12 = d10.a(f10.b(), f11).B().f();
            if (!f12.j()) {
                BigInteger e11 = e(e10, g10.k(f12));
                if (e11.signum() != 0) {
                    BigInteger mod = e11.multiply(g11).add(f11).mod(e10);
                    if (mod.signum() != 0) {
                        return new BigInteger[]{e11, mod};
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public boolean c(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger.signum() <= 0 || bigInteger2.signum() <= 0) {
            return false;
        }
        g0 f10 = this.f67559g.f();
        BigInteger e10 = f10.e();
        if (bigInteger.compareTo(e10) >= 0 || bigInteger2.compareTo(e10) >= 0) {
            return false;
        }
        org.bouncycastle.math.ec.e a10 = f10.a();
        f g10 = g(a10, bArr);
        if (g10.j()) {
            g10 = a10.n(f67558i);
        }
        i B = c.v(f10.b(), bigInteger2, ((m0) this.f67559g).g(), bigInteger).B();
        return !B.v() && e(e10, g10.k(B.f())).compareTo(bigInteger) == 0;
    }

    /* access modifiers changed from: protected */
    public h d() {
        return new org.bouncycastle.math.ec.k();
    }

    public BigInteger getOrder() {
        return this.f67559g.f().e();
    }
}
