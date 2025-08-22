package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class k0 extends l {

    /* renamed from: i  reason: collision with root package name */
    private static final int f34384i = 32;

    /* renamed from: j  reason: collision with root package name */
    private static final int f34385j = 16;

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f34386k = new int[64];

    /* renamed from: e  reason: collision with root package name */
    private int[] f34387e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    private int[] f34388f = new int[16];

    /* renamed from: g  reason: collision with root package name */
    private int f34389g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f34390h = new int[68];

    static {
        int i10;
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            f34386k[i11] = (2043430169 >>> (32 - i11)) | (2043430169 << i11);
            i11++;
        }
        for (i10 = 16; i10 < 64; i10++) {
            int i12 = i10 % 32;
            f34386k[i10] = (2055708042 >>> (32 - i12)) | (2055708042 << i12);
        }
    }

    public k0() {
        reset();
    }

    public k0(k0 k0Var) {
        super((l) k0Var);
        u(k0Var);
    }

    private int o(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int p(int i10, int i11, int i12) {
        return (i10 & i12) | (i10 & i11) | (i11 & i12);
    }

    private int q(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int r(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int s(int i10) {
        return (i10 ^ ((i10 << 9) | (i10 >>> 23))) ^ ((i10 << 17) | (i10 >>> 15));
    }

    private int t(int i10) {
        return (i10 ^ ((i10 << 15) | (i10 >>> 17))) ^ ((i10 << 23) | (i10 >>> 9));
    }

    private void u(k0 k0Var) {
        int[] iArr = k0Var.f34387e;
        int[] iArr2 = this.f34387e;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = k0Var.f34388f;
        int[] iArr4 = this.f34388f;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.f34389g = k0Var.f34389g;
    }

    public String b() {
        return "SM3";
    }

    public m copy() {
        return new k0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        o.j(this.f34387e, bArr, i10);
        reset();
        return 32;
    }

    public int e() {
        return 32;
    }

    public void i(m mVar) {
        k0 k0Var = (k0) mVar;
        super.c(k0Var);
        u(k0Var);
    }

    /* access modifiers changed from: protected */
    public void l() {
        int i10;
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            this.f34390h[i11] = this.f34388f[i11];
            i11++;
        }
        for (int i12 = 16; i12 < 68; i12++) {
            int[] iArr = this.f34390h;
            int i13 = iArr[i12 - 3];
            int i14 = iArr[i12 - 13];
            iArr[i12] = (t(((i13 >>> 17) | (i13 << 15)) ^ (iArr[i12 - 16] ^ iArr[i12 - 9])) ^ ((i14 >>> 25) | (i14 << 7))) ^ this.f34390h[i12 - 6];
        }
        int[] iArr2 = this.f34387e;
        int i15 = iArr2[0];
        int i16 = iArr2[1];
        int i17 = iArr2[2];
        int i18 = iArr2[3];
        int i19 = iArr2[4];
        int i20 = iArr2[5];
        int i21 = iArr2[6];
        int i22 = iArr2[7];
        int i23 = 0;
        int i24 = i21;
        for (i10 = 16; i23 < i10; i10 = 16) {
            int i25 = (i15 << 12) | (i15 >>> 20);
            int i26 = i25 + i19 + f34386k[i23];
            int i27 = (i26 << 7) | (i26 >>> 25);
            int[] iArr3 = this.f34390h;
            int i28 = iArr3[i23];
            int i29 = (i16 << 9) | (i16 >>> 23);
            int i30 = (i20 << 19) | (i20 >>> 13);
            i23++;
            i20 = i19;
            i19 = s(q(i19, i20, i24) + i22 + i27 + i28);
            i18 = i17;
            i17 = i29;
            i22 = i24;
            i24 = i30;
            i16 = i15;
            i15 = o(i15, i16, i17) + i18 + (i27 ^ i25) + (i28 ^ iArr3[i23 + 4]);
        }
        int i31 = i22;
        int i32 = i19;
        int i33 = i24;
        int i34 = i18;
        int i35 = i17;
        int i36 = i16;
        int i37 = i15;
        int i38 = 16;
        while (i38 < 64) {
            int i39 = (i37 << 12) | (i37 >>> 20);
            int i40 = i39 + i32 + f34386k[i38];
            int i41 = (i40 << 7) | (i40 >>> 25);
            int[] iArr4 = this.f34390h;
            int i42 = iArr4[i38];
            int i43 = (i20 << 19) | (i20 >>> 13);
            i38++;
            i20 = i32;
            i32 = s(r(i32, i20, i33) + i31 + i41 + i42);
            i34 = i35;
            i35 = (i36 >>> 23) | (i36 << 9);
            i36 = i37;
            i37 = p(i37, i36, i35) + i34 + (i41 ^ i39) + (i42 ^ iArr4[i38 + 4]);
            int i44 = i43;
            i31 = i33;
            i33 = i44;
        }
        int[] iArr5 = this.f34387e;
        iArr5[0] = i37 ^ iArr5[0];
        iArr5[1] = iArr5[1] ^ i36;
        iArr5[2] = iArr5[2] ^ i35;
        iArr5[3] = iArr5[3] ^ i34;
        iArr5[4] = iArr5[4] ^ i32;
        iArr5[5] = iArr5[5] ^ i20;
        iArr5[6] = i33 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i31;
        this.f34389g = 0;
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        int i10 = this.f34389g;
        if (i10 > 14) {
            this.f34388f[i10] = 0;
            this.f34389g = i10 + 1;
            l();
        }
        while (true) {
            int i11 = this.f34389g;
            if (i11 < 14) {
                this.f34388f[i11] = 0;
                this.f34389g = i11 + 1;
            } else {
                int[] iArr = this.f34388f;
                int i12 = i11 + 1;
                iArr[i11] = (int) (j10 >>> 32);
                this.f34389g = i12 + 1;
                iArr[i12] = (int) j10;
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i12 + 1] & 255) | ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16) | ((bArr[i12] & 255) << 8);
        int[] iArr = this.f34388f;
        int i14 = this.f34389g;
        iArr[i14] = i13;
        int i15 = i14 + 1;
        this.f34389g = i15;
        if (i15 >= 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        int[] iArr = this.f34387e;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.f34389g = 0;
    }
}
