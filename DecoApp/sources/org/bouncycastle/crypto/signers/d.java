package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.a0;
import org.bouncycastle.crypto.params.b0;
import org.bouncycastle.crypto.params.x;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.util.b;

public class d implements p {

    /* renamed from: g  reason: collision with root package name */
    private final c f67555g;

    /* renamed from: h  reason: collision with root package name */
    private x f67556h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f67557i;

    public d() {
        this.f67555g = new x();
    }

    public d(c cVar) {
        this.f67555g = cVar;
    }

    private BigInteger d(BigInteger bigInteger, byte[] bArr) {
        if (bigInteger.bitLength() >= bArr.length * 8) {
            return new BigInteger(1, bArr);
        }
        int bitLength = bigInteger.bitLength() / 8;
        byte[] bArr2 = new byte[bitLength];
        System.arraycopy(bArr, 0, bArr2, 0, bitLength);
        return new BigInteger(1, bArr2);
    }

    private BigInteger e(BigInteger bigInteger, SecureRandom secureRandom) {
        return b.f(7, n.g(secureRandom)).add(BigInteger.valueOf(128)).multiply(bigInteger);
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
            org.bouncycastle.crypto.params.a0 r0 = (org.bouncycastle.crypto.params.a0) r0
            r1.f67556h = r0
            java.security.SecureRandom r3 = r3.b()
            goto L_0x001d
        L_0x0015:
            org.bouncycastle.crypto.params.a0 r3 = (org.bouncycastle.crypto.params.a0) r3
            goto L_0x001a
        L_0x0018:
            org.bouncycastle.crypto.params.b0 r3 = (org.bouncycastle.crypto.params.b0) r3
        L_0x001a:
            r1.f67556h = r3
            r3 = 0
        L_0x001d:
            if (r2 == 0) goto L_0x0029
            org.bouncycastle.crypto.signers.c r2 = r1.f67555g
            boolean r2 = r2.c()
            if (r2 != 0) goto L_0x0029
            r2 = 1
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            java.security.SecureRandom r2 = r1.f(r2, r3)
            r1.f67557i = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.d.a(boolean, org.bouncycastle.crypto.k):void");
    }

    public BigInteger[] b(byte[] bArr) {
        z f10 = this.f67556h.f();
        BigInteger c10 = f10.c();
        BigInteger d10 = d(c10, bArr);
        BigInteger g10 = ((a0) this.f67556h).g();
        if (this.f67555g.c()) {
            this.f67555g.d(c10, g10, bArr);
        } else {
            this.f67555g.a(c10, this.f67557i);
        }
        BigInteger b10 = this.f67555g.b();
        BigInteger mod = f10.a().modPow(b10.add(e(c10, this.f67557i)), f10.b()).mod(c10);
        return new BigInteger[]{mod, b.n(c10, b10).multiply(d10.add(g10.multiply(mod))).mod(c10)};
    }

    public boolean c(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        z f10 = this.f67556h.f();
        BigInteger c10 = f10.c();
        BigInteger d10 = d(c10, bArr);
        BigInteger valueOf = BigInteger.valueOf(0);
        if (valueOf.compareTo(bigInteger) >= 0 || c10.compareTo(bigInteger) <= 0 || valueOf.compareTo(bigInteger2) >= 0 || c10.compareTo(bigInteger2) <= 0) {
            return false;
        }
        BigInteger o10 = b.o(c10, bigInteger2);
        BigInteger mod = d10.multiply(o10).mod(c10);
        BigInteger mod2 = bigInteger.multiply(o10).mod(c10);
        BigInteger b10 = f10.b();
        return f10.a().modPow(mod, b10).multiply(((b0) this.f67556h).g().modPow(mod2, b10)).mod(b10).mod(c10).equals(bigInteger);
    }

    /* access modifiers changed from: protected */
    public SecureRandom f(boolean z10, SecureRandom secureRandom) {
        if (z10) {
            return n.g(secureRandom);
        }
        return null;
    }

    public BigInteger getOrder() {
        return this.f67556h.f().c();
    }
}
