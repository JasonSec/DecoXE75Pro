package org.bouncycastle.crypto.digests;

import java.lang.reflect.Array;
import org.bouncycastle.crypto.engines.z;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.x1;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.a;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class h implements v, m {

    /* renamed from: s  reason: collision with root package name */
    private static final int f34340s = 32;

    /* renamed from: t  reason: collision with root package name */
    private static final byte[] f34341t = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};

    /* renamed from: a  reason: collision with root package name */
    private byte[] f34342a = new byte[32];

    /* renamed from: b  reason: collision with root package name */
    private byte[] f34343b = new byte[32];

    /* renamed from: c  reason: collision with root package name */
    private byte[] f34344c = new byte[32];

    /* renamed from: d  reason: collision with root package name */
    private byte[] f34345d = new byte[32];

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f34346e = ((byte[][]) Array.newInstance(Byte.TYPE, new int[]{4, 32}));

    /* renamed from: f  reason: collision with root package name */
    private byte[] f34347f = new byte[32];

    /* renamed from: g  reason: collision with root package name */
    private int f34348g;

    /* renamed from: h  reason: collision with root package name */
    private long f34349h;

    /* renamed from: i  reason: collision with root package name */
    private f f34350i = new z();

    /* renamed from: j  reason: collision with root package name */
    private byte[] f34351j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f34352k = new byte[32];

    /* renamed from: l  reason: collision with root package name */
    byte[] f34353l = new byte[8];

    /* renamed from: m  reason: collision with root package name */
    short[] f34354m = new short[16];

    /* renamed from: n  reason: collision with root package name */
    short[] f34355n = new short[16];

    /* renamed from: o  reason: collision with root package name */
    byte[] f34356o = new byte[32];

    /* renamed from: p  reason: collision with root package name */
    byte[] f34357p = new byte[32];

    /* renamed from: q  reason: collision with root package name */
    byte[] f34358q = new byte[32];

    /* renamed from: r  reason: collision with root package name */
    byte[] f34359r = new byte[32];

    public h() {
        byte[] i10 = z.i("D-A");
        this.f34351j = i10;
        this.f34350i.a(true, new x1((k) null, i10));
        reset();
    }

    public h(h hVar) {
        i(hVar);
    }

    public h(byte[] bArr) {
        byte[] p10 = a.p(bArr);
        this.f34351j = p10;
        this.f34350i.a(true, new x1((k) null, p10));
        reset();
    }

    private byte[] a(byte[] bArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f34353l[i10] = (byte) (bArr[i10] ^ bArr[i10 + 8]);
        }
        System.arraycopy(bArr, 8, bArr, 0, 24);
        System.arraycopy(this.f34353l, 0, bArr, 24, 8);
        return bArr;
    }

    private void c(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, int i11) {
        this.f34350i.a(true, new n1(bArr));
        this.f34350i.d(bArr3, i11, bArr2, i10);
    }

    private byte[] j(byte[] bArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            byte[] bArr2 = this.f34352k;
            int i11 = i10 * 4;
            bArr2[i11] = bArr[i10];
            bArr2[i11 + 1] = bArr[i10 + 8];
            bArr2[i11 + 2] = bArr[i10 + 16];
            bArr2[i11 + 3] = bArr[i10 + 24];
        }
        return this.f34352k;
    }

    private void k(byte[] bArr, short[] sArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int i11 = i10 * 2;
            sArr[i10] = (short) ((bArr[i11] & 255) | ((bArr[i11 + 1] << 8) & 65280));
        }
    }

    private void l(short[] sArr, byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            int i11 = i10 * 2;
            short s10 = sArr[i10];
            bArr[i11 + 1] = (byte) (s10 >> 8);
            bArr[i11] = (byte) s10;
        }
    }

    private void m() {
        o.F(this.f34349h * 8, this.f34343b, 0);
        while (this.f34348g != 0) {
            update((byte) 0);
        }
        o(this.f34343b, 0);
        o(this.f34345d, 0);
    }

    private void n(byte[] bArr) {
        k(bArr, this.f34354m);
        short[] sArr = this.f34355n;
        short[] sArr2 = this.f34354m;
        sArr[15] = (short) (((((sArr2[0] ^ sArr2[1]) ^ sArr2[2]) ^ sArr2[3]) ^ sArr2[12]) ^ sArr2[15]);
        System.arraycopy(sArr2, 1, sArr, 0, 15);
        l(this.f34355n, bArr);
    }

    private void p(byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f34345d;
            if (i10 != bArr2.length) {
                int i12 = (bArr2[i10] & 255) + (bArr[i10] & 255) + i11;
                bArr2[i10] = (byte) i12;
                i11 = i12 >>> 8;
                i10++;
            } else {
                return;
            }
        }
    }

    public String b() {
        return "GOST3411";
    }

    public m copy() {
        return new h(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        m();
        byte[] bArr2 = this.f34342a;
        System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
        reset();
        return 32;
    }

    public int e() {
        return 32;
    }

    public int h() {
        return 32;
    }

    public void i(m mVar) {
        h hVar = (h) mVar;
        byte[] bArr = hVar.f34351j;
        this.f34351j = bArr;
        this.f34350i.a(true, new x1((k) null, bArr));
        reset();
        byte[] bArr2 = hVar.f34342a;
        System.arraycopy(bArr2, 0, this.f34342a, 0, bArr2.length);
        byte[] bArr3 = hVar.f34343b;
        System.arraycopy(bArr3, 0, this.f34343b, 0, bArr3.length);
        byte[] bArr4 = hVar.f34344c;
        System.arraycopy(bArr4, 0, this.f34344c, 0, bArr4.length);
        byte[] bArr5 = hVar.f34345d;
        System.arraycopy(bArr5, 0, this.f34345d, 0, bArr5.length);
        byte[] bArr6 = hVar.f34346e[1];
        System.arraycopy(bArr6, 0, this.f34346e[1], 0, bArr6.length);
        byte[] bArr7 = hVar.f34346e[2];
        System.arraycopy(bArr7, 0, this.f34346e[2], 0, bArr7.length);
        byte[] bArr8 = hVar.f34346e[3];
        System.arraycopy(bArr8, 0, this.f34346e[3], 0, bArr8.length);
        byte[] bArr9 = hVar.f34347f;
        System.arraycopy(bArr9, 0, this.f34347f, 0, bArr9.length);
        this.f34348g = hVar.f34348g;
        this.f34349h = hVar.f34349h;
    }

    /* access modifiers changed from: protected */
    public void o(byte[] bArr, int i10) {
        System.arraycopy(bArr, i10, this.f34344c, 0, 32);
        System.arraycopy(this.f34342a, 0, this.f34357p, 0, 32);
        System.arraycopy(this.f34344c, 0, this.f34358q, 0, 32);
        for (int i11 = 0; i11 < 32; i11++) {
            this.f34359r[i11] = (byte) (this.f34357p[i11] ^ this.f34358q[i11]);
        }
        c(j(this.f34359r), this.f34356o, 0, this.f34342a, 0);
        for (int i12 = 1; i12 < 4; i12++) {
            byte[] a10 = a(this.f34357p);
            for (int i13 = 0; i13 < 32; i13++) {
                this.f34357p[i13] = (byte) (a10[i13] ^ this.f34346e[i12][i13]);
            }
            this.f34358q = a(a(this.f34358q));
            for (int i14 = 0; i14 < 32; i14++) {
                this.f34359r[i14] = (byte) (this.f34357p[i14] ^ this.f34358q[i14]);
            }
            int i15 = i12 * 8;
            c(j(this.f34359r), this.f34356o, i15, this.f34342a, i15);
        }
        for (int i16 = 0; i16 < 12; i16++) {
            n(this.f34356o);
        }
        for (int i17 = 0; i17 < 32; i17++) {
            byte[] bArr2 = this.f34356o;
            bArr2[i17] = (byte) (bArr2[i17] ^ this.f34344c[i17]);
        }
        n(this.f34356o);
        for (int i18 = 0; i18 < 32; i18++) {
            byte[] bArr3 = this.f34356o;
            bArr3[i18] = (byte) (this.f34342a[i18] ^ bArr3[i18]);
        }
        for (int i19 = 0; i19 < 61; i19++) {
            n(this.f34356o);
        }
        byte[] bArr4 = this.f34356o;
        byte[] bArr5 = this.f34342a;
        System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
    }

    public void reset() {
        this.f34349h = 0;
        this.f34348g = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f34342a;
            if (i10 >= bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f34343b;
            if (i11 >= bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.f34344c;
            if (i12 >= bArr3.length) {
                break;
            }
            bArr3[i12] = 0;
            i12++;
        }
        int i13 = 0;
        while (true) {
            byte[] bArr4 = this.f34346e[1];
            if (i13 >= bArr4.length) {
                break;
            }
            bArr4[i13] = 0;
            i13++;
        }
        int i14 = 0;
        while (true) {
            byte[] bArr5 = this.f34346e[3];
            if (i14 >= bArr5.length) {
                break;
            }
            bArr5[i14] = 0;
            i14++;
        }
        int i15 = 0;
        while (true) {
            byte[] bArr6 = this.f34345d;
            if (i15 >= bArr6.length) {
                break;
            }
            bArr6[i15] = 0;
            i15++;
        }
        int i16 = 0;
        while (true) {
            byte[] bArr7 = this.f34347f;
            if (i16 < bArr7.length) {
                bArr7[i16] = 0;
                i16++;
            } else {
                byte[] bArr8 = f34341t;
                System.arraycopy(bArr8, 0, this.f34346e[2], 0, bArr8.length);
                return;
            }
        }
    }

    public void update(byte b10) {
        byte[] bArr = this.f34347f;
        int i10 = this.f34348g;
        int i11 = i10 + 1;
        this.f34348g = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            p(bArr);
            o(this.f34347f, 0);
            this.f34348g = 0;
        }
        this.f34349h++;
    }

    public void update(byte[] bArr, int i10, int i11) {
        while (this.f34348g != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (true) {
            byte[] bArr2 = this.f34347f;
            if (i11 <= bArr2.length) {
                break;
            }
            System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
            p(this.f34347f);
            o(this.f34347f, 0);
            byte[] bArr3 = this.f34347f;
            i10 += bArr3.length;
            i11 -= bArr3.length;
            this.f34349h += (long) bArr3.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }
}
