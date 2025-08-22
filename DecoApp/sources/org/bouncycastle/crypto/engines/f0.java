package org.bouncycastle.crypto.engines;

import org.apache.commons.net.bsd.a;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import tl.y;

public class f0 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    private int[] f49797a = new int[1024];

    /* renamed from: b  reason: collision with root package name */
    private int[] f49798b = new int[1024];

    /* renamed from: c  reason: collision with root package name */
    private int f49799c = 0;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f49800d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f49801e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49802f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f49803g = new byte[4];

    /* renamed from: h  reason: collision with root package name */
    private int f49804h = 0;

    private byte d() {
        if (this.f49804h == 0) {
            int h10 = h();
            byte[] bArr = this.f49803g;
            bArr[0] = (byte) (h10 & 255);
            int i10 = h10 >> 8;
            bArr[1] = (byte) (i10 & 255);
            int i11 = i10 >> 8;
            bArr[2] = (byte) (i11 & 255);
            bArr[3] = (byte) ((i11 >> 8) & 255);
        }
        byte[] bArr2 = this.f49803g;
        int i12 = this.f49804h;
        byte b10 = bArr2[i12];
        this.f49804h = 3 & (i12 + 1);
        return b10;
    }

    private void f() {
        byte[] bArr = this.f49800d;
        if (bArr.length != 32 && bArr.length != 16) {
            throw new IllegalArgumentException("The key must be 128/256 bits long");
        } else if (this.f49801e.length >= 16) {
            if (bArr.length != 32) {
                byte[] bArr2 = new byte[32];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                byte[] bArr3 = this.f49800d;
                System.arraycopy(bArr3, 0, bArr2, 16, bArr3.length);
                this.f49800d = bArr2;
            }
            byte[] bArr4 = this.f49801e;
            if (bArr4.length < 32) {
                byte[] bArr5 = new byte[32];
                System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
                byte[] bArr6 = this.f49801e;
                System.arraycopy(bArr6, 0, bArr5, bArr6.length, 32 - bArr6.length);
                this.f49801e = bArr5;
            }
            this.f49804h = 0;
            this.f49799c = 0;
            int[] iArr = new int[2560];
            for (int i10 = 0; i10 < 32; i10++) {
                int i11 = i10 >> 2;
                iArr[i11] = iArr[i11] | ((this.f49800d[i10] & 255) << ((i10 & 3) * 8));
            }
            for (int i12 = 0; i12 < 32; i12++) {
                int i13 = (i12 >> 2) + 8;
                iArr[i13] = iArr[i13] | ((this.f49801e[i12] & 255) << ((i12 & 3) * 8));
            }
            for (int i14 = 16; i14 < 2560; i14++) {
                int i15 = iArr[i14 - 2];
                int i16 = iArr[i14 - 15];
                iArr[i14] = ((i15 >>> 10) ^ (g(i15, 17) ^ g(i15, 19))) + iArr[i14 - 7] + ((i16 >>> 3) ^ (g(i16, 7) ^ g(i16, 18))) + iArr[i14 - 16] + i14;
            }
            System.arraycopy(iArr, 512, this.f49797a, 0, 1024);
            System.arraycopy(iArr, y.f98327cd, this.f49798b, 0, 1024);
            for (int i17 = 0; i17 < 4096; i17++) {
                h();
            }
            this.f49799c = 0;
        } else {
            throw new IllegalArgumentException("The IV must be at least 128 bits long");
        }
    }

    private static int g(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private int h() {
        int i10;
        int i11;
        int i12 = this.f49799c;
        int i13 = i12 & a.A;
        if (i12 < 1024) {
            int[] iArr = this.f49797a;
            int i14 = iArr[(i13 - 3) & a.A];
            int i15 = iArr[(i13 - 1023) & a.A];
            int i16 = iArr[i13];
            int g10 = iArr[(i13 - 10) & a.A] + (g(i15, 23) ^ g(i14, 10));
            int[] iArr2 = this.f49798b;
            iArr[i13] = i16 + g10 + iArr2[(i14 ^ i15) & a.A];
            int[] iArr3 = this.f49797a;
            int i17 = iArr3[(i13 - 12) & a.A];
            i10 = iArr2[i17 & 255] + iArr2[((i17 >> 8) & 255) + 256] + iArr2[((i17 >> 16) & 255) + 512] + iArr2[((i17 >> 24) & 255) + 768];
            i11 = iArr3[i13];
        } else {
            int[] iArr4 = this.f49798b;
            int i18 = iArr4[(i13 - 3) & a.A];
            int i19 = iArr4[(i13 - 1023) & a.A];
            int i20 = iArr4[i13];
            int g11 = iArr4[(i13 - 10) & a.A] + (g(i19, 23) ^ g(i18, 10));
            int[] iArr5 = this.f49797a;
            iArr4[i13] = i20 + g11 + iArr5[(i18 ^ i19) & a.A];
            int[] iArr6 = this.f49798b;
            int i21 = iArr6[(i13 - 12) & a.A];
            i10 = iArr5[i21 & 255] + iArr5[((i21 >> 8) & 255) + 256] + iArr5[((i21 >> 16) & 255) + 512] + iArr5[((i21 >> 24) & 255) + 768];
            i11 = iArr6[i13];
        }
        int i22 = i11 ^ i10;
        this.f49799c = (this.f49799c + 1) & 2047;
        return i22;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        k kVar2;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f49801e = v1Var.a();
            kVar2 = v1Var.b();
        } else {
            this.f49801e = new byte[0];
            kVar2 = kVar;
        }
        if (kVar2 instanceof n1) {
            this.f49800d = ((n1) kVar2).a();
            f();
            this.f49802f = true;
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to HC256 init - " + kVar.getClass().getName());
    }

    public String b() {
        return "HC-256";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        if (!this.f49802f) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                bArr2[i12 + i13] = (byte) (bArr[i10 + i13] ^ d());
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public byte e(byte b10) {
        return (byte) (b10 ^ d());
    }

    public void reset() {
        f();
    }
}
