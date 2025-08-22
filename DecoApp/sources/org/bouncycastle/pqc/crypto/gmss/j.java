package org.bouncycastle.pqc.crypto.gmss;

import ap.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.encoders.h;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private s f101372a;

    /* renamed from: b  reason: collision with root package name */
    private int f101373b;

    /* renamed from: c  reason: collision with root package name */
    private int f101374c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f101375d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f101376e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f101377f;

    /* renamed from: g  reason: collision with root package name */
    private int f101378g;

    /* renamed from: h  reason: collision with root package name */
    private a f101379h;

    /* renamed from: i  reason: collision with root package name */
    private int f101380i;

    /* renamed from: j  reason: collision with root package name */
    private int f101381j;

    /* renamed from: k  reason: collision with root package name */
    private int f101382k;

    /* renamed from: l  reason: collision with root package name */
    private int f101383l;

    /* renamed from: m  reason: collision with root package name */
    private int f101384m;

    /* renamed from: n  reason: collision with root package name */
    private int f101385n;

    /* renamed from: o  reason: collision with root package name */
    private long f101386o;

    /* renamed from: p  reason: collision with root package name */
    private long f101387p;

    /* renamed from: q  reason: collision with root package name */
    private int f101388q;

    /* renamed from: r  reason: collision with root package name */
    private int f101389r;

    /* renamed from: s  reason: collision with root package name */
    private int f101390s;

    /* renamed from: t  reason: collision with root package name */
    private byte[] f101391t;

    public j(s sVar, int i10, int i11) {
        this.f101372a = sVar;
        this.f101379h = new a(sVar);
        int e10 = this.f101372a.e();
        this.f101373b = e10;
        this.f101378g = i10;
        this.f101390s = i11;
        this.f101381j = (1 << i10) - 1;
        this.f101380i = (int) Math.ceil(((double) (e10 << 3)) / ((double) i10));
    }

    public j(s sVar, byte[][] bArr, int[] iArr) {
        this.f101372a = sVar;
        this.f101379h = new a(sVar);
        this.f101384m = iArr[0];
        this.f101383l = iArr[1];
        this.f101385n = iArr[2];
        this.f101382k = iArr[3];
        this.f101388q = iArr[4];
        this.f101374c = iArr[5];
        this.f101390s = iArr[6];
        this.f101378g = iArr[7];
        this.f101389r = iArr[8];
        int e10 = this.f101372a.e();
        this.f101373b = e10;
        int i10 = this.f101378g;
        this.f101381j = (1 << i10) - 1;
        this.f101380i = (int) Math.ceil(((double) (e10 << 3)) / ((double) i10));
        this.f101375d = bArr[0];
        this.f101391t = bArr[1];
        this.f101376e = bArr[2];
        this.f101377f = bArr[3];
        byte[] bArr2 = bArr[4];
        this.f101386o = (((long) (bArr2[1] & 255)) << 8) | ((long) (bArr2[0] & 255)) | (((long) (bArr2[2] & 255)) << 16) | (((long) (bArr2[3] & 255)) << 24) | (((long) (bArr2[4] & 255)) << 32) | (((long) (bArr2[5] & 255)) << 40) | (((long) (bArr2[6] & 255)) << 48) | (((long) (bArr2[7] & 255)) << 56);
        this.f101387p = ((long) (bArr2[8] & 255)) | (((long) (bArr2[9] & 255)) << 8) | (((long) (bArr2[10] & 255)) << 16) | (((long) (bArr2[11] & 255)) << 24) | (((long) (bArr2[12] & 255)) << 32) | (((long) (bArr2[13] & 255)) << 40) | (((long) (bArr2[14] & 255)) << 48) | (((long) (bArr2[15] & 255)) << 56);
    }

    private void g() {
        long j10;
        int i10;
        int i11 = this.f101378g;
        if (8 % i11 == 0) {
            int i12 = this.f101383l;
            if (i12 == 0) {
                this.f101375d = this.f101379h.c(this.f101391t);
                int i13 = this.f101385n;
                if (i13 < this.f101373b) {
                    byte[] bArr = this.f101376e;
                    byte b10 = bArr[i13];
                    this.f101383l = this.f101381j & b10;
                    bArr[i13] = (byte) (b10 >>> this.f101378g);
                } else {
                    int i14 = this.f101389r;
                    this.f101383l = this.f101381j & i14;
                    this.f101389r = i14 >>> this.f101378g;
                }
            } else if (i12 > 0) {
                s sVar = this.f101372a;
                byte[] bArr2 = this.f101375d;
                sVar.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.f101372a.e()];
                this.f101375d = bArr3;
                this.f101372a.doFinal(bArr3, 0);
                this.f101383l--;
            }
            if (this.f101383l == 0) {
                byte[] bArr4 = this.f101375d;
                byte[] bArr5 = this.f101377f;
                int i15 = this.f101384m;
                int i16 = this.f101373b;
                System.arraycopy(bArr4, 0, bArr5, i15 * i16, i16);
                int i17 = this.f101384m + 1;
                this.f101384m = i17;
                if (i17 % (8 / this.f101378g) == 0) {
                    this.f101385n++;
                    return;
                }
                return;
            }
            return;
        }
        if (i11 < 8) {
            int i18 = this.f101383l;
            if (i18 == 0) {
                int i19 = this.f101384m;
                if (i19 % 8 == 0 && this.f101385n < (i10 = this.f101373b)) {
                    this.f101387p = 0;
                    if (i19 < ((i10 / i11) << 3)) {
                        for (int i20 = 0; i20 < this.f101378g; i20++) {
                            long j11 = this.f101387p;
                            byte[] bArr6 = this.f101376e;
                            int i21 = this.f101385n;
                            this.f101387p = j11 ^ ((long) ((bArr6[i21] & 255) << (i20 << 3)));
                            this.f101385n = i21 + 1;
                        }
                    } else {
                        for (int i22 = 0; i22 < this.f101373b % this.f101378g; i22++) {
                            long j12 = this.f101387p;
                            byte[] bArr7 = this.f101376e;
                            int i23 = this.f101385n;
                            this.f101387p = j12 ^ ((long) ((bArr7[i23] & 255) << (i22 << 3)));
                            this.f101385n = i23 + 1;
                        }
                    }
                }
                if (this.f101384m == this.f101380i) {
                    this.f101387p = (long) this.f101389r;
                }
                this.f101383l = (int) (this.f101387p & ((long) this.f101381j));
                this.f101375d = this.f101379h.c(this.f101391t);
            } else if (i18 > 0) {
                s sVar2 = this.f101372a;
                byte[] bArr8 = this.f101375d;
                sVar2.update(bArr8, 0, bArr8.length);
                byte[] bArr9 = new byte[this.f101372a.e()];
                this.f101375d = bArr9;
                this.f101372a.doFinal(bArr9, 0);
                this.f101383l--;
            }
            if (this.f101383l == 0) {
                byte[] bArr10 = this.f101375d;
                byte[] bArr11 = this.f101377f;
                int i24 = this.f101384m;
                int i25 = this.f101373b;
                System.arraycopy(bArr10, 0, bArr11, i24 * i25, i25);
                this.f101387p >>>= this.f101378g;
            } else {
                return;
            }
        } else if (i11 < 57) {
            long j13 = this.f101386o;
            if (j13 == 0) {
                this.f101387p = 0;
                this.f101385n = 0;
                int i26 = this.f101382k;
                int i27 = i26 % 8;
                int i28 = i26 >>> 3;
                int i29 = this.f101373b;
                if (i28 < i29) {
                    if (i26 <= (i29 << 3) - i11) {
                        int i30 = i26 + i11;
                        this.f101382k = i30;
                        i29 = (i30 + 7) >>> 3;
                    } else {
                        this.f101382k = i26 + i11;
                    }
                    while (true) {
                        j10 = this.f101387p;
                        if (i28 >= i29) {
                            break;
                        }
                        int i31 = this.f101385n;
                        this.f101387p = j10 ^ ((long) ((this.f101376e[i28] & 255) << (i31 << 3)));
                        this.f101385n = i31 + 1;
                        i28++;
                    }
                    long j14 = j10 >>> i27;
                    this.f101387p = j14;
                    this.f101386o = j14 & ((long) this.f101381j);
                } else {
                    int i32 = this.f101389r;
                    this.f101386o = (long) (this.f101381j & i32);
                    this.f101389r = i32 >>> i11;
                }
                this.f101375d = this.f101379h.c(this.f101391t);
            } else if (j13 > 0) {
                s sVar3 = this.f101372a;
                byte[] bArr12 = this.f101375d;
                sVar3.update(bArr12, 0, bArr12.length);
                byte[] bArr13 = new byte[this.f101372a.e()];
                this.f101375d = bArr13;
                this.f101372a.doFinal(bArr13, 0);
                this.f101386o--;
            }
            if (this.f101386o == 0) {
                byte[] bArr14 = this.f101375d;
                byte[] bArr15 = this.f101377f;
                int i33 = this.f101384m;
                int i34 = this.f101373b;
                System.arraycopy(bArr14, 0, bArr15, i33 * i34, i34);
            } else {
                return;
            }
        } else {
            return;
        }
        this.f101384m++;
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

    public byte[] b() {
        return this.f101377f;
    }

    public byte[][] c() {
        int[] iArr = new int[2];
        iArr[1] = this.f101373b;
        iArr[0] = 5;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        bArr[0] = this.f101375d;
        bArr[1] = this.f101391t;
        bArr[2] = this.f101376e;
        bArr[3] = this.f101377f;
        bArr[4] = e();
        return bArr;
    }

    public int[] d() {
        return new int[]{this.f101384m, this.f101383l, this.f101385n, this.f101382k, this.f101388q, this.f101374c, this.f101390s, this.f101378g, this.f101389r};
    }

    public byte[] e() {
        long j10 = this.f101386o;
        long j11 = this.f101387p;
        return new byte[]{(byte) ((int) (j10 & 255)), (byte) ((int) ((j10 >> 8) & 255)), (byte) ((int) ((j10 >> 16) & 255)), (byte) ((int) ((j10 >> 24) & 255)), (byte) ((int) ((j10 >> 32) & 255)), (byte) ((int) ((j10 >> 40) & 255)), (byte) ((int) ((j10 >> 48) & 255)), (byte) ((int) ((j10 >> 56) & 255)), (byte) ((int) (j11 & 255)), (byte) ((int) ((j11 >> 8) & 255)), (byte) ((int) ((j11 >> 16) & 255)), (byte) ((int) ((j11 >> 24) & 255)), (byte) ((int) ((j11 >> 32) & 255)), (byte) ((int) ((j11 >> 40) & 255)), (byte) ((int) ((j11 >> 48) & 255)), (byte) ((int) ((j11 >> 56) & 255))};
    }

    public void f(byte[] bArr, byte[] bArr2) {
        int i10;
        int i11;
        byte[] bArr3 = bArr2;
        this.f101376e = new byte[this.f101373b];
        this.f101372a.update(bArr3, 0, bArr3.length);
        byte[] bArr4 = new byte[this.f101372a.e()];
        this.f101376e = bArr4;
        this.f101372a.doFinal(bArr4, 0);
        int i12 = this.f101373b;
        byte[] bArr5 = new byte[i12];
        System.arraycopy(this.f101376e, 0, bArr5, 0, i12);
        int a10 = a((this.f101380i << this.f101378g) + 1);
        int i13 = this.f101378g;
        int i14 = 8;
        if (8 % i13 == 0) {
            int i15 = 8 / i13;
            i10 = 0;
            for (int i16 = 0; i16 < this.f101373b; i16++) {
                for (int i17 = 0; i17 < i15; i17++) {
                    byte b10 = bArr5[i16];
                    i10 += this.f101381j & b10;
                    bArr5[i16] = (byte) (b10 >>> this.f101378g);
                }
            }
            int i18 = (this.f101380i << this.f101378g) - i10;
            this.f101389r = i18;
            int i19 = 0;
            while (i19 < a10) {
                i10 += this.f101381j & i18;
                int i20 = this.f101378g;
                i18 >>>= i20;
                i19 += i20;
            }
        } else if (i13 < 8) {
            int i21 = this.f101373b / i13;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            while (i22 < i21) {
                long j10 = 0;
                for (int i25 = 0; i25 < this.f101378g; i25++) {
                    j10 ^= (long) ((bArr5[i23] & 255) << (i25 << 3));
                    i23++;
                }
                int i26 = 0;
                while (i26 < i14) {
                    i24 += (int) (((long) this.f101381j) & j10);
                    j10 >>>= this.f101378g;
                    i26++;
                    i21 = i21;
                    i14 = 8;
                }
                int i27 = i21;
                i22++;
                i14 = 8;
            }
            int i28 = this.f101373b % this.f101378g;
            long j11 = 0;
            for (int i29 = 0; i29 < i28; i29++) {
                j11 ^= (long) ((bArr5[i23] & 255) << (i29 << 3));
                i23++;
            }
            int i30 = i28 << 3;
            int i31 = 0;
            while (i31 < i30) {
                i24 += (int) (((long) this.f101381j) & j11);
                int i32 = this.f101378g;
                j11 >>>= i32;
                i31 += i32;
            }
            int i33 = (this.f101380i << this.f101378g) - i24;
            this.f101389r = i33;
            int i34 = 0;
            int i35 = i24;
            while (i34 < a10) {
                i35 = i10 + (this.f101381j & i33);
                int i36 = this.f101378g;
                i33 >>>= i36;
                i34 += i36;
            }
        } else if (i13 < 57) {
            int i37 = 0;
            int i38 = 0;
            while (true) {
                i11 = this.f101373b;
                int i39 = this.f101378g;
                if (i37 > (i11 << 3) - i39) {
                    break;
                }
                int i40 = i37 % 8;
                i37 += i39;
                int i41 = (i37 + 7) >>> 3;
                int i42 = 0;
                long j12 = 0;
                for (int i43 = i37 >>> 3; i43 < i41; i43++) {
                    j12 ^= (long) ((bArr5[i43] & 255) << (i42 << 3));
                    i42++;
                }
                i38 = (int) (((long) i38) + ((j12 >>> i40) & ((long) this.f101381j)));
            }
            int i44 = i37 >>> 3;
            if (i44 < i11) {
                int i45 = i37 % 8;
                int i46 = 0;
                long j13 = 0;
                while (i44 < this.f101373b) {
                    j13 ^= (long) ((bArr5[i44] & 255) << (i46 << 3));
                    i46++;
                    i44++;
                }
                i38 = (int) (((long) i38) + ((j13 >>> i45) & ((long) this.f101381j)));
            }
            int i47 = (this.f101380i << this.f101378g) - i38;
            this.f101389r = i47;
            int i48 = 0;
            int i49 = i38;
            while (i48 < a10) {
                i49 = i10 + (this.f101381j & i47);
                int i50 = this.f101378g;
                i47 >>>= i50;
                i48 += i50;
            }
        } else {
            i10 = 0;
        }
        int ceil = this.f101380i + ((int) Math.ceil(((double) a10) / ((double) this.f101378g)));
        this.f101374c = ceil;
        this.f101388q = (int) Math.ceil(((double) (ceil + i10)) / ((double) (1 << this.f101390s)));
        int i51 = this.f101374c;
        int i52 = this.f101373b;
        this.f101377f = new byte[(i51 * i52)];
        this.f101384m = 0;
        this.f101383l = 0;
        this.f101385n = 0;
        this.f101386o = 0;
        this.f101382k = 0;
        this.f101375d = new byte[i52];
        byte[] bArr6 = new byte[i52];
        this.f101391t = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, i52);
    }

    public boolean h() {
        for (int i10 = 0; i10 < this.f101388q; i10++) {
            if (this.f101384m < this.f101374c) {
                g();
            }
            if (this.f101384m == this.f101374c) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str = "" + this.f101387p + "  ";
        int[] d10 = d();
        int[] iArr = new int[2];
        iArr[1] = this.f101373b;
        iArr[0] = 5;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        byte[][] c10 = c();
        for (int i10 = 0; i10 < 9; i10++) {
            str = str + d10[i10] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        for (int i11 = 0; i11 < 5; i11++) {
            str = str + new String(h.h(c10[i11])) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        return str;
    }
}
