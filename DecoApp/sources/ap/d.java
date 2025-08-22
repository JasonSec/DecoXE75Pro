package ap;

import org.bouncycastle.crypto.s;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private s f98627a;

    /* renamed from: b  reason: collision with root package name */
    private int f98628b;

    /* renamed from: c  reason: collision with root package name */
    private int f98629c;

    /* renamed from: d  reason: collision with root package name */
    private byte[][] f98630d;

    /* renamed from: e  reason: collision with root package name */
    private int f98631e;

    /* renamed from: f  reason: collision with root package name */
    private a f98632f;

    /* renamed from: g  reason: collision with root package name */
    private int f98633g;

    /* renamed from: h  reason: collision with root package name */
    private int f98634h;

    public d(byte[] bArr, s sVar, int i10) {
        this.f98631e = i10;
        this.f98627a = sVar;
        this.f98632f = new a(sVar);
        int e10 = this.f98627a.e();
        this.f98628b = e10;
        int i11 = (((e10 << 3) + i10) - 1) / i10;
        this.f98633g = i11;
        int a10 = a((i11 << i10) + 1);
        this.f98634h = a10;
        int i12 = this.f98633g + (((a10 + i10) - 1) / i10);
        this.f98629c = i12;
        this.f98630d = new byte[i12][];
        int i13 = this.f98628b;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, 0, bArr2, 0, i13);
        for (int i14 = 0; i14 < this.f98629c; i14++) {
            this.f98630d[i14] = this.f98632f.c(bArr2);
        }
    }

    private void e(int i10, int i11, byte[] bArr, int i12) {
        if (i11 < 1) {
            System.arraycopy(this.f98630d[i10], 0, bArr, i12, this.f98628b);
            return;
        }
        this.f98627a.update(this.f98630d[i10], 0, this.f98628b);
        while (true) {
            this.f98627a.doFinal(bArr, i12);
            i11--;
            if (i11 > 0) {
                this.f98627a.update(bArr, i12, this.f98628b);
            } else {
                return;
            }
        }
    }

    public int a(int i10) {
        int i11 = 1;
        int i12 = 2;
        while (i12 < i10) {
            i12 <<= 1;
            i11++;
        }
        return i11;
    }

    public byte[][] b() {
        return this.f98630d;
    }

    public byte[] c() {
        int i10 = this.f98629c * this.f98628b;
        byte[] bArr = new byte[i10];
        int i11 = (1 << this.f98631e) - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f98629c; i13++) {
            e(i13, i11, bArr, i12);
            i12 += this.f98628b;
        }
        this.f98627a.update(bArr, 0, i10);
        byte[] bArr2 = new byte[this.f98628b];
        this.f98627a.doFinal(bArr2, 0);
        return bArr2;
    }

    public byte[] d(byte[] bArr) {
        int i10;
        byte[] bArr2 = bArr;
        int i11 = this.f98629c;
        int i12 = this.f98628b;
        byte[] bArr3 = new byte[(i11 * i12)];
        byte[] bArr4 = new byte[i12];
        int i13 = 0;
        this.f98627a.update(bArr2, 0, bArr2.length);
        this.f98627a.doFinal(bArr4, 0);
        int i14 = this.f98631e;
        int i15 = 8;
        if (8 % i14 == 0) {
            int i16 = 8 / i14;
            int i17 = (1 << i14) - 1;
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 0; i20 < i12; i20++) {
                for (int i21 = 0; i21 < i16; i21++) {
                    byte b10 = bArr4[i20] & i17;
                    i18 += b10;
                    e(i19, b10, bArr3, this.f98628b * i19);
                    bArr4[i20] = (byte) (bArr4[i20] >>> this.f98631e);
                    i19++;
                }
            }
            int i22 = (this.f98633g << this.f98631e) - i18;
            while (i13 < this.f98634h) {
                e(i19, i22 & i17, bArr3, this.f98628b * i19);
                int i23 = this.f98631e;
                i22 >>>= i23;
                i19++;
                i13 += i23;
            }
        } else if (i14 < 8) {
            int i24 = this.f98628b / i14;
            int i25 = (1 << i14) - 1;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            while (i26 < i24) {
                long j10 = 0;
                for (int i30 = 0; i30 < this.f98631e; i30++) {
                    j10 ^= (long) ((bArr4[i27] & 255) << (i30 << 3));
                    i27++;
                }
                int i31 = 0;
                long j11 = j10;
                while (i31 < i15) {
                    int i32 = ((int) j11) & i25;
                    i29 += i32;
                    e(i28, i32, bArr3, this.f98628b * i28);
                    j11 >>>= this.f98631e;
                    i28++;
                    i31++;
                    i15 = 8;
                }
                i26++;
                i15 = 8;
            }
            int i33 = this.f98628b % this.f98631e;
            long j12 = 0;
            for (int i34 = 0; i34 < i33; i34++) {
                j12 ^= (long) ((bArr4[i27] & 255) << (i34 << 3));
                i27++;
            }
            int i35 = i33 << 3;
            int i36 = 0;
            while (i36 < i35) {
                int i37 = ((int) j12) & i25;
                i29 += i37;
                e(i28, i37, bArr3, this.f98628b * i28);
                int i38 = this.f98631e;
                j12 >>>= i38;
                i28++;
                i36 += i38;
            }
            int i39 = (this.f98633g << this.f98631e) - i29;
            while (i13 < this.f98634h) {
                e(i28, i39 & i25, bArr3, this.f98628b * i28);
                int i40 = this.f98631e;
                i39 >>>= i40;
                i28++;
                i13 += i40;
            }
        } else if (i14 < 57) {
            int i41 = this.f98628b;
            int i42 = (i41 << 3) - i14;
            int i43 = (1 << i14) - 1;
            byte[] bArr5 = new byte[i41];
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            while (i44 <= i42) {
                int i47 = i44 >>> 3;
                int i48 = i44 % 8;
                i44 += this.f98631e;
                int i49 = (i44 + 7) >>> 3;
                int i50 = i13;
                long j13 = 0;
                while (i47 < i49) {
                    j13 ^= (long) ((bArr4[i47] & 255) << (i50 << 3));
                    i50++;
                    i47++;
                    bArr4 = bArr4;
                    i42 = i42;
                }
                byte[] bArr6 = bArr4;
                int i51 = i42;
                long j14 = (j13 >>> i48) & ((long) i43);
                i46 = (int) (((long) i46) + j14);
                System.arraycopy(this.f98630d[i45], 0, bArr5, 0, this.f98628b);
                while (j14 > 0) {
                    this.f98627a.update(bArr5, 0, i41);
                    this.f98627a.doFinal(bArr5, 0);
                    j14--;
                }
                int i52 = this.f98628b;
                System.arraycopy(bArr5, 0, bArr3, i45 * i52, i52);
                i45++;
                bArr4 = bArr6;
                i42 = i51;
                i13 = 0;
            }
            byte[] bArr7 = bArr4;
            int i53 = i44 >>> 3;
            if (i53 < this.f98628b) {
                int i54 = i44 % 8;
                int i55 = 0;
                long j15 = 0;
                while (true) {
                    i10 = this.f98628b;
                    if (i53 >= i10) {
                        break;
                    }
                    j15 ^= (long) ((bArr7[i53] & 255) << (i55 << 3));
                    i55++;
                    i53++;
                }
                long j16 = (j15 >>> i54) & ((long) i43);
                i46 = (int) (((long) i46) + j16);
                System.arraycopy(this.f98630d[i45], 0, bArr5, 0, i10);
                while (j16 > 0) {
                    this.f98627a.update(bArr5, 0, i41);
                    this.f98627a.doFinal(bArr5, 0);
                    j16--;
                }
                int i56 = this.f98628b;
                System.arraycopy(bArr5, 0, bArr3, i45 * i56, i56);
                i45++;
            }
            int i57 = (this.f98633g << this.f98631e) - i46;
            int i58 = 0;
            while (i58 < this.f98634h) {
                System.arraycopy(this.f98630d[i45], 0, bArr5, 0, this.f98628b);
                for (long j17 = (long) (i57 & i43); j17 > 0; j17--) {
                    this.f98627a.update(bArr5, 0, i41);
                    this.f98627a.doFinal(bArr5, 0);
                }
                int i59 = this.f98628b;
                System.arraycopy(bArr5, 0, bArr3, i45 * i59, i59);
                int i60 = this.f98631e;
                i57 >>>= i60;
                i45++;
                i58 += i60;
            }
        }
        return bArr3;
    }
}
