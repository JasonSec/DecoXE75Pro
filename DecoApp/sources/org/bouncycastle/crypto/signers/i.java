package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.i0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.util.b;

public class i implements p {

    /* renamed from: g  reason: collision with root package name */
    private boolean f67568g;

    /* renamed from: h  reason: collision with root package name */
    private j0 f67569h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f67570i;

    private BigInteger d(m0 m0Var, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger e10 = m0Var.f().e();
        if (bigInteger.compareTo(d.f100195b) < 0 || bigInteger.compareTo(e10) >= 0 || bigInteger2.compareTo(d.f100194a) < 0 || bigInteger2.compareTo(e10) >= 0) {
            return null;
        }
        org.bouncycastle.math.ec.i B = c.v(m0Var.f().b(), bigInteger2, m0Var.g(), bigInteger).B();
        if (B.v()) {
            return null;
        }
        return bigInteger.subtract(B.f().v()).mod(e10);
    }

    public void a(boolean z10, k kVar) {
        j0 j0Var;
        this.f67568g = z10;
        if (!z10) {
            j0Var = (m0) kVar;
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f67570i = w1Var.b();
            this.f67569h = (l0) w1Var.a();
            return;
        } else {
            this.f67570i = n.f();
            j0Var = (l0) kVar;
        }
        this.f67569h = j0Var;
    }

    public BigInteger[] b(byte[] bArr) {
        org.bouncycastle.crypto.c b10;
        BigInteger mod;
        if (this.f67568g) {
            BigInteger order = getOrder();
            BigInteger bigInteger = new BigInteger(1, bArr);
            l0 l0Var = (l0) this.f67569h;
            if (bigInteger.compareTo(order) < 0) {
                do {
                    org.bouncycastle.crypto.generators.p pVar = new org.bouncycastle.crypto.generators.p();
                    pVar.a(new i0(l0Var.f(), this.f67570i));
                    b10 = pVar.b();
                    mod = ((m0) b10.b()).g().f().v().add(bigInteger).mod(order);
                } while (mod.equals(d.f100194a));
                return new BigInteger[]{mod, ((l0) b10.a()).g().subtract(mod.multiply(l0Var.g())).mod(order)};
            }
            throw new DataLengthException("input too large for ECNR key");
        }
        throw new IllegalStateException("not initialised for signing");
    }

    public boolean c(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        if (!this.f67568g) {
            m0 m0Var = (m0) this.f67569h;
            BigInteger e10 = m0Var.f().e();
            int bitLength = e10.bitLength();
            BigInteger bigInteger3 = new BigInteger(1, bArr);
            if (bigInteger3.bitLength() <= bitLength) {
                BigInteger d10 = d(m0Var, bigInteger, bigInteger2);
                return d10 != null && d10.equals(bigInteger3.mod(e10));
            }
            throw new DataLengthException("input too large for ECNR key.");
        }
        throw new IllegalStateException("not initialised for verifying");
    }

    public byte[] e(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!this.f67568g) {
            BigInteger d10 = d((m0) this.f67569h, bigInteger, bigInteger2);
            if (d10 != null) {
                return b.c(d10);
            }
            return null;
        }
        throw new IllegalStateException("not initialised for verifying/recovery");
    }

    public BigInteger getOrder() {
        return this.f67569h.f().e();
    }
}
