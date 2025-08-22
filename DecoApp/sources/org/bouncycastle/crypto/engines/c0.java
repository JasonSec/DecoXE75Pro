package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class c0 implements k0 {

    /* renamed from: i  reason: collision with root package name */
    private static final int f49750i = 4;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f49751a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f49752b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f49753c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f49754d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f49755e;

    /* renamed from: f  reason: collision with root package name */
    private int f49756f;

    /* renamed from: g  reason: collision with root package name */
    private int f49757g = 4;

    /* renamed from: h  reason: collision with root package name */
    private boolean f49758h = false;

    private byte d() {
        if (this.f49757g > 3) {
            j();
            this.f49757g = 0;
        }
        byte[] bArr = this.f49753c;
        int i10 = this.f49757g;
        this.f49757g = i10 + 1;
        return bArr[i10];
    }

    private int f() {
        int[] iArr = this.f49755e;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 2) | (i11 << 30);
        int i13 = (i10 >>> 12) | (i11 << 20);
        int i14 = (i10 >>> 15) | (i11 << 17);
        int i15 = iArr[2];
        int i16 = (i11 >>> 4) | (i15 << 28);
        int i17 = (i11 >>> 13) | (i15 << 19);
        int i18 = iArr[3];
        int i19 = (i15 >>> 9) | (i18 << 23);
        int i20 = (i15 >>> 25) | (i18 << 7);
        int i21 = (i18 << 1) | (i15 >>> 31);
        int[] iArr2 = this.f49754d;
        int i22 = iArr2[0];
        int i23 = iArr2[1];
        int i24 = (i22 >>> 8) | (i23 << 24);
        int i25 = (i22 >>> 13) | (i23 << 19);
        int i26 = (i22 >>> 20) | (i23 << 12);
        int i27 = iArr2[2];
        int i28 = iArr2[3];
        int i29 = i25 & i26;
        int i30 = i21 & i13 & ((i28 << 1) | (i27 >>> 31));
        return ((((((((i30 ^ (((i29 ^ (i13 & i24)) ^ (i21 & ((i23 >>> 10) | (i27 << 22)))) ^ (((i23 >>> 28) | (i27 << 4)) & ((i27 >>> 15) | (i28 << 17))))) ^ ((i27 >>> 29) | (i28 << 3))) ^ i12) ^ i14) ^ i16) ^ i17) ^ i15) ^ i19) ^ i20;
    }

    private int g() {
        int[] iArr = this.f49754d;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 7) | (i11 << 25);
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = (i13 >>> 6) | (i14 << 26);
        return i14 ^ ((((i10 ^ i12) ^ ((i11 >>> 6) | (i13 << 26))) ^ i15) ^ ((i13 >>> 17) | (i14 << 15)));
    }

    private int h() {
        int[] iArr = this.f49755e;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 3) | (i11 << 29);
        int i13 = (i10 >>> 11) | (i11 << 21);
        int i14 = (i10 >>> 13) | (i11 << 19);
        int i15 = (i10 >>> 17) | (i11 << 15);
        int i16 = (i10 >>> 18) | (i11 << 14);
        int i17 = (i10 >>> 26) | (i11 << 6);
        int i18 = (i10 >>> 27) | (i11 << 5);
        int i19 = iArr[2];
        int i20 = (i11 >>> 8) | (i19 << 24);
        int i21 = (i11 >>> 16) | (i19 << 16);
        int i22 = (i11 >>> 24) | (i19 << 8);
        int i23 = (i11 >>> 27) | (i19 << 5);
        int i24 = (i11 >>> 29) | (i19 << 3);
        int i25 = iArr[3];
        return (((((((i25 ^ (((i10 ^ i17) ^ i22) ^ ((i19 >>> 27) | (i25 << 5)))) ^ (i12 & ((i19 >>> 3) | (i25 << 29)))) ^ (i13 & i14)) ^ (i15 & i16)) ^ (i18 & i23)) ^ (i20 & i21)) ^ (i24 & ((i19 >>> 1) | (i25 << 31)))) ^ (((i19 >>> 4) | (i25 << 28)) & ((i19 >>> 20) | (i25 << 12)));
    }

    private void i() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f49756f = f();
            this.f49755e = l(this.f49755e, (h() ^ this.f49754d[0]) ^ this.f49756f);
            this.f49754d = l(this.f49754d, g() ^ this.f49756f);
        }
        this.f49758h = true;
    }

    private void j() {
        int f10 = f();
        this.f49756f = f10;
        byte[] bArr = this.f49753c;
        bArr[0] = (byte) f10;
        bArr[1] = (byte) (f10 >> 8);
        bArr[2] = (byte) (f10 >> 16);
        bArr[3] = (byte) (f10 >> 24);
        this.f49755e = l(this.f49755e, h() ^ this.f49754d[0]);
        this.f49754d = l(this.f49754d, g());
    }

    private void k(byte[] bArr, byte[] bArr2) {
        bArr2[12] = -1;
        bArr2[13] = -1;
        bArr2[14] = -1;
        bArr2[15] = -1;
        this.f49751a = bArr;
        this.f49752b = bArr2;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f49755e;
            if (i10 < iArr.length) {
                byte[] bArr3 = this.f49751a;
                int i12 = i11 + 3;
                int i13 = i11 + 2;
                int i14 = i11 + 1;
                iArr[i10] = (bArr3[i11] & 255) | (bArr3[i12] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr3[i13] << 16) & 16711680) | ((bArr3[i14] << 8) & 65280);
                int[] iArr2 = this.f49754d;
                byte[] bArr4 = this.f49752b;
                iArr2[i10] = (bArr4[i11] & 255) | (bArr4[i12] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr4[i13] << 16) & 16711680) | ((bArr4[i14] << 8) & 65280);
                i11 += 4;
                i10++;
            } else {
                return;
            }
        }
    }

    private int[] l(int[] iArr, int i10) {
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = i10;
        return iArr;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10 == null || a10.length != 12) {
                throw new IllegalArgumentException("Grain-128  requires exactly 12 bytes of IV");
            } else if (v1Var.b() instanceof n1) {
                n1 n1Var = (n1) v1Var.b();
                this.f49752b = new byte[n1Var.a().length];
                this.f49751a = new byte[n1Var.a().length];
                this.f49754d = new int[4];
                this.f49755e = new int[4];
                this.f49753c = new byte[4];
                System.arraycopy(a10, 0, this.f49752b, 0, a10.length);
                System.arraycopy(n1Var.a(), 0, this.f49751a, 0, n1Var.a().length);
                reset();
            } else {
                throw new IllegalArgumentException("Grain-128 Init parameters must include a key");
            }
        } else {
            throw new IllegalArgumentException("Grain-128 Init parameters must include an IV");
        }
    }

    public String b() {
        return "Grain-128";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        if (!this.f49758h) {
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
        if (this.f49758h) {
            return (byte) (b10 ^ d());
        }
        throw new IllegalStateException(b() + " not initialised");
    }

    public void reset() {
        this.f49757g = 4;
        k(this.f49751a, this.f49752b);
        i();
    }
}
