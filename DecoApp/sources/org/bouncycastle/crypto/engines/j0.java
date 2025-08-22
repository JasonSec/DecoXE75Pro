package org.bouncycastle.crypto.engines;

import java.lang.reflect.Array;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.o;

public class j0 implements f {
    private static final int[] A = {-1007687205, 1147300610, 2044886154, 2027892972, 1902027934, -947529206, -531697110, -440137385};

    /* renamed from: e  reason: collision with root package name */
    private static final int f49893e = 16;

    /* renamed from: f  reason: collision with root package name */
    private static final int f49894f = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final int f49895g = 4;

    /* renamed from: h  reason: collision with root package name */
    private static final int f49896h = 3;

    /* renamed from: i  reason: collision with root package name */
    private static final int f49897i = 6;

    /* renamed from: j  reason: collision with root package name */
    private static final int f49898j = 8;

    /* renamed from: k  reason: collision with root package name */
    private static final int f49899k = 7;

    /* renamed from: l  reason: collision with root package name */
    private static final int f49900l = 16;

    /* renamed from: m  reason: collision with root package name */
    private static final int f49901m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final int f49902n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f49903o = 2;

    /* renamed from: p  reason: collision with root package name */
    private static final int f49904p = 3;

    /* renamed from: q  reason: collision with root package name */
    private static final int f49905q = 4;

    /* renamed from: r  reason: collision with root package name */
    private static final int f49906r = 5;

    /* renamed from: s  reason: collision with root package name */
    private static final int f49907s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f49908t = 3;

    /* renamed from: u  reason: collision with root package name */
    private static final int f49909u = 5;

    /* renamed from: v  reason: collision with root package name */
    private static final int f49910v = 6;

    /* renamed from: w  reason: collision with root package name */
    private static final int f49911w = 9;

    /* renamed from: x  reason: collision with root package name */
    private static final int f49912x = 11;

    /* renamed from: y  reason: collision with root package name */
    private static final int f49913y = 13;

    /* renamed from: z  reason: collision with root package name */
    private static final int f49914z = 17;

    /* renamed from: a  reason: collision with root package name */
    private final int[] f49915a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private int f49916b;

    /* renamed from: c  reason: collision with root package name */
    private int[][] f49917c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49918d;

