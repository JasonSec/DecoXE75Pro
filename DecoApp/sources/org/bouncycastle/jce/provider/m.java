package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.u;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.s;

class m extends c0 {

    /* renamed from: g  reason: collision with root package name */
    public static final int f99735g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f99736h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f99737i = 3;

    /* renamed from: d  reason: collision with root package name */
    private s f99738d;

    /* renamed from: e  reason: collision with root package name */
    private int f99739e;

    /* renamed from: f  reason: collision with root package name */
    private int f99740f;

    public m(s sVar) {
        this.f99738d = sVar;
        if (sVar instanceof u) {
            this.f99739e = 16;
        } else if (!(sVar instanceof org.bouncycastle.crypto.digests.c0) && !(sVar instanceof z)) {
            throw new IllegalArgumentException("Digest " + sVar.b() + " unsupported");
        } else {
            this.f99739e = 20;
        }
        this.f99740f = 64;
    }

    private void k(byte[] bArr, int i10, byte[] bArr2) {
        int i11 = (bArr2[bArr2.length - 1] & 255) + (bArr[(bArr2.length + i10) - 1] & 255) + 1;
        bArr[(bArr2.length + i10) - 1] = (byte) i11;
        int i12 = i11 >>> 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i13 = i10 + length;
            int i14 = i12 + (bArr2[length] & 255) + (bArr[i13] & 255);
            bArr[i13] = (byte) i14;
            i12 = i14 >>> 8;
        }
    }

    private byte[] l(int i10, int i11) {
        byte[] bArr;
        byte[] bArr2;
        int i12;
        int i13 = i11;
        int i14 = this.f99740f;
        byte[] bArr3 = new byte[i14];
        byte[] bArr4 = new byte[i13];
        int i15 = 0;
        for (int i16 = 0; i16 != i14; i16++) {
            bArr3[i16] = (byte) i10;
        }
        byte[] bArr5 = this.f34182b;
        int i17 = 1;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int i18 = this.f99740f;
            int length = i18 * (((bArr5.length + i18) - 1) / i18);
            bArr = new byte[length];
            for (int i19 = 0; i19 != length; i19++) {
                byte[] bArr6 = this.f34182b;
                bArr[i19] = bArr6[i19 % bArr6.length];
            }
        }
        byte[] bArr7 = this.f34181a;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int i20 = this.f99740f;
            int length2 = i20 * (((bArr7.length + i20) - 1) / i20);
            bArr2 = new byte[length2];
            for (int i21 = 0; i21 != length2; i21++) {
                byte[] bArr8 = this.f34181a;
                bArr2[i21] = bArr8[i21 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        int i22 = this.f99740f;
        byte[] bArr10 = new byte[i22];
        int i23 = this.f99739e;
        int i24 = ((i13 + i23) - 1) / i23;
        int i25 = 1;
        while (i25 <= i24) {
            int i26 = this.f99739e;
            byte[] bArr11 = new byte[i26];
            this.f99738d.update(bArr3, i15, i14);
            this.f99738d.update(bArr9, i15, length3);
            this.f99738d.doFinal(bArr11, i15);
            for (int i27 = i17; i27 != this.f34183c; i27++) {
                this.f99738d.update(bArr11, i15, i26);
                this.f99738d.doFinal(bArr11, i15);
            }
            for (int i28 = i15; i28 != i22; i28++) {
                bArr10[i25] = bArr11[i28 % i26];
            }
            int i29 = i15;
            while (true) {
                int i30 = this.f99740f;
                if (i29 == length3 / i30) {
                    break;
                }
                k(bArr9, i30 * i29, bArr10);
                i29++;
            }
            if (i25 == i24) {
                int i31 = i25 - 1;
                int i32 = this.f99739e;
                i12 = 0;
                System.arraycopy(bArr11, 0, bArr4, i31 * i32, i13 - (i31 * i32));
            } else {
                i12 = 0;
                System.arraycopy(bArr11, 0, bArr4, (i25 - 1) * this.f99739e, i26);
            }
            i25++;
            i15 = i12;
            i17 = 1;
        }
        return bArr4;
    }

    public k d(int i10) {
        int i11 = i10 / 8;
        return new n1(l(3, i11), 0, i11);
    }

    public k e(int i10) {
        int i11 = i10 / 8;
        return new n1(l(1, i11), 0, i11);
    }

    public k f(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] l10 = l(1, i12);
        return new v1(new n1(l10, 0, i12), l(2, i13), 0, i13);
    }
}
