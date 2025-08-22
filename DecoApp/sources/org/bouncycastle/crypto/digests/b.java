package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class b implements v {

    /* renamed from: s  reason: collision with root package name */
    private static final int[] f34211s = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};

    /* renamed from: t  reason: collision with root package name */
    private static final byte[][] f34212t = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND}, new byte[]{BinaryMemcacheOpcodes.APPEND, 10, 4, 8, 9, BinaryMemcacheOpcodes.PREPEND, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, BinaryMemcacheOpcodes.PREPEND, 13, 10, BinaryMemcacheOpcodes.APPEND, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, BinaryMemcacheOpcodes.APPEND, 2, 6, 5, 10, 4, 0, BinaryMemcacheOpcodes.PREPEND, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 1, 9}, new byte[]{12, 5, 1, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, BinaryMemcacheOpcodes.APPEND, 12, 1, 3, 9, 5, 0, BinaryMemcacheOpcodes.PREPEND, 4, 8, 6, 2, 10}, new byte[]{6, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, BinaryMemcacheOpcodes.PREPEND, 11, 9, BinaryMemcacheOpcodes.APPEND, 3, 12, 13, 0}};

    /* renamed from: u  reason: collision with root package name */
    private static final int f34213u = 10;

    /* renamed from: v  reason: collision with root package name */
    private static final int f34214v = 64;

    /* renamed from: a  reason: collision with root package name */
    private int f34215a;

    /* renamed from: b  reason: collision with root package name */
    private int f34216b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f34217c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f34218d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f34219e;

    /* renamed from: f  reason: collision with root package name */
    private int f34220f;

    /* renamed from: g  reason: collision with root package name */
    private int f34221g;

    /* renamed from: h  reason: collision with root package name */
    private int f34222h;

    /* renamed from: i  reason: collision with root package name */
    private long f34223i;

    /* renamed from: j  reason: collision with root package name */
    private int f34224j;

    /* renamed from: k  reason: collision with root package name */
    private int f34225k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f34226l;

    /* renamed from: m  reason: collision with root package name */
    private int f34227m;

    /* renamed from: n  reason: collision with root package name */
    private int[] f34228n;

    /* renamed from: o  reason: collision with root package name */
    private int[] f34229o;

    /* renamed from: p  reason: collision with root package name */
    private int f34230p;

    /* renamed from: q  reason: collision with root package name */
    private int f34231q;

    /* renamed from: r  reason: collision with root package name */
    private int f34232r;

    public b() {
        this(256);
    }

    public b(int i10) {
        this.f34215a = 32;
        this.f34216b = 0;
        this.f34217c = null;
        this.f34218d = null;
        this.f34219e = null;
        this.f34220f = 1;
        this.f34221g = 1;
        this.f34222h = 0;
        this.f34223i = 0;
        this.f34224j = 0;
        this.f34225k = 0;
        this.f34226l = null;
        this.f34227m = 0;
        this.f34228n = new int[16];
        this.f34229o = null;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34232r = 0;
        if (i10 < 8 || i10 > 256 || i10 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2s digest bit length must be a multiple of 8 and not greater than 256");
        }
        this.f34215a = i10 / 8;
        j((byte[]) null, (byte[]) null, (byte[]) null);
    }

    b(int i10, int i11, long j10) {
        this.f34216b = 0;
        this.f34217c = null;
        this.f34218d = null;
        this.f34219e = null;
        this.f34226l = null;
        this.f34227m = 0;
        this.f34228n = new int[16];
        this.f34229o = null;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34232r = 0;
        this.f34215a = i10;
        this.f34223i = j10;
        this.f34220f = 0;
        this.f34221g = 0;
        this.f34222h = i11;
        this.f34225k = i11;
        this.f34224j = 0;
        j((byte[]) null, (byte[]) null, (byte[]) null);
    }

    b(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, long j10) {
        this.f34216b = 0;
        this.f34217c = null;
        this.f34218d = null;
        this.f34219e = null;
        this.f34220f = 1;
        this.f34221g = 1;
        this.f34222h = 0;
        this.f34224j = 0;
        this.f34225k = 0;
        this.f34226l = null;
        this.f34227m = 0;
        this.f34228n = new int[16];
        this.f34229o = null;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34232r = 0;
        this.f34215a = i10;
        this.f34223i = j10;
        j(bArr2, bArr3, bArr);
    }

    public b(b bVar) {
        this.f34215a = 32;
        this.f34216b = 0;
        this.f34217c = null;
        this.f34218d = null;
        this.f34219e = null;
        this.f34220f = 1;
        this.f34221g = 1;
        this.f34222h = 0;
        this.f34223i = 0;
        this.f34224j = 0;
        this.f34225k = 0;
        this.f34226l = null;
        this.f34227m = 0;
        this.f34228n = new int[16];
        this.f34229o = null;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34232r = 0;
        this.f34227m = bVar.f34227m;
        this.f34226l = a.p(bVar.f34226l);
        this.f34216b = bVar.f34216b;
        this.f34219e = a.p(bVar.f34219e);
        this.f34215a = bVar.f34215a;
        this.f34228n = a.s(this.f34228n);
        this.f34229o = a.s(bVar.f34229o);
        this.f34230p = bVar.f34230p;
        this.f34231q = bVar.f34231q;
        this.f34232r = bVar.f34232r;
        this.f34217c = a.p(bVar.f34217c);
        this.f34218d = a.p(bVar.f34218d);
        this.f34220f = bVar.f34220f;
        this.f34221g = bVar.f34221g;
        this.f34222h = bVar.f34222h;
        this.f34223i = bVar.f34223i;
        this.f34224j = bVar.f34224j;
        this.f34225k = bVar.f34225k;
    }

    public b(byte[] bArr) {
        this.f34215a = 32;
        this.f34216b = 0;
        this.f34217c = null;
        this.f34218d = null;
        this.f34219e = null;
        this.f34220f = 1;
        this.f34221g = 1;
        this.f34222h = 0;
        this.f34223i = 0;
        this.f34224j = 0;
        this.f34225k = 0;
        this.f34226l = null;
        this.f34227m = 0;
        this.f34228n = new int[16];
        this.f34229o = null;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34232r = 0;
        j((byte[]) null, (byte[]) null, bArr);
    }

    public b(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3) {
        this.f34215a = 32;
        this.f34216b = 0;
        this.f34217c = null;
        this.f34218d = null;
        this.f34219e = null;
        this.f34220f = 1;
        this.f34221g = 1;
        this.f34222h = 0;
        this.f34223i = 0;
        this.f34224j = 0;
        this.f34225k = 0;
        this.f34226l = null;
        this.f34227m = 0;
        this.f34228n = new int[16];
        this.f34229o = null;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34232r = 0;
        if (i10 < 1 || i10 > 32) {
            throw new IllegalArgumentException("Invalid digest length (required: 1 - 32)");
        }
        this.f34215a = i10;
        j(bArr2, bArr3, bArr);
    }

    private void a(int i10, int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.f34228n;
        int i16 = iArr[i12] + iArr[i13] + i10;
        iArr[i12] = i16;
        iArr[i15] = l(iArr[i15] ^ i16, 16);
        int[] iArr2 = this.f34228n;
        int i17 = iArr2[i14] + iArr2[i15];
        iArr2[i14] = i17;
        iArr2[i13] = l(i17 ^ iArr2[i13], 12);
        int[] iArr3 = this.f34228n;
        int i18 = iArr3[i12] + iArr3[i13] + i11;
        iArr3[i12] = i18;
        iArr3[i15] = l(iArr3[i15] ^ i18, 8);
        int[] iArr4 = this.f34228n;
        int i19 = iArr4[i14] + iArr4[i15];
        iArr4[i14] = i19;
        iArr4[i13] = l(i19 ^ iArr4[i13], 7);
    }

    private void i(byte[] bArr, int i10) {
        k();
        int[] iArr = new int[16];
        int i11 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            iArr[i12] = o.r(bArr, (i12 * 4) + i10);
        }
        for (int i13 = 0; i13 < 10; i13++) {
            byte[][] bArr2 = f34212t;
            byte[] bArr3 = bArr2[i13];
            a(iArr[bArr3[0]], iArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i13];
            a(iArr[bArr4[2]], iArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i13];
            a(iArr[bArr5[4]], iArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i13];
            a(iArr[bArr6[6]], iArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i13];
            a(iArr[bArr7[8]], iArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i13];
            a(iArr[bArr8[10]], iArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i13];
            a(iArr[bArr9[12]], iArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i13];
            a(iArr[bArr10[14]], iArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            int[] iArr2 = this.f34229o;
            if (i11 < iArr2.length) {
                int i14 = iArr2[i11];
                int[] iArr3 = this.f34228n;
                iArr2[i11] = (i14 ^ iArr3[i11]) ^ iArr3[i11 + 8];
                i11++;
            } else {
                return;
            }
        }
    }

    private void j(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f34226l = new byte[64];
        if (bArr3 != null && bArr3.length > 0) {
            if (bArr3.length <= 32) {
                byte[] bArr4 = new byte[bArr3.length];
                this.f34219e = bArr4;
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                this.f34216b = bArr3.length;
                System.arraycopy(bArr3, 0, this.f34226l, 0, bArr3.length);
                this.f34227m = 64;
            } else {
                throw new IllegalArgumentException("Keys > 32 bytes are not supported");
            }
        }
        if (this.f34229o == null) {
            int[] iArr = new int[8];
            this.f34229o = iArr;
            int[] iArr2 = f34211s;
            iArr[0] = iArr2[0] ^ ((this.f34215a | (this.f34216b << 8)) | ((this.f34220f << 16) | (this.f34221g << 24)));
            iArr[1] = iArr2[1] ^ this.f34222h;
            long j10 = this.f34223i;
            iArr[2] = ((int) j10) ^ iArr2[2];
            int i10 = iArr2[3];
            iArr[3] = ((((int) (j10 >> 32)) | (this.f34224j << 16)) | (this.f34225k << 24)) ^ i10;
            iArr[4] = iArr2[4];
            iArr[5] = iArr2[5];
            if (bArr != null) {
                if (bArr.length == 8) {
                    byte[] bArr5 = new byte[8];
                    this.f34217c = bArr5;
                    System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
                    int[] iArr3 = this.f34229o;
                    iArr3[4] = iArr3[4] ^ o.r(bArr, 0);
                    int[] iArr4 = this.f34229o;
                    iArr4[5] = o.r(bArr, 4) ^ iArr4[5];
                } else {
                    throw new IllegalArgumentException("Salt length must be exactly 8 bytes");
                }
            }
            int[] iArr5 = this.f34229o;
            iArr5[6] = iArr2[6];
            iArr5[7] = iArr2[7];
            if (bArr2 == null) {
                return;
            }
            if (bArr2.length == 8) {
                byte[] bArr6 = new byte[8];
                this.f34218d = bArr6;
                System.arraycopy(bArr2, 0, bArr6, 0, bArr2.length);
                int[] iArr6 = this.f34229o;
                iArr6[6] = iArr6[6] ^ o.r(bArr2, 0);
                int[] iArr7 = this.f34229o;
                iArr7[7] = o.r(bArr2, 4) ^ iArr7[7];
                return;
            }
            throw new IllegalArgumentException("Personalization length must be exactly 8 bytes");
        }
    }

    private void k() {
        int[] iArr = this.f34229o;
        System.arraycopy(iArr, 0, this.f34228n, 0, iArr.length);
        int[] iArr2 = f34211s;
        System.arraycopy(iArr2, 0, this.f34228n, this.f34229o.length, 4);
        int[] iArr3 = this.f34228n;
        iArr3[12] = this.f34230p ^ iArr2[4];
        iArr3[13] = this.f34231q ^ iArr2[5];
        iArr3[14] = this.f34232r ^ iArr2[6];
        iArr3[15] = iArr2[7];
    }

    private int l(int i10, int i11) {
        return (i10 << (32 - i11)) | (i10 >>> i11);
    }

    public String b() {
        return "BLAKE2s";
    }

    public void c() {
        byte[] bArr = this.f34219e;
        if (bArr != null) {
            a.d0(bArr, (byte) 0);
            a.d0(this.f34226l, (byte) 0);
        }
    }

    public void d() {
        byte[] bArr = this.f34217c;
        if (bArr != null) {
            a.d0(bArr, (byte) 0);
        }
    }

    public int doFinal(byte[] bArr, int i10) {
        int[] iArr;
        int i11;
        this.f34232r = -1;
        int i12 = this.f34230p;
        int i13 = this.f34227m;
        int i14 = i12 + i13;
        this.f34230p = i14;
        if (i14 < 0 && i13 > (-i14)) {
            this.f34231q++;
        }
        i(this.f34226l, 0);
        a.d0(this.f34226l, (byte) 0);
        a.h0(this.f34228n, 0);
        int i15 = 0;
        while (true) {
            iArr = this.f34229o;
            if (i15 >= iArr.length || (i11 = i15 * 4) >= this.f34215a) {
                a.h0(iArr, 0);
                reset();
            } else {
                byte[] p10 = o.p(iArr[i15]);
                int i16 = this.f34215a;
                if (i11 < i16 - 4) {
                    System.arraycopy(p10, 0, bArr, i11 + i10, 4);
                } else {
                    System.arraycopy(p10, 0, bArr, i10 + i11, i16 - i11);
                }
                i15++;
            }
        }
        a.h0(iArr, 0);
        reset();
        return this.f34215a;
    }

    public int e() {
        return this.f34215a;
    }

    public int h() {
        return 64;
    }

    public void reset() {
        this.f34227m = 0;
        this.f34232r = 0;
        this.f34230p = 0;
        this.f34231q = 0;
        this.f34229o = null;
        a.d0(this.f34226l, (byte) 0);
        byte[] bArr = this.f34219e;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.f34226l, 0, bArr.length);
            this.f34227m = 64;
        }
        j(this.f34217c, this.f34218d, this.f34219e);
    }

    public void update(byte b10) {
        int i10 = this.f34227m;
        if (64 - i10 == 0) {
            int i11 = this.f34230p + 64;
            this.f34230p = i11;
            if (i11 == 0) {
                this.f34231q++;
            }
            i(this.f34226l, 0);
            a.d0(this.f34226l, (byte) 0);
            this.f34226l[0] = b10;
            this.f34227m = 1;
            return;
        }
        this.f34226l[i10] = b10;
        this.f34227m = i10 + 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void update(byte[] r5, int r6, int r7) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x005b
            if (r7 != 0) goto L_0x0005
            goto L_0x005b
        L_0x0005:
            int r0 = r4.f34227m
            r1 = 0
            if (r0 == 0) goto L_0x0039
            int r2 = 64 - r0
            if (r2 >= r7) goto L_0x002e
            byte[] r3 = r4.f34226l
            java.lang.System.arraycopy(r5, r6, r3, r0, r2)
            int r0 = r4.f34230p
            int r0 = r0 + 64
            r4.f34230p = r0
            if (r0 != 0) goto L_0x0021
            int r0 = r4.f34231q
            int r0 = r0 + 1
            r4.f34231q = r0
        L_0x0021:
            byte[] r0 = r4.f34226l
            r4.i(r0, r1)
            r4.f34227m = r1
            byte[] r0 = r4.f34226l
            org.bouncycastle.util.a.d0(r0, r1)
            goto L_0x003a
        L_0x002e:
            byte[] r1 = r4.f34226l
            java.lang.System.arraycopy(r5, r6, r1, r0, r7)
        L_0x0033:
            int r5 = r4.f34227m
            int r5 = r5 + r7
            r4.f34227m = r5
            return
        L_0x0039:
            r2 = r1
        L_0x003a:
            int r7 = r7 + r6
            int r0 = r7 + -64
            int r6 = r6 + r2
        L_0x003e:
            if (r6 >= r0) goto L_0x0054
            int r2 = r4.f34230p
            int r2 = r2 + 64
            r4.f34230p = r2
            if (r2 != 0) goto L_0x004e
            int r2 = r4.f34231q
            int r2 = r2 + 1
            r4.f34231q = r2
        L_0x004e:
            r4.i(r5, r6)
            int r6 = r6 + 64
            goto L_0x003e
        L_0x0054:
            byte[] r0 = r4.f34226l
            int r7 = r7 - r6
            java.lang.System.arraycopy(r5, r6, r0, r1, r7)
            goto L_0x0033
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.digests.b.update(byte[], int, int):void");
    }
}
