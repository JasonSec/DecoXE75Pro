package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class d0 implements k0 {

    /* renamed from: i  reason: collision with root package name */
    private static final int f49767i = 5;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f49768a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f49769b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f49770c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f49771d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f49772e;

    /* renamed from: f  reason: collision with root package name */
    private int f49773f;

    /* renamed from: g  reason: collision with root package name */
    private int f49774g = 2;

    /* renamed from: h  reason: collision with root package name */
    private boolean f49775h = false;

    private byte d() {
        if (this.f49774g > 1) {
            j();
            this.f49774g = 0;
        }
        byte[] bArr = this.f49770c;
        int i10 = this.f49774g;
        this.f49774g = i10 + 1;
        return bArr[i10];
    }

    private int f() {
        int[] iArr = this.f49772e;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 1) | (i11 << 15);
        int i13 = (i10 >>> 2) | (i11 << 14);
        int i14 = (i10 >>> 4) | (i11 << 12);
        int i15 = (i10 >>> 10) | (i11 << 6);
        int i16 = iArr[2];
        int i17 = (i11 >>> 15) | (i16 << 1);
        int i18 = iArr[3];
        int i19 = (i16 >>> 11) | (i18 << 5);
        int i20 = iArr[4];
        int i21 = (i18 >>> 8) | (i20 << 8);
        int i22 = (i20 << 1) | (i18 >>> 15);
        int[] iArr2 = this.f49771d;
        int i23 = iArr2[1];
        int i24 = (iArr2[0] >>> 3) | (i23 << 13);
        int i25 = iArr2[2];
        int i26 = (i23 >>> 9) | (i25 << 7);
        int i27 = (iArr2[3] << 2) | (i25 >>> 14);
        int i28 = iArr2[4];
        int i29 = (i26 ^ i22) ^ (i24 & i28);
        int i30 = i27 & i28;
        int i31 = i24 & i27;
        int i32 = i28 & i31;
        int i33 = i31 & i22;
        return (((((((((i22 & i30) ^ ((i33 ^ (i32 ^ (((i29 ^ i30) ^ (i28 & i22)) ^ ((i24 & i26) & i27)))) ^ ((i26 & i27) & i22))) ^ i12) ^ i13) ^ i14) ^ i15) ^ i17) ^ i19) ^ i21) & 65535;
    }

    private int g() {
        int[] iArr = this.f49771d;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = (i11 >>> 7) | (i12 << 9);
        int i14 = iArr[3];
        int i15 = iArr[4];
        return (((i15 << 2) | (i14 >>> 14)) ^ ((((i10 ^ ((i10 >>> 13) | (i11 << 3))) ^ i13) ^ ((i12 >>> 6) | (i14 << 10))) ^ ((i14 >>> 3) | (i15 << 13)))) & 65535;
    }

    private int h() {
        int[] iArr = this.f49772e;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = (i10 >>> 9) | (i11 << 7);
        int i13 = (i10 >>> 14) | (i11 << 2);
        int i14 = (i10 >>> 15) | (i11 << 1);
        int i15 = iArr[2];
        int i16 = (i11 >>> 5) | (i15 << 11);
        int i17 = (i11 >>> 12) | (i15 << 4);
        int i18 = iArr[3];
        int i19 = (i15 >>> 1) | (i18 << 15);
        int i20 = (i15 >>> 5) | (i18 << 11);
        int i21 = (i15 >>> 13) | (i18 << 3);
        int i22 = iArr[4];
        int i23 = (i18 >>> 4) | (i22 << 12);
        int i24 = (i18 >>> 12) | (i22 << 4);
        int i25 = (i22 << 1) | (i18 >>> 15);
        int i26 = i25 & i24;
        int i27 = i24 & i23;
        int i28 = ((((i10 ^ (((((((((((i18 >>> 14) | (i22 << 2)) ^ i24) ^ i23) ^ i21) ^ i20) ^ i19) ^ i17) ^ i16) ^ i13) ^ i12)) ^ i26) ^ (i20 & i19)) ^ (i14 & i12)) ^ (i27 & i21);
        int i29 = i19 & i17 & i16;
        return (((((((((i25 & i21) & i17) & i12) ^ (i28 ^ i29)) ^ ((i27 & i20) & i19)) ^ ((i26 & i16) & i14)) ^ (((i26 & i23) & i21) & i20)) ^ ((i29 & i14) & i12)) ^ (((((i23 & i21) & i20) & i19) & i17) & i16)) & 65535;
    }

    private void i() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f49773f = f();
            this.f49772e = l(this.f49772e, (h() ^ this.f49771d[0]) ^ this.f49773f);
            this.f49771d = l(this.f49771d, g() ^ this.f49773f);
        }
        this.f49775h = true;
    }

    private void j() {
        int f10 = f();
        this.f49773f = f10;
        byte[] bArr = this.f49770c;
        bArr[0] = (byte) f10;
        bArr[1] = (byte) (f10 >> 8);
        this.f49772e = l(this.f49772e, h() ^ this.f49771d[0]);
        this.f49771d = l(this.f49771d, g());
    }

    private void k(byte[] bArr, byte[] bArr2) {
        bArr2[8] = -1;
        bArr2[9] = -1;
        this.f49768a = bArr;
        this.f49769b = bArr2;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f49772e;
            if (i10 < iArr.length) {
                byte[] bArr3 = this.f49768a;
                int i12 = i11 + 1;
                iArr[i10] = ((bArr3[i11] & 255) | (bArr3[i12] << 8)) & 65535;
                int[] iArr2 = this.f49771d;
                byte[] bArr4 = this.f49769b;
                iArr2[i10] = ((bArr4[i11] & 255) | (bArr4[i12] << 8)) & 65535;
                i11 += 2;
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
        iArr[3] = iArr[4];
        iArr[4] = i10;
        return iArr;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10 == null || a10.length != 8) {
                throw new IllegalArgumentException("Grain v1 requires exactly 8 bytes of IV");
            } else if (v1Var.b() instanceof n1) {
                n1 n1Var = (n1) v1Var.b();
                this.f49769b = new byte[n1Var.a().length];
                this.f49768a = new byte[n1Var.a().length];
                this.f49771d = new int[5];
                this.f49772e = new int[5];
                this.f49770c = new byte[2];
                System.arraycopy(a10, 0, this.f49769b, 0, a10.length);
                System.arraycopy(n1Var.a(), 0, this.f49768a, 0, n1Var.a().length);
                reset();
            } else {
                throw new IllegalArgumentException("Grain v1 Init parameters must include a key");
            }
        } else {
            throw new IllegalArgumentException("Grain v1 Init parameters must include an IV");
        }
    }

    public String b() {
        return "Grain v1";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        if (!this.f49775h) {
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
        if (this.f49775h) {
            return (byte) (b10 ^ d());
        }
        throw new IllegalStateException(b() + " not initialised");
    }

    public void reset() {
        this.f49774g = 2;
        k(this.f49768a, this.f49769b);
        i();
    }
}
