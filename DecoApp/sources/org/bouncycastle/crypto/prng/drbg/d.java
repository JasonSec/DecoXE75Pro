package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.a;

public class d implements f {

    /* renamed from: g  reason: collision with root package name */
    private static final long f51250g = 140737488355328L;

    /* renamed from: h  reason: collision with root package name */
    private static final int f51251h = 262144;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51252a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51253b;

    /* renamed from: c  reason: collision with root package name */
    private long f51254c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.crypto.prng.d f51255d;

    /* renamed from: e  reason: collision with root package name */
    private a0 f51256e;

    /* renamed from: f  reason: collision with root package name */
    private int f51257f;

    public d(a0 a0Var, int i10, org.bouncycastle.crypto.prng.d dVar, byte[] bArr, byte[] bArr2) {
        if (i10 > g.b(a0Var)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (dVar.c() >= i10) {
            this.f51257f = i10;
            this.f51255d = dVar;
            this.f51256e = a0Var;
            byte[] C = a.C(c(), bArr2, bArr);
            byte[] bArr3 = new byte[a0Var.c()];
            this.f51252a = bArr3;
            byte[] bArr4 = new byte[bArr3.length];
            this.f51253b = bArr4;
            a.d0(bArr4, (byte) 1);
            d(C);
            this.f51254c = 1;
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    private byte[] c() {
        byte[] a10 = this.f51255d.a();
        if (a10.length >= (this.f51257f + 7) / 8) {
            return a10;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private void d(byte[] bArr) {
        e(bArr, (byte) 0);
        if (bArr != null) {
            e(bArr, (byte) 1);
        }
    }

    private void e(byte[] bArr, byte b10) {
        this.f51256e.a(new n1(this.f51252a));
        a0 a0Var = this.f51256e;
        byte[] bArr2 = this.f51253b;
        a0Var.update(bArr2, 0, bArr2.length);
        this.f51256e.update(b10);
        if (bArr != null) {
            this.f51256e.update(bArr, 0, bArr.length);
        }
        this.f51256e.doFinal(this.f51252a, 0);
        this.f51256e.a(new n1(this.f51252a));
        a0 a0Var2 = this.f51256e;
        byte[] bArr3 = this.f51253b;
        a0Var2.update(bArr3, 0, bArr3.length);
        this.f51256e.doFinal(this.f51253b, 0);
    }

    public int a(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        } else if (this.f51254c > f51250g) {
            return -1;
        } else {
            if (z10) {
                b(bArr2);
                bArr2 = null;
            }
            if (bArr2 != null) {
                d(bArr2);
            }
            int length2 = bArr.length;
            byte[] bArr3 = new byte[length2];
            int length3 = bArr.length / this.f51253b.length;
            this.f51256e.a(new n1(this.f51252a));
            for (int i10 = 0; i10 < length3; i10++) {
                a0 a0Var = this.f51256e;
                byte[] bArr4 = this.f51253b;
                a0Var.update(bArr4, 0, bArr4.length);
                this.f51256e.doFinal(this.f51253b, 0);
                byte[] bArr5 = this.f51253b;
                System.arraycopy(bArr5, 0, bArr3, bArr5.length * i10, bArr5.length);
            }
            byte[] bArr6 = this.f51253b;
            if (bArr6.length * length3 < length2) {
                this.f51256e.update(bArr6, 0, bArr6.length);
                this.f51256e.doFinal(this.f51253b, 0);
                byte[] bArr7 = this.f51253b;
                System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
            }
            d(bArr2);
            this.f51254c++;
            System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
            return length;
        }
    }

    public void b(byte[] bArr) {
        d(a.B(c(), bArr));
        this.f51254c = 1;
    }

    public int getBlockSize() {
        return this.f51253b.length * 8;
    }
}
