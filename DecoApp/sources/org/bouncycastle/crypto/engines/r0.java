package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.b2;
import org.bouncycastle.crypto.params.n1;

public class r0 implements f {

    /* renamed from: d  reason: collision with root package name */
    private static final int f50134d = -1209970333;

    /* renamed from: e  reason: collision with root package name */
    private static final int f50135e = -1640531527;

    /* renamed from: a  reason: collision with root package name */
    private int f50136a = 12;

    /* renamed from: b  reason: collision with root package name */
    private int[] f50137b = null;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50138c;

    private int c(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        for (int i12 = this.f50136a; i12 >= 1; i12--) {
            int i13 = i12 * 2;
            c11 = h(c11 - this.f50137b[i13 + 1], c10) ^ c10;
            c10 = h(c10 - this.f50137b[i13], c11) ^ c11;
        }
        j(c10 - this.f50137b[0], bArr2, i11);
        j(c11 - this.f50137b[1], bArr2, i11 + 4);
        return 8;
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10) + this.f50137b[0];
        int c11 = c(bArr, i10 + 4) + this.f50137b[1];
        for (int i12 = 1; i12 <= this.f50136a; i12++) {
            int i13 = i12 * 2;
            c10 = g(c10 ^ c11, c11) + this.f50137b[i13];
            c11 = g(c11 ^ c10, c10) + this.f50137b[i13 + 1];
        }
        j(c10, bArr2, i11);
        j(c11, bArr2, i11 + 4);
        return 8;
    }

    private int g(int i10, int i11) {
        int i12 = i11 & 31;
        return (i10 >>> (32 - i12)) | (i10 << i12);
    }

    private int h(int i10, int i11) {
        int i12 = i11 & 31;
        return (i10 << (32 - i12)) | (i10 >>> i12);
    }

    private void i(byte[] bArr) {
        int[] iArr;
        int length = (bArr.length + 3) / 4;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            int i11 = i10 / 4;
            iArr2[i11] = iArr2[i11] + ((bArr[i10] & 255) << ((i10 % 4) * 8));
        }
        int[] iArr3 = new int[((this.f50136a + 1) * 2)];
        this.f50137b = iArr3;
        iArr3[0] = f50134d;
        int i12 = 1;
        while (true) {
            iArr = this.f50137b;
            if (i12 >= iArr.length) {
                break;
            }
            iArr[i12] = iArr[i12 - 1] + f50135e;
            i12++;
        }
        int length2 = length > iArr.length ? length * 3 : iArr.length * 3;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < length2; i17++) {
            int[] iArr4 = this.f50137b;
            i14 = g(iArr4[i13] + i14 + i15, 3);
            iArr4[i13] = i14;
            i15 = g(iArr2[i16] + i14 + i15, i15 + i14);
            iArr2[i16] = i15;
            i13 = (i13 + 1) % this.f50137b.length;
            i16 = (i16 + 1) % length;
        }
    }

    private void j(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof b2) {
            b2 b2Var = (b2) kVar;
            this.f50136a = b2Var.b();
            i(b2Var.a());
        } else if (kVar instanceof n1) {
            i(((n1) kVar).a());
        } else {
            throw new IllegalArgumentException("invalid parameter passed to RC532 init - " + kVar.getClass().getName());
        }
        this.f50138c = z10;
    }

    public String b() {
        return "RC5-32";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        return this.f50138c ? f(bArr, i10, bArr2, i11) : e(bArr, i10, bArr2, i11);
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
