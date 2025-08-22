package org.bouncycastle.pqc.crypto.sphincs;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

class m {

    /* renamed from: a  reason: collision with root package name */
    static final int f101816a = 4;

    /* renamed from: b  reason: collision with root package name */
    static final int f101817b = 16;

    /* renamed from: c  reason: collision with root package name */
    static final int f101818c = 64;

    /* renamed from: d  reason: collision with root package name */
    static final int f101819d = 67;

    /* renamed from: e  reason: collision with root package name */
    static final int f101820e = 7;

    /* renamed from: f  reason: collision with root package name */
    static final int f101821f = 2144;

    m() {
    }

    private static void a(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 != i11; i12++) {
            bArr[i12 + i10] = 0;
        }
    }

    static void b(byte[] bArr, int i10, byte[] bArr2, int i11) {
        a(bArr, i10, f101821f);
        k.b(bArr, i10, 2144, bArr2, i11);
    }

    static void c(a aVar, byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13) {
        int i14 = 0;
        for (int i15 = 0; i15 < 32; i15++) {
            bArr[i15 + i10] = bArr2[i15 + i11];
        }
        while (i14 < i13 && i14 < 16) {
            aVar.e(bArr, i10, bArr, i10, bArr3, i12 + (i14 * 32));
            i14++;
        }
    }

    /* access modifiers changed from: package-private */
    public void d(a aVar, byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        b(bArr, i10, bArr2, i11);
        for (int i13 = 0; i13 < 67; i13++) {
            int i14 = i10 + (i13 * 32);
            c(aVar, bArr, i14, bArr, i14, bArr3, i12, 15);
        }
    }

    /* access modifiers changed from: package-private */
    public void e(a aVar, byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int i11 = i10;
        int[] iArr = new int[67];
        int i12 = 0;
        int i13 = 0;
        while (i12 < 64) {
            byte b10 = bArr2[i12 / 2];
            iArr[i12] = b10 & BinaryMemcacheOpcodes.PREPEND;
            int i14 = (b10 & 255) >>> 4;
            iArr[i12 + 1] = i14;
            i13 = i13 + (15 - iArr[i12]) + (15 - i14);
            i12 += 2;
        }
        while (i12 < 67) {
            iArr[i12] = i13 & 15;
            i13 >>>= 4;
            i12++;
        }
        b(bArr, i11, bArr3, 0);
        for (int i15 = 0; i15 < 67; i15++) {
            int i16 = i11 + (i15 * 32);
            c(aVar, bArr, i16, bArr, i16, bArr4, 0, iArr[i15]);
        }
    }

    /* access modifiers changed from: package-private */
    public void f(a aVar, byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, byte[] bArr4) {
        int[] iArr = new int[67];
        int i11 = 0;
        int i12 = 0;
        while (i11 < 64) {
            byte b10 = bArr3[i11 / 2];
            iArr[i11] = b10 & BinaryMemcacheOpcodes.PREPEND;
            int i13 = (b10 & 255) >>> 4;
            iArr[i11 + 1] = i13;
            i12 = i12 + (15 - iArr[i11]) + (15 - i13);
            i11 += 2;
        }
        while (i11 < 67) {
            iArr[i11] = i12 & 15;
            i12 >>>= 4;
            i11++;
        }
        for (int i14 = 0; i14 < 67; i14++) {
            int i15 = i14 * 32;
            int i16 = iArr[i14];
            c(aVar, bArr, i15, bArr2, i10 + i15, bArr4, i16 * 32, 15 - i16);
        }
    }
}