    private static int c(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    private static void e(byte[] bArr, int i10, boolean z10) {
        int c10 = c(bArr);
        int i11 = i10 + 16;
        if ((i10 < 0 || i11 < 0) || i11 > c10) {
            throw (z10 ? new OutputLengthException("Output buffer too short.") : new DataLengthException("Input buffer too short."));
        }
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        o.t(bArr, i10, this.f49915a, 0, 4);
        for (int i12 = this.f49916b - 1; i12 >= 0; i12--) {
            g(i12);
        }
        o.o(this.f49915a, bArr2, i11);
        return 16;
    }

    private void g(int i10) {
        int[] iArr = this.f49917c[i10];
        int i11 = i10 % 4;
        int o10 = o(i11);
        int[] iArr2 = this.f49915a;
        iArr2[o10] = iArr[1] ^ (q(iArr2[o10], 9) - (this.f49915a[i11] ^ iArr[0]));
        int o11 = o(o10);
        int[] iArr3 = this.f49915a;
        iArr3[o11] = (p(iArr3[o11], 5) - (this.f49915a[o10] ^ iArr[2])) ^ iArr[3];
        int o12 = o(o11);
        int[] iArr4 = this.f49915a;
        iArr4[o12] = iArr[5] ^ (p(iArr4[o12], 3) - (this.f49915a[o11] ^ iArr[4]));
    }

    private int h(byte[] bArr, int i10, byte[] bArr2, int i11) {
        o.t(bArr, i10, this.f49915a, 0, 4);
        for (int i12 = 0; i12 < this.f49916b; i12++) {
            i(i12);
        }
        o.o(this.f49915a, bArr2, i11);
        return 16;
    }

    private void i(int i10) {
        int[] iArr = this.f49917c[i10];
        int i11 = (i10 + 3) % 4;
        int n10 = n(i11);
        int[] iArr2 = this.f49915a;
        iArr2[i11] = q((iArr[4] ^ iArr2[n10]) + (iArr2[i11] ^ iArr[5]), 3);
        int n11 = n(n10);
        int[] iArr3 = this.f49915a;
        iArr3[n10] = q((iArr3[n11] ^ iArr[2]) + (iArr[3] ^ iArr3[n10]), 5);
        int n12 = n(n11);
        int[] iArr4 = this.f49915a;
        iArr4[n11] = p((iArr4[n12] ^ iArr[0]) + (iArr[1] ^ iArr4[n11]), 9);
    }

    private void j(int[] iArr) {
        for (int i10 = 0; i10 < this.f49916b; i10++) {
            int p10 = p(A[i10 & 3], i10);
            iArr[0] = p(iArr[0] + p10, 1);
            iArr[1] = p(iArr[1] + p(p10, 1), 3);
            iArr[2] = p(iArr[2] + p(p10, 2), 6);
            iArr[3] = p(iArr[3] + p(p10, 3), 11);
            int[] iArr2 = this.f49917c[i10];
            iArr2[0] = iArr[0];
            iArr2[1] = iArr[1];
            iArr2[2] = iArr[2];
            int i11 = iArr[1];
            iArr2[3] = i11;
            iArr2[4] = iArr[3];
            iArr2[5] = i11;
        }
    }

    private void k(int[] iArr) {
        for (int i10 = 0; i10 < this.f49916b; i10++) {
            int p10 = p(A[i10 % 6], i10);
            iArr[0] = p(iArr[0] + p(p10, 0), 1);
            iArr[1] = p(iArr[1] + p(p10, 1), 3);
            iArr[2] = p(iArr[2] + p(p10, 2), 6);
            iArr[3] = p(iArr[3] + p(p10, 3), 11);
            iArr[4] = p(iArr[4] + p(p10, 4), 13);
            iArr[5] = p(iArr[5] + p(p10, 5), 17);
            System.arraycopy(iArr, 0, this.f49917c[i10], 0, 6);
        }
    }

    private void l(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f49916b; i11++) {
            int p10 = p(A[i11 & 7], i11);
            int[] iArr2 = this.f49917c[i11];
            int i12 = i10 & 7;
            int p11 = p(iArr[i12] + p10, 1);
            iArr2[0] = p11;
            int i13 = i10 + 1;
            iArr[i12] = p11;
            int i14 = i13 & 7;
            int p12 = p(iArr[i14] + p(p10, 1), 3);
            iArr2[1] = p12;
            int i15 = i13 + 1;
            iArr[i14] = p12;
            int i16 = i15 & 7;
            int p13 = p(iArr[i16] + p(p10, 2), 6);
            iArr2[2] = p13;
            int i17 = i15 + 1;
            iArr[i16] = p13;
            int i18 = i17 & 7;
            int p14 = p(iArr[i18] + p(p10, 3), 11);
            iArr2[3] = p14;
            int i19 = i17 + 1;
            iArr[i18] = p14;
            int i20 = i19 & 7;
            int p15 = p(iArr[i20] + p(p10, 4), 13);
            iArr2[4] = p15;
            int i21 = i19 + 1;
            iArr[i20] = p15;
            int i22 = i21 & 7;
            int p16 = p(iArr[i22] + p(p10, 5), 17);
            iArr2[5] = p16;
            i10 = i21 + 1;
            iArr[i22] = p16;
        }
    }

    private void m(byte[] bArr) {
        int length = (bArr.length >> 1) + 16;
        this.f49916b = length;
        int[] iArr = new int[2];
        iArr[1] = 6;
        iArr[0] = length;
        this.f49917c = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int length2 = bArr.length / 4;
        int[] iArr2 = new int[length2];
        o.t(bArr, 0, iArr2, 0, length2);
        if (length2 == 4) {
            j(iArr2);
        } else if (length2 != 6) {
            l(iArr2);
        } else {
            k(iArr2);
        }
    }

    private static int n(int i10) {
        if (i10 == 0) {
            return 3;
        }
        return i10 - 1;
    }

    private static int o(int i10) {
        if (i10 == 3) {
            return 0;
        }
        return i10 + 1;
    }

    private static int p(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private static int q(int i10, int i11) {
        return (i10 << (32 - i11)) | (i10 >>> i11);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            int length = a10.length;
            if ((length << 1) % 16 != 0 || length < 16 || length > 32) {
                throw new IllegalArgumentException("KeyBitSize must be 128, 192 or 256");
            }
            this.f49918d = z10;
            m(a10);
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to LEA init - " + kVar.getClass().getName());
    }

    public String b() {
        return "LEA";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        e(bArr, i10, false);
        e(bArr2, i11, true);
        return this.f49918d ? h(bArr, i10, bArr2, i11) : f(bArr, i10, bArr2, i11);
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
    }
}
