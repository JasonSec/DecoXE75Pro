package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheResponseStatus;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class j1 implements f {

    /* renamed from: f  reason: collision with root package name */
    static final int f49919f = 8;

    /* renamed from: g  reason: collision with root package name */
    static short[] f49920g = {163, 215, 9, 131, 248, 72, 246, 244, 179, 33, 21, 120, 153, 177, 175, 249, 231, 45, 77, 138, 206, 76, 202, 46, 82, 149, 217, 30, 78, 56, 68, 40, 10, 223, 2, 160, 23, 241, 96, 104, 18, 183, 122, 195, 233, 250, 61, 83, 150, 132, 107, 186, 242, 99, 154, 25, 124, 174, 229, 245, 247, 22, 106, 162, 57, 182, 123, 15, 193, 147, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 27, 238, 180, 26, 234, 208, 145, 47, 184, 85, 185, 218, 133, 63, 65, 191, 224, 90, 88, 128, 95, 102, 11, 216, 144, 53, 213, 192, 167, 51, 6, 101, 105, 69, 0, 148, 86, 109, 152, 155, 118, 151, 252, 178, 194, 176, 254, 219, 32, 225, 235, 214, 228, 221, 71, 74, 29, 66, 237, 158, 110, 73, 60, 205, 67, 39, 210, 7, 212, 222, 199, 103, 24, 137, 203, 48, 31, 141, 198, 143, 170, 200, 116, 220, 201, 93, 92, 49, 164, 112, 136, 97, 44, 159, 13, 43, 135, 80, BinaryMemcacheResponseStatus.ENOMEM, 84, 100, 38, 125, 3, 64, 52, 75, 28, 115, 209, 196, 253, 59, 204, 251, 127, 171, 230, 62, 91, 165, 173, 4, 35, 156, 20, 81, 34, 240, 41, 121, 113, 126, 255, 140, 14, 226, 12, 239, 188, 114, 117, 111, 55, 161, 236, 211, 142, 98, 139, 134, 16, 232, 8, 119, 17, 190, 146, 79, 36, 197, 50, 54, 157, 207, 243, 166, 187, 172, 94, 108, 169, 19, 87, 37, 181, 227, 189, 168, 58, 1, 5, 89, 42, 70};

    /* renamed from: a  reason: collision with root package name */
    private int[] f49921a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f49922b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f49923c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f49924d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49925e;

    private int f(int i10, int i11) {
        short s10 = i11 & 255;
        short[] sArr = f49920g;
        short s11 = ((i11 >> 8) & 255) ^ sArr[this.f49921a[i10] ^ s10];
        short s12 = s10 ^ sArr[this.f49922b[i10] ^ s11];
        short s13 = s11 ^ sArr[this.f49923c[i10] ^ s12];
        return (s13 << 8) + (sArr[this.f49924d[i10] ^ s13] ^ s12);
    }

    private int g(int i10, int i11) {
        short s10 = i11 & 255;
        short s11 = (i11 >> 8) & 255;
        short[] sArr = f49920g;
        short s12 = s10 ^ sArr[this.f49924d[i10] ^ s11];
        short s13 = s11 ^ sArr[this.f49923c[i10] ^ s12];
        short s14 = s12 ^ sArr[this.f49922b[i10] ^ s13];
        return ((sArr[this.f49921a[i10] ^ s14] ^ s13) << 8) + s14;
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            this.f49925e = z10;
            this.f49921a = new int[32];
            this.f49922b = new int[32];
            this.f49923c = new int[32];
            this.f49924d = new int[32];
            for (int i10 = 0; i10 < 32; i10++) {
                int i11 = i10 * 4;
                this.f49921a[i10] = a10[i11 % 10] & 255;
                this.f49922b[i10] = a10[(i11 + 1) % 10] & 255;
                this.f49923c[i10] = a10[(i11 + 2) % 10] & 255;
                this.f49924d[i10] = a10[(i11 + 3) % 10] & 255;
            }
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to SKIPJACK init - " + kVar.getClass().getName());
    }

    public String b() {
        return "SKIPJACK";
    }

    public int c(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = (bArr[i10 + 0] << 8) + (bArr[i10 + 1] & 255);
        int i13 = (bArr[i10 + 2] << 8) + (bArr[i10 + 3] & 255);
        int i14 = (bArr[i10 + 4] << 8) + (bArr[i10 + 5] & 255);
        int i15 = (bArr[i10 + 6] << 8) + (bArr[i10 + 7] & 255);
        int i16 = 31;
        for (int i17 = 0; i17 < 2; i17++) {
            int i18 = 0;
            while (i18 < 8) {
                int g10 = g(i16, i13);
                i16--;
                i18++;
                int i19 = i15;
                i15 = i12;
                i12 = g10;
                i13 = (i14 ^ g10) ^ (i16 + 1);
                i14 = i19;
            }
            int i20 = 0;
            while (i20 < 8) {
                int g11 = g(i16, i13);
                i16--;
                i20++;
                int i21 = i15;
                i15 = (i12 ^ i13) ^ (i16 + 1);
                i12 = g11;
                i13 = i14;
                i14 = i21;
            }
        }
        bArr2[i11 + 0] = (byte) (i12 >> 8);
        bArr2[i11 + 1] = (byte) i12;
        bArr2[i11 + 2] = (byte) (i13 >> 8);
        bArr2[i11 + 3] = (byte) i13;
        bArr2[i11 + 4] = (byte) (i14 >> 8);
        bArr2[i11 + 5] = (byte) i14;
        bArr2[i11 + 6] = (byte) (i15 >> 8);
        bArr2[i11 + 7] = (byte) i15;
        return 8;
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f49922b == null) {
            throw new IllegalStateException("SKIPJACK engine not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.f49925e) {
            e(bArr, i10, bArr2, i11);
            return 8;
        } else {
            c(bArr, i10, bArr2, i11);
            return 8;
        }
    }

    public int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = (bArr[i10 + 0] << 8) + (bArr[i10 + 1] & 255);
        int i13 = (bArr[i10 + 2] << 8) + (bArr[i10 + 3] & 255);
        int i14 = (bArr[i10 + 4] << 8) + (bArr[i10 + 5] & 255);
        int i15 = (bArr[i10 + 6] << 8) + (bArr[i10 + 7] & 255);
        int i16 = 0;
        for (int i17 = 0; i17 < 2; i17++) {
            int i18 = 0;
            while (i18 < 8) {
                int f10 = f(i16, i12);
                i16++;
                i18++;
                int i19 = i13;
                i13 = f10;
                i12 = (i15 ^ f10) ^ i16;
                i15 = i14;
                i14 = i19;
            }
            int i20 = 0;
            while (i20 < 8) {
                int i21 = i16 + 1;
                int f11 = f(i16, i12);
                i20++;
                i16 = i21;
                int i22 = (i13 ^ i12) ^ i21;
                i13 = f11;
                i12 = i15;
                i15 = i14;
                i14 = i22;
            }
        }
        bArr2[i11 + 0] = (byte) (i12 >> 8);
        bArr2[i11 + 1] = (byte) i12;
        bArr2[i11 + 2] = (byte) (i13 >> 8);
        bArr2[i11 + 3] = (byte) i13;
        bArr2[i11 + 4] = (byte) (i14 >> 8);
        bArr2[i11 + 5] = (byte) i14;
        bArr2[i11 + 6] = (byte) (i15 >> 8);
        bArr2[i11 + 7] = (byte) i15;
        return 8;
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
