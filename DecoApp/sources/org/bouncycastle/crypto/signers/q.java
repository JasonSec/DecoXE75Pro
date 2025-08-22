package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;

public class q implements c {

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f67600e = BigInteger.valueOf(0);

    /* renamed from: a  reason: collision with root package name */
    private final k f67601a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f67602b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f67603c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f67604d;

    public q(s sVar) {
        k kVar = new k(sVar);
        this.f67601a = kVar;
        this.f67603c = new byte[kVar.c()];
        this.f67602b = new byte[kVar.c()];
    }

    private BigInteger e(byte[] bArr) {
        BigInteger bigInteger = new BigInteger(1, bArr);
        return bArr.length * 8 > this.f67604d.bitLength() ? bigInteger.shiftRight((bArr.length * 8) - this.f67604d.bitLength()) : bigInteger;
    }

    public void a(BigInteger bigInteger, SecureRandom secureRandom) {
        throw new IllegalStateException("Operation not supported");
    }

    public BigInteger b() {
        int k10 = b.k(this.f67604d);
        byte[] bArr = new byte[k10];
        while (true) {
            int i10 = 0;
            while (i10 < k10) {
                k kVar = this.f67601a;
                byte[] bArr2 = this.f67603c;
                kVar.update(bArr2, 0, bArr2.length);
                this.f67601a.doFinal(this.f67603c, 0);
                int min = Math.min(k10 - i10, this.f67603c.length);
                System.arraycopy(this.f67603c, 0, bArr, i10, min);
                i10 += min;
            }
            BigInteger e10 = e(bArr);
            if (e10.compareTo(f67600e) > 0 && e10.compareTo(this.f67604d) < 0) {
                return e10;
            }
            k kVar2 = this.f67601a;
            byte[] bArr3 = this.f67603c;
            kVar2.update(bArr3, 0, bArr3.length);
            this.f67601a.update((byte) 0);
            this.f67601a.doFinal(this.f67602b, 0);
            this.f67601a.a(new n1(this.f67602b));
            k kVar3 = this.f67601a;
            byte[] bArr4 = this.f67603c;
            kVar3.update(bArr4, 0, bArr4.length);
            this.f67601a.doFinal(this.f67603c, 0);
        }
    }

    public boolean c() {
        return true;
    }

    public void d(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f67604d = bigInteger;
        a.d0(this.f67603c, (byte) 1);
        a.d0(this.f67602b, (byte) 0);
        int k10 = b.k(bigInteger);
        byte[] bArr2 = new byte[k10];
        byte[] c10 = b.c(bigInteger2);
        System.arraycopy(c10, 0, bArr2, k10 - c10.length, c10.length);
        byte[] bArr3 = new byte[k10];
        BigInteger e10 = e(bArr);
        if (e10.compareTo(bigInteger) >= 0) {
            e10 = e10.subtract(bigInteger);
        }
        byte[] c11 = b.c(e10);
        System.arraycopy(c11, 0, bArr3, k10 - c11.length, c11.length);
        this.f67601a.a(new n1(this.f67602b));
        k kVar = this.f67601a;
        byte[] bArr4 = this.f67603c;
        kVar.update(bArr4, 0, bArr4.length);
        this.f67601a.update((byte) 0);
        this.f67601a.update(bArr2, 0, k10);
        this.f67601a.update(bArr3, 0, k10);
        this.f67601a.doFinal(this.f67602b, 0);
        this.f67601a.a(new n1(this.f67602b));
        k kVar2 = this.f67601a;
        byte[] bArr5 = this.f67603c;
        kVar2.update(bArr5, 0, bArr5.length);
        this.f67601a.doFinal(this.f67603c, 0);
        k kVar3 = this.f67601a;
        byte[] bArr6 = this.f67603c;
        kVar3.update(bArr6, 0, bArr6.length);
        this.f67601a.update((byte) 1);
        this.f67601a.update(bArr2, 0, k10);
        this.f67601a.update(bArr3, 0, k10);
        this.f67601a.doFinal(this.f67602b, 0);
        this.f67601a.a(new n1(this.f67602b));
        k kVar4 = this.f67601a;
        byte[] bArr7 = this.f67603c;
        kVar4.update(bArr7, 0, bArr7.length);
        this.f67601a.doFinal(this.f67603c, 0);
    }
}
