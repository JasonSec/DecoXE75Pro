package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.a1;
import org.bouncycastle.crypto.params.b1;
import org.bouncycastle.crypto.params.c1;
import org.bouncycastle.crypto.params.d1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class o implements p {

    /* renamed from: g  reason: collision with root package name */
    a1 f67595g;

    /* renamed from: h  reason: collision with root package name */
    SecureRandom f67596h;

    public void a(boolean z10, k kVar) {
        a1 a1Var;
        if (!z10) {
            a1Var = (d1) kVar;
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f67596h = w1Var.b();
            this.f67595g = (c1) w1Var.a();
            return;
        } else {
            this.f67596h = n.f();
            a1Var = (c1) kVar;
        }
        this.f67595g = a1Var;
    }

    public BigInteger[] b(byte[] bArr) {
        BigInteger f10;
        BigInteger bigInteger = new BigInteger(1, a.L0(bArr));
        b1 f11 = this.f67595g.f();
        do {
            f10 = b.f(f11.c().bitLength(), this.f67596h);
        } while (f10.compareTo(f11.c()) >= 0);
        BigInteger mod = f11.a().modPow(f10, f11.b()).mod(f11.c());
        return new BigInteger[]{mod, f10.multiply(bigInteger).add(((c1) this.f67595g).g().multiply(mod)).mod(f11.c())};
    }

    public boolean c(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = new BigInteger(1, a.L0(bArr));
        b1 f10 = this.f67595g.f();
        BigInteger valueOf = BigInteger.valueOf(0);
        if (valueOf.compareTo(bigInteger) >= 0 || f10.c().compareTo(bigInteger) <= 0 || valueOf.compareTo(bigInteger2) >= 0 || f10.c().compareTo(bigInteger2) <= 0) {
            return false;
        }
        BigInteger modPow = bigInteger3.modPow(f10.c().subtract(new BigInteger("2")), f10.c());
        return f10.a().modPow(bigInteger2.multiply(modPow).mod(f10.c()), f10.b()).multiply(((d1) this.f67595g).g().modPow(f10.c().subtract(bigInteger).multiply(modPow).mod(f10.c()), f10.b())).mod(f10.b()).mod(f10.c()).equals(bigInteger);
    }

    public BigInteger getOrder() {
        return this.f67595g.f().c();
    }
}
