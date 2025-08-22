package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.sphincs.l;
import org.bouncycastle.util.o;
import zo.f;

public class g implements f {

    /* renamed from: a  reason: collision with root package name */
    private final a f101806a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f101807b;

    public g(s sVar, s sVar2) {
        if (sVar.e() != 32) {
            throw new IllegalArgumentException("n-digest needs to produce 32 bytes of output");
        } else if (sVar2.e() == 64) {
            this.f101806a = new a(sVar, sVar2);
        } else {
            throw new IllegalArgumentException("2n-digest needs to produce 64 bytes of output");
        }
    }

    static void e(a aVar, byte[] bArr, byte[] bArr2, int i10, l.a aVar2, byte[] bArr3, byte[] bArr4, int i11) {
        l.a aVar3 = aVar2;
        l.a aVar4 = new l.a(aVar3);
        byte[] bArr5 = new byte[2048];
        byte[] bArr6 = new byte[1024];
        byte[] bArr7 = new byte[68608];
        aVar4.f101815c = 0;
        while (true) {
            long j10 = aVar4.f101815c;
            if (j10 >= 32) {
                break;
            }
            k.a(aVar, bArr6, (int) (j10 * 32), bArr3, aVar4);
            aVar4.f101815c++;
        }
        a aVar5 = aVar;
        m mVar = new m();
        aVar4.f101815c = 0;
        while (true) {
            long j11 = aVar4.f101815c;
            if (j11 >= 32) {
                break;
            }
            mVar.d(aVar, bArr7, (int) (67 * j11 * 32), bArr6, (int) (j11 * 32), bArr4, 0);
            aVar4.f101815c++;
            a aVar6 = aVar;
        }
        aVar4.f101815c = 0;
        while (true) {
            long j12 = aVar4.f101815c;
            if (j12 >= 32) {
                break;
            }
            l.b(aVar, bArr5, (int) ((j12 * 32) + 1024), bArr7, (int) (j12 * 67 * 32), bArr4, 0);
            aVar4.f101815c++;
        }
        int i12 = 0;
        for (int i13 = 32; i13 > 0; i13 >>>= 1) {
            for (int i14 = 0; i14 < i13; i14 += 2) {
                aVar.c(bArr5, ((i13 >>> 1) * 32) + ((i14 >>> 1) * 32), bArr5, (i13 * 32) + (i14 * 32), bArr4, (i12 + 7) * 2 * 32);
            }
            i12++;
        }
        int i15 = (int) aVar3.f101815c;
        int i16 = i11;
        for (int i17 = 0; i17 < i16; i17++) {
            System.arraycopy(bArr5, ((32 >>> i17) * 32) + (((i15 >>> i17) ^ 1) * 32), bArr2, i10 + (i17 * 32), 32);
        }
        System.arraycopy(bArr5, 32, bArr, 0, 32);
    }

    static void g(a aVar, byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if ((i10 & 1) != 0) {
            for (int i13 = 0; i13 < 32; i13++) {
                bArr5[i13 + 32] = bArr2[i13];
            }
            for (int i14 = 0; i14 < 32; i14++) {
                bArr5[i14] = bArr3[i11 + i14];
            }
        } else {
            for (int i15 = 0; i15 < 32; i15++) {
                bArr5[i15] = bArr2[i15];
            }
            for (int i16 = 0; i16 < 32; i16++) {
                bArr5[i16 + 32] = bArr3[i11 + i16];
            }
        }
        int i17 = i11 + 32;
        int i18 = 0;
        int i19 = i10;
        while (i18 < i12 - 1) {
            int i20 = i19 >>> 1;
            if ((i20 & 1) != 0) {
                aVar.c(bArr5, 32, bArr5, 0, bArr4, (i18 + 7) * 2 * 32);
                for (int i21 = 0; i21 < 32; i21++) {
                    bArr5[i21] = bArr3[i17 + i21];
                }
            } else {
                aVar.c(bArr5, 0, bArr5, 0, bArr4, (i18 + 7) * 2 * 32);
                for (int i22 = 0; i22 < 32; i22++) {
                    bArr5[i22 + 32] = bArr3[i17 + i22];
                }
            }
            i17 += 32;
            i18++;
            i19 = i20;
        }
        aVar.c(bArr, 0, bArr5, 0, bArr4, ((i12 + 7) - 1) * 2 * 32);
    }

