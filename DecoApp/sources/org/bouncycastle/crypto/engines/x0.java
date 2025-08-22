package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;
import org.bouncycastle.crypto.params.w1;

public class x0 implements b {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f50253d = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private z0 f50254a = new z0();

    /* renamed from: b  reason: collision with root package name */
    private e2 f50255b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f50256c;

    public void a(boolean z10, k kVar) {
        SecureRandom secureRandom;
        this.f50254a.e(z10, kVar);
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            e2 e2Var = (e2) w1Var.a();
            this.f50255b = e2Var;
            if (e2Var instanceof f2) {
                secureRandom = w1Var.b();
            }
            this.f50256c = null;
            return;
        }
        e2 e2Var2 = (e2) kVar;
        this.f50255b = e2Var2;
        if (e2Var2 instanceof f2) {
            secureRandom = n.f();
        }
        this.f50256c = null;
        return;
        this.f50256c = secureRandom;
    }

    public int b() {
        return this.f50254a.d();
    }

    public int c() {
        return this.f50254a.c();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r5 = (org.bouncycastle.crypto.params.f2) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] d(byte[] r4, int r5, int r6) {
        /*
            r3 = this;
            org.bouncycastle.crypto.params.e2 r0 = r3.f50255b
            if (r0 == 0) goto L_0x0066
            org.bouncycastle.crypto.engines.z0 r0 = r3.f50254a
            java.math.BigInteger r4 = r0.a(r4, r5, r6)
            org.bouncycastle.crypto.params.e2 r5 = r3.f50255b
            boolean r6 = r5 instanceof org.bouncycastle.crypto.params.f2
            if (r6 == 0) goto L_0x0059
            org.bouncycastle.crypto.params.f2 r5 = (org.bouncycastle.crypto.params.f2) r5
            java.math.BigInteger r6 = r5.l()
            if (r6 == 0) goto L_0x0059
            java.math.BigInteger r5 = r5.g()
            java.math.BigInteger r0 = f50253d
            java.math.BigInteger r1 = r5.subtract(r0)
            java.security.SecureRandom r2 = r3.f50256c
            java.math.BigInteger r0 = org.bouncycastle.util.b.g(r0, r1, r2)
            java.math.BigInteger r1 = r0.modPow(r6, r5)
            java.math.BigInteger r1 = r1.multiply(r4)
            java.math.BigInteger r1 = r1.mod(r5)
            org.bouncycastle.crypto.engines.z0 r2 = r3.f50254a
            java.math.BigInteger r1 = r2.f(r1)
            java.math.BigInteger r0 = org.bouncycastle.util.b.n(r5, r0)
            java.math.BigInteger r0 = r1.multiply(r0)
            java.math.BigInteger r0 = r0.mod(r5)
            java.math.BigInteger r5 = r0.modPow(r6, r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0051
            goto L_0x005f
        L_0x0051:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "RSA engine faulty decryption/signing detected"
            r4.<init>(r5)
            throw r4
        L_0x0059:
            org.bouncycastle.crypto.engines.z0 r5 = r3.f50254a
            java.math.BigInteger r0 = r5.f(r4)
        L_0x005f:
            org.bouncycastle.crypto.engines.z0 r4 = r3.f50254a
            byte[] r4 = r4.b(r0)
            return r4
        L_0x0066:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "RSA engine not initialised"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.engines.x0.d(byte[], int, int):byte[]");
    }
}
