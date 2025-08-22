package org.bouncycastle.crypto.engines;

import jcifs.internal.smb1.c;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.j;
import org.bouncycastle.util.o;

public class l0 implements f {

    /* renamed from: d  reason: collision with root package name */
    private static final int f49962d = 16;

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f49963e = {Byte.MIN_VALUE, 27, 54, 108, -40, -85, 77, -102, c.f91089h1, 94, u.f67656t, 99, -58, -105, 53, 106, -44};

    /* renamed from: a  reason: collision with root package name */
    private final int[] f49964a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private boolean f49965b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49966c;

    private int c(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int i12 = i11;
        int a10 = o.a(bArr, i10);
        int a11 = o.a(bArr3, i10 + 4);
        int a12 = o.a(bArr3, i10 + 8);
        int a13 = o.a(bArr3, i10 + 12);
        int[] iArr = this.f49964a;
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = 16;
        while (true) {
            byte b10 = a10 ^ a12;
            byte e10 = b10 ^ (j.e(b10, 8) ^ j.e(b10, 24));
            byte b11 = a11 ^ i14;
            byte b12 = a13 ^ i16;
            byte b13 = b11 ^ b12;
            byte e11 = (j.e(b13, 24) ^ j.e(b13, 8)) ^ b13;
            byte b14 = b11 ^ e10;
            byte b15 = (a12 ^ i15) ^ e11;
            byte b16 = b12 ^ e10;
            byte b17 = ((a10 ^ i13) ^ e11) ^ (f49963e[i17] & 255);
            i17--;
            if (i17 < 0) {
                o.h(b17, bArr4, i12);
                o.h(b14, bArr4, i12 + 4);
                o.h(b15, bArr4, i12 + 8);
                o.h(b16, bArr4, i12 + 12);
                return 16;
            }
            int e12 = j.e(b14, 1);
            int e13 = j.e(b15, 5);
            int e14 = j.e(b16, 2);
            byte b18 = e12 ^ (e14 | e13);
            int i18 = ~b18;
            byte b19 = b17 ^ (e13 & i18);
            byte b20 = (e13 ^ (i18 ^ e14)) ^ b19;
            byte b21 = b18 ^ (b19 | b20);
            a11 = j.e(b21, 31);
            a12 = j.e(b20, 27);
            int e15 = j.e(b19, 30);
            a10 = e14 ^ (b20 & b21);
            a13 = e15;
        }
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int i12 = i11;
        int a10 = o.a(bArr, i10);
        int a11 = o.a(bArr3, i10 + 4);
        int a12 = o.a(bArr3, i10 + 8);
        int a13 = o.a(bArr3, i10 + 12);
        int[] iArr = this.f49964a;
        int i13 = 0;
        int i14 = iArr[0];
        int i15 = iArr[1];
        int i16 = iArr[2];
        int i17 = iArr[3];
        while (true) {
            byte b10 = a10 ^ (f49963e[i13] & 255);
            byte b11 = b10 ^ a12;
            byte e10 = b11 ^ (j.e(b11, 8) ^ j.e(b11, 24));
            byte b12 = a11 ^ i15;
            byte b13 = a13 ^ i17;
            byte b14 = b12 ^ b13;
            byte e11 = b14 ^ (j.e(b14, 24) ^ j.e(b14, 8));
            byte b15 = (b10 ^ i14) ^ e11;
            byte b16 = b12 ^ e10;
            byte b17 = (a12 ^ i16) ^ e11;
            byte b18 = b13 ^ e10;
            i13++;
            if (i13 > 16) {
                o.h(b15, bArr4, i12);
                o.h(b16, bArr4, i12 + 4);
                o.h(b17, bArr4, i12 + 8);
                o.h(b18, bArr4, i12 + 12);
                return 16;
            }
            int e12 = j.e(b16, 1);
            int e13 = j.e(b17, 5);
            int e14 = j.e(b18, 2);
            byte b19 = e12 ^ (e14 | e13);
            int i18 = ~b19;
            byte b20 = b15 ^ (e13 & i18);
            byte b21 = (e13 ^ (i18 ^ e14)) ^ b20;
            byte b22 = b19 ^ (b20 | b21);
            a11 = j.e(b22, 31);
            a12 = j.e(b21, 27);
            int e15 = j.e(b20, 30);
            a10 = e14 ^ (b21 & b22);
            a13 = e15;
        }
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            if (a10.length == 16) {
                o.c(a10, 0, this.f49964a, 0, 4);
                if (!z10) {
                    int[] iArr = this.f49964a;
                    int i10 = iArr[0];
                    int i11 = iArr[1];
                    int i12 = iArr[2];
                    int i13 = iArr[3];
                    int i14 = i10 ^ i12;
                    int e10 = i14 ^ (j.e(i14, 8) ^ j.e(i14, 24));
                    int i15 = i11 ^ i13;
                    int e11 = (j.e(i15, 8) ^ j.e(i15, 24)) ^ i15;
                    int i16 = i11 ^ e10;
                    int i17 = i13 ^ e10;
                    int[] iArr2 = this.f49964a;
                    iArr2[0] = i10 ^ e11;
                    iArr2[1] = i16;
                    iArr2[2] = i12 ^ e11;
                    iArr2[3] = i17;
                }
                this.f49966c = z10;
                this.f49965b = true;
                return;
            }
            throw new IllegalArgumentException("Key length not 128 bits.");
        }
        throw new IllegalArgumentException("invalid parameter passed to Noekeon init - " + kVar.getClass().getName());
    }

    public String b() {
        return "Noekeon";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this.f49965b) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 <= bArr2.length - 16) {
            return this.f49966c ? e(bArr, i10, bArr2, i11) : c(bArr, i10, bArr2, i11);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
    }
}