    private void i(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 != i11; i12++) {
            bArr[i10 + i12] = 0;
        }
    }

    public void a(boolean z10, k kVar) {
        if (!z10) {
            this.f101807b = ((j) kVar).g();
        } else if (kVar instanceof w1) {
            this.f101807b = ((i) ((w1) kVar).a()).g();
        } else {
            this.f101807b = ((i) kVar).g();
        }
    }

    public byte[] b(byte[] bArr) {
        return f(this.f101806a, bArr, this.f101807b);
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        return h(this.f101806a, bArr, bArr2, this.f101807b);
    }

    /* access modifiers changed from: package-private */
    public byte[] f(a aVar, byte[] bArr, byte[] bArr2) {
        a aVar2 = aVar;
        byte[] bArr3 = bArr;
        byte[] bArr4 = new byte[41000];
        byte[] bArr5 = new byte[32];
        byte[] bArr6 = new byte[64];
        long[] jArr = new long[8];
        byte[] bArr7 = new byte[32];
        byte[] bArr8 = new byte[32];
        byte[] bArr9 = new byte[1024];
        byte[] bArr10 = new byte[1088];
        for (int i10 = 0; i10 < 1088; i10++) {
            bArr10[i10] = bArr2[i10];
        }
        System.arraycopy(bArr10, 1056, bArr4, 40968, 32);
        s a10 = aVar.a();
        byte[] bArr11 = new byte[a10.e()];
        a10.update(bArr4, 40968, 32);
        a10.update(bArr3, 0, bArr3.length);
        a10.doFinal(bArr11, 0);
        i(bArr4, 40968, 32);
        for (int i11 = 0; i11 != 8; i11++) {
            jArr[i11] = o.v(bArr11, i11 * 8);
        }
        long j10 = jArr[0] & 1152921504606846975L;
        System.arraycopy(bArr11, 16, bArr5, 0, 32);
        System.arraycopy(bArr5, 0, bArr4, 39912, 32);
        l.a aVar3 = new l.a();
        aVar3.f101813a = 11;
        byte[] bArr12 = bArr10;
        aVar3.f101814b = 0;
        aVar3.f101815c = 0;
        System.arraycopy(bArr12, 32, bArr4, 39944, 1024);
        byte[] bArr13 = bArr12;
        byte[] bArr14 = bArr9;
        byte[] bArr15 = bArr8;
        byte[] bArr16 = bArr7;
        l.c(aVar, bArr4, 40968, 5, bArr13, aVar3, bArr4, 39944);
        s a11 = aVar.a();
        a11.update(bArr4, 39912, 1088);
        a11.update(bArr3, 0, bArr3.length);
        a11.doFinal(bArr6, 0);
        l.a aVar4 = new l.a();
        aVar4.f101813a = 12;
        aVar4.f101815c = (long) ((int) (j10 & 31));
        aVar4.f101814b = j10 >>> 5;
        for (int i12 = 0; i12 < 32; i12++) {
            bArr4[i12] = bArr5[i12];
        }
        byte[] bArr17 = bArr13;
        byte[] bArr18 = bArr14;
        System.arraycopy(bArr17, 32, bArr18, 0, 1024);
        for (int i13 = 0; i13 < 8; i13++) {
            bArr4[32 + i13] = (byte) ((int) ((j10 >>> (i13 * 8)) & 255));
        }
        byte[] bArr19 = bArr15;
        k.a(aVar2, bArr19, 0, bArr17, aVar4);
        new b();
        byte[] bArr20 = bArr19;
        byte[] bArr21 = bArr17;
        m mVar = new m();
        int b10 = 40 + b.b(aVar, bArr4, 40, bArr16, bArr19, bArr18, bArr6);
        int i14 = 0;
        for (int i15 = 12; i14 < i15; i15 = 12) {
            aVar4.f101813a = i14;
            byte[] bArr22 = bArr21;
            k.a(aVar2, bArr20, 0, bArr22, aVar4);
            byte[] bArr23 = bArr4;
            byte[] bArr24 = bArr22;
            int i16 = b10;
            byte[] bArr25 = bArr18;
            mVar.e(aVar, bArr23, b10, bArr16, bArr20, bArr25);
            int i17 = i16 + 2144;
            e(aVar, bArr16, bArr23, i17, aVar4, bArr24, bArr25, 5);
            b10 = i17 + 160;
            long j11 = aVar4.f101814b;
            aVar4.f101815c = (long) ((int) (j11 & 31));
            aVar4.f101814b = j11 >>> 5;
            i14++;
            bArr21 = bArr24;
            bArr18 = bArr18;
        }
        i(bArr21, 0, 1088);
        return bArr4;
    }

    /* access modifiers changed from: package-private */
    public boolean h(a aVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = bArr;
        byte[] bArr5 = bArr2;
        byte[] bArr6 = new byte[2144];
        byte[] bArr7 = new byte[32];
        byte[] bArr8 = new byte[32];
        byte[] bArr9 = new byte[41000];
        byte[] bArr10 = new byte[1056];
        if (bArr5.length == 41000) {
            byte[] bArr11 = new byte[64];
            for (int i10 = 0; i10 < 1056; i10++) {
                bArr10[i10] = bArr3[i10];
            }
            byte[] bArr12 = new byte[32];
            for (int i11 = 0; i11 < 32; i11++) {
                bArr12[i11] = bArr5[i11];
            }
            System.arraycopy(bArr5, 0, bArr9, 0, 41000);
            s a10 = aVar.a();
            a10.update(bArr12, 0, 32);
            a10.update(bArr10, 0, 1056);
            a10.update(bArr4, 0, bArr4.length);
            a10.doFinal(bArr11, 0);
            long j10 = 0;
            for (int i12 = 0; i12 < 8; i12++) {
                j10 ^= ((long) (bArr9[32 + i12] & 255)) << (i12 * 8);
            }
            new b();
            b.c(aVar, bArr8, bArr9, 40, bArr10, bArr11);
            m mVar = new m();
            int i13 = 0;
            int i14 = 13352;
            while (i13 < 12) {
                byte[] bArr13 = bArr10;
                mVar.f(aVar, bArr6, bArr9, i14, bArr8, bArr10);
                int i15 = i14 + 2144;
                l.b(aVar, bArr7, 0, bArr6, 0, bArr13, 0);
                byte[] bArr14 = bArr9;
                byte[] bArr15 = bArr8;
                byte[] bArr16 = bArr7;
                g(aVar, bArr8, bArr7, (int) (31 & j10), bArr14, i15, bArr13, 5);
                j10 >>= 5;
                i14 = i15 + 160;
                i13++;
                bArr9 = bArr14;
                bArr10 = bArr13;
            }
            byte[] bArr17 = bArr10;
            byte[] bArr18 = bArr8;
            boolean z10 = true;
            for (int i16 = 0; i16 < 32; i16++) {
                if (bArr18[i16] != bArr17[i16 + 1024]) {
                    z10 = false;
                }
            }
            return z10;
        }
        throw new IllegalArgumentException("signature wrong size");
    }
}
