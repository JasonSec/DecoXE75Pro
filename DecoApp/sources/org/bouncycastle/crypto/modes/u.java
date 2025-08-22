package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.o;

public class u extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final long f50881l = 135;

    /* renamed from: m  reason: collision with root package name */
    private static final long f50882m = 1061;

    /* renamed from: n  reason: collision with root package name */
    private static final long f50883n = 293;

    /* renamed from: g  reason: collision with root package name */
    private final int f50884g;

    /* renamed from: h  reason: collision with root package name */
    private final long f50885h;

    /* renamed from: i  reason: collision with root package name */
    private final long[] f50886i;

    /* renamed from: j  reason: collision with root package name */
    private final long[] f50887j;

    /* renamed from: k  reason: collision with root package name */
    private int f50888k = -1;

    public u(f fVar) {
        this.f34649d = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50884g = blockSize;
        this.f50885h = k(blockSize);
        this.f50886i = new long[(blockSize >>> 3)];
        this.f50887j = new long[(blockSize >>> 3)];
    }

    private static void j(long j10, long[] jArr) {
        long j11 = 0;
        int i10 = 0;
        while (i10 < jArr.length) {
            long j12 = jArr[i10];
            jArr[i10] = j11 ^ (j12 << 1);
            i10++;
            j11 = j12 >>> 63;
        }
        jArr[0] = (j10 & (-j11)) ^ jArr[0];
    }

    protected static long k(int i10) {
        if (i10 == 16) {
            return f50881l;
        }
        if (i10 == 32) {
            return f50882m;
        }
        if (i10 == 64) {
            return f50883n;
        }
        throw new IllegalArgumentException("Only 128, 256, and 512 -bit block sizes supported");
    }

    private void l(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = this.f50888k;
        if (i12 != -1) {
            this.f50888k = i12 + 1;
            j(this.f50885h, this.f50887j);
            byte[] bArr3 = new byte[this.f50884g];
            o.H(this.f50887j, bArr3, 0);
            int i13 = this.f50884g;
            byte[] bArr4 = new byte[i13];
            System.arraycopy(bArr3, 0, bArr4, 0, i13);
            for (int i14 = 0; i14 < this.f50884g; i14++) {
                bArr4[i14] = (byte) (bArr4[i14] ^ bArr[i10 + i14]);
            }
            this.f34649d.d(bArr4, 0, bArr4, 0);
            for (int i15 = 0; i15 < this.f50884g; i15++) {
                bArr2[i11 + i15] = (byte) (bArr4[i15] ^ bArr3[i15]);
            }
            return;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }

    public int a(byte[] bArr, int i10) {
        i();
        return 0;
    }

    public int c(int i10) {
        return i10;
    }

    public int e(int i10) {
        return i10;
    }

    public void f(boolean z10, k kVar) {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            k b10 = v1Var.b();
            byte[] a10 = v1Var.a();
            int length = a10.length;
            int i10 = this.f50884g;
            if (length == i10) {
                byte[] bArr = new byte[i10];
                System.arraycopy(a10, 0, bArr, 0, i10);
                this.f34649d.a(true, b10);
                this.f34649d.d(bArr, 0, bArr, 0);
                this.f34649d.a(z10, b10);
                o.w(bArr, 0, this.f50886i);
                long[] jArr = this.f50886i;
                System.arraycopy(jArr, 0, this.f50887j, 0, jArr.length);
                this.f50888k = 0;
                return;
            }
            throw new IllegalArgumentException("Currently only support IVs of exactly one block");
        }
        throw new IllegalArgumentException("Invalid parameters passed");
    }

    public int g(byte b10, byte[] bArr, int i10) {
        throw new IllegalStateException("unsupported operation");
    }

    public int h(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (bArr.length - i10 < i11) {
            throw new DataLengthException("Input buffer too short");
        } else if (bArr2.length - i10 < i11) {
            throw new OutputLengthException("Output buffer too short");
        } else if (i11 % this.f50884g == 0) {
            int i13 = 0;
            while (i13 < i11) {
                l(bArr, i10 + i13, bArr2, i12 + i13);
                i13 += this.f50884g;
            }
            return i11;
        } else {
            throw new IllegalArgumentException("Partial blocks not supported");
        }
    }

    public void i() {
        this.f34649d.reset();
        long[] jArr = this.f50886i;
        System.arraycopy(jArr, 0, this.f50887j, 0, jArr.length);
        this.f50888k = 0;
    }
}
