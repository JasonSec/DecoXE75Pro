package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.ec.k;
import org.bouncycastle.util.b;

public class f implements d, p {

    /* renamed from: g  reason: collision with root package name */
    private final c f67561g;

    /* renamed from: h  reason: collision with root package name */
    private j0 f67562h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f67563i;

    public f() {
        this.f67561g = new x();
    }

    public f(c cVar) {
        this.f67561g = cVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r2, org.bouncycastle.crypto.k r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x0018
            boolean r0 = r3 instanceof org.bouncycastle.crypto.params.w1
            if (r0 == 0) goto L_0x0015
            org.bouncycastle.crypto.params.w1 r3 = (org.bouncycastle.crypto.params.w1) r3
            org.bouncycastle.crypto.k r0 = r3.a()
            org.bouncycastle.crypto.params.l0 r0 = (org.bouncycastle.crypto.params.l0) r0
            r1.f67562h = r0
            java.security.SecureRandom r3 = r3.b()
            goto L_0x001d
        L_0x0015:
            org.bouncycastle.crypto.params.l0 r3 = (org.bouncycastle.crypto.params.l0) r3
            goto L_0x001a
        L_0x0018:
            org.bouncycastle.crypto.params.m0 r3 = (org.bouncycastle.crypto.params.m0) r3
        L_0x001a:
            r1.f67562h = r3
            r3 = 0
        L_0x001d:
            if (r2 == 0) goto L_0x0029
            org.bouncycastle.crypto.signers.c r2 = r1.f67561g
            boolean r2 = r2.c()
            if (r2 != 0) goto L_0x0029
            r2 = 1
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            java.security.SecureRandom r2 = r1.g(r2, r3)
            r1.f67563i = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.f.a(boolean, org.bouncycastle.crypto.k):void");
    }

    public BigInteger[] b(byte[] bArr) {
        g0 f10 = this.f67562h.f();
        BigInteger e10 = f10.e();
        BigInteger d10 = d(e10, bArr);
        BigInteger g10 = ((l0) this.f67562h).g();
        if (this.f67561g.c()) {
            this.f67561g.d(e10, g10, bArr);
        } else {
            this.f67561g.a(e10, this.f67563i);
        }
        h e11 = e();
        while (true) {
            BigInteger b10 = this.f67561g.b();
            BigInteger mod = e11.a(f10.b(), b10).B().f().v().mod(e10);
            BigInteger bigInteger = d.f100194a;
            if (!mod.equals(bigInteger)) {
                BigInteger mod2 = b.n(e10, b10).multiply(d10.add(g10.multiply(mod))).mod(e10);
                if (!mod2.equals(bigInteger)) {
                    return new BigInteger[]{mod, mod2};
                }
            }
        }
    }

    public boolean c(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger r10;
        org.bouncycastle.math.ec.f f10;
        g0 f11 = this.f67562h.f();
        BigInteger e10 = f11.e();
        BigInteger d10 = d(e10, bArr);
        BigInteger bigInteger3 = d.f100195b;
        if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(e10) >= 0 || bigInteger2.compareTo(bigInteger3) < 0 || bigInteger2.compareTo(e10) >= 0) {
            return false;
        }
        BigInteger o10 = b.o(e10, bigInteger2);
        i v10 = c.v(f11.b(), d10.multiply(o10).mod(e10), ((m0) this.f67562h).g(), bigInteger.multiply(o10).mod(e10));
        if (v10.v()) {
            return false;
        }
        e i10 = v10.i();
        if (i10 == null || (r10 = i10.r()) == null || r10.compareTo(d.f100199f) > 0 || (f10 = f(i10.s(), v10)) == null || f10.j()) {
            return v10.B().f().v().mod(e10).equals(bigInteger);
        }
        org.bouncycastle.math.ec.f q10 = v10.q();
        while (i10.B(bigInteger)) {
            if (i10.n(bigInteger).k(f10).equals(q10)) {
                return true;
            }
            bigInteger = bigInteger.add(e10);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public BigInteger d(BigInteger bigInteger, byte[] bArr) {
        int bitLength = bigInteger.bitLength();
        int length = bArr.length * 8;
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        return bitLength < length ? bigInteger2.shiftRight(length - bitLength) : bigInteger2;
    }

    /* access modifiers changed from: protected */
    public h e() {
        return new k();
    }

    /* access modifiers changed from: protected */
    public org.bouncycastle.math.ec.f f(int i10, i iVar) {
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3 || i10 == 4) {
                return iVar.s(0).p();
            }
            if (!(i10 == 6 || i10 == 7)) {
                return null;
            }
        }
        return iVar.s(0);
    }

    /* access modifiers changed from: protected */
    public SecureRandom g(boolean z10, SecureRandom secureRandom) {
        if (z10) {
            return n.g(secureRandom);
        }
        return null;
    }

    public BigInteger getOrder() {
        return this.f67562h.f().e();
    }
}
