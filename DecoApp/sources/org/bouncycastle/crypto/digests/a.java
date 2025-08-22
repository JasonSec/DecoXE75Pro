package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.l;
import org.bouncycastle.util.o;

public class a implements v {

    /* renamed from: m  reason: collision with root package name */
    private static final long[] f34184m = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};

    /* renamed from: n  reason: collision with root package name */
    private static final byte[][] f34185n = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND}, new byte[]{BinaryMemcacheOpcodes.APPEND, 10, 4, 8, 9, BinaryMemcacheOpcodes.PREPEND, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, BinaryMemcacheOpcodes.PREPEND, 13, 10, BinaryMemcacheOpcodes.APPEND, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, BinaryMemcacheOpcodes.APPEND, 2, 6, 5, 10, 4, 0, BinaryMemcacheOpcodes.PREPEND, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 1, 9}, new byte[]{12, 5, 1, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, BinaryMemcacheOpcodes.APPEND, 12, 1, 3, 9, 5, 0, BinaryMemcacheOpcodes.PREPEND, 4, 8, 6, 2, 10}, new byte[]{6, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, BinaryMemcacheOpcodes.PREPEND, 11, 9, BinaryMemcacheOpcodes.APPEND, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND}, new byte[]{BinaryMemcacheOpcodes.APPEND, 10, 4, 8, 9, BinaryMemcacheOpcodes.PREPEND, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};

    /* renamed from: o  reason: collision with root package name */
    private static int f34186o = 12;

    /* renamed from: p  reason: collision with root package name */
    private static final int f34187p = 128;

    /* renamed from: a  reason: collision with root package name */
    private int f34188a;

    /* renamed from: b  reason: collision with root package name */
    private int f34189b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f34190c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f34191d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f34192e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f34193f;

    /* renamed from: g  reason: collision with root package name */
    private int f34194g;

    /* renamed from: h  reason: collision with root package name */
    private long[] f34195h;

    /* renamed from: i  reason: collision with root package name */
    private long[] f34196i;

    /* renamed from: j  reason: collision with root package name */
    private long f34197j;

    /* renamed from: k  reason: collision with root package name */
    private long f34198k;

    /* renamed from: l  reason: collision with root package name */
    private long f34199l;

    public a() {
        this(512);
    }

    public a(int i10) {
        this.f34188a = 64;
        this.f34189b = 0;
        this.f34190c = null;
        this.f34191d = null;
        this.f34192e = null;
        this.f34193f = null;
        this.f34194g = 0;
        this.f34195h = new long[16];
        this.f34196i = null;
        this.f34197j = 0;
        this.f34198k = 0;
        this.f34199l = 0;
        if (i10 < 8 || i10 > 512 || i10 % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
        }
        this.f34193f = new byte[128];
        this.f34189b = 0;
        this.f34188a = i10 / 8;
        j();
    }

    public a(a aVar) {
        this.f34188a = 64;
        this.f34189b = 0;
        this.f34190c = null;
        this.f34191d = null;
        this.f34192e = null;
        this.f34193f = null;
        this.f34194g = 0;
        this.f34195h = new long[16];
        this.f34196i = null;
        this.f34197j = 0;
        this.f34198k = 0;
        this.f34199l = 0;
        this.f34194g = aVar.f34194g;
        this.f34193f = org.bouncycastle.util.a.p(aVar.f34193f);
        this.f34189b = aVar.f34189b;
        this.f34192e = org.bouncycastle.util.a.p(aVar.f34192e);
        this.f34188a = aVar.f34188a;
        this.f34196i = org.bouncycastle.util.a.t(aVar.f34196i);
        this.f34191d = org.bouncycastle.util.a.p(aVar.f34191d);
        this.f34190c = org.bouncycastle.util.a.p(aVar.f34190c);
        this.f34197j = aVar.f34197j;
        this.f34198k = aVar.f34198k;
        this.f34199l = aVar.f34199l;
    }

    public a(byte[] bArr) {
        this.f34188a = 64;
        this.f34189b = 0;
        this.f34190c = null;
        this.f34191d = null;
        this.f34192e = null;
        this.f34194g = 0;
        this.f34195h = new long[16];
        this.f34196i = null;
        this.f34197j = 0;
        this.f34198k = 0;
        this.f34199l = 0;
        this.f34193f = new byte[128];
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.f34192e = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            if (bArr.length <= 64) {
                this.f34189b = bArr.length;
                System.arraycopy(bArr, 0, this.f34193f, 0, bArr.length);
                this.f34194g = 128;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        this.f34188a = 64;
        j();
    }

    public a(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3) {
        this.f34188a = 64;
        this.f34189b = 0;
        this.f34190c = null;
        this.f34191d = null;
        this.f34192e = null;
        this.f34194g = 0;
        this.f34195h = new long[16];
        this.f34196i = null;
        this.f34197j = 0;
        this.f34198k = 0;
        this.f34199l = 0;
        this.f34193f = new byte[128];
        if (i10 < 1 || i10 > 64) {
            throw new IllegalArgumentException("Invalid digest length (required: 1 - 64)");
        }
        this.f34188a = i10;
        if (bArr2 != null) {
            if (bArr2.length == 16) {
                byte[] bArr4 = new byte[16];
                this.f34190c = bArr4;
                System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
            } else {
                throw new IllegalArgumentException("salt length must be exactly 16 bytes");
            }
        }
        if (bArr3 != null) {
            if (bArr3.length == 16) {
                byte[] bArr5 = new byte[16];
                this.f34191d = bArr5;
                System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
            } else {
                throw new IllegalArgumentException("personalization length must be exactly 16 bytes");
            }
        }
        if (bArr != null) {
            byte[] bArr6 = new byte[bArr.length];
            this.f34192e = bArr6;
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            if (bArr.length <= 64) {
                this.f34189b = bArr.length;
                System.arraycopy(bArr, 0, this.f34193f, 0, bArr.length);
                this.f34194g = 128;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        j();
    }

    private void a(long j10, long j11, int i10, int i11, int i12, int i13) {
        long[] jArr = this.f34195h;
        long j12 = jArr[i10] + jArr[i11] + j10;
        jArr[i10] = j12;
        jArr[i13] = l.f(jArr[i13] ^ j12, 32);
        long[] jArr2 = this.f34195h;
        long j13 = jArr2[i12] + jArr2[i13];
        jArr2[i12] = j13;
        jArr2[i11] = l.f(j13 ^ jArr2[i11], 24);
        long[] jArr3 = this.f34195h;
        long j14 = jArr3[i10] + jArr3[i11] + j11;
        jArr3[i10] = j14;
        jArr3[i13] = l.f(jArr3[i13] ^ j14, 16);
        long[] jArr4 = this.f34195h;
        long j15 = jArr4[i12] + jArr4[i13];
        jArr4[i12] = j15;
        jArr4[i11] = l.f(j15 ^ jArr4[i11], 63);
    }

    private void i(byte[] bArr, int i10) {
        k();
        long[] jArr = new long[16];
        int i11 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            jArr[i12] = o.v(bArr, (i12 * 8) + i10);
        }
        for (int i13 = 0; i13 < f34186o; i13++) {
            byte[][] bArr2 = f34185n;
            byte[] bArr3 = bArr2[i13];
            a(jArr[bArr3[0]], jArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i13];
            a(jArr[bArr4[2]], jArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i13];
            a(jArr[bArr5[4]], jArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i13];
            a(jArr[bArr6[6]], jArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i13];
            a(jArr[bArr7[8]], jArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i13];
            a(jArr[bArr8[10]], jArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i13];
            a(jArr[bArr9[12]], jArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i13];
            a(jArr[bArr10[14]], jArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.f34196i;
            if (i11 < jArr2.length) {
                long j10 = jArr2[i11];
                long[] jArr3 = this.f34195h;
                jArr2[i11] = (j10 ^ jArr3[i11]) ^ jArr3[i11 + 8];
                i11++;
            } else {
                return;
            }
        }
    }

    private void j() {
        if (this.f34196i == null) {
            long[] jArr = new long[8];
            this.f34196i = jArr;
            long[] jArr2 = f34184m;
            jArr[0] = jArr2[0] ^ ((long) ((this.f34188a | (this.f34189b << 8)) | 16842752));
            jArr[1] = jArr2[1];
            jArr[2] = jArr2[2];
            jArr[3] = jArr2[3];
            long j10 = jArr2[4];
            jArr[4] = j10;
            jArr[5] = jArr2[5];
            byte[] bArr = this.f34190c;
            if (bArr != null) {
                jArr[4] = j10 ^ o.v(bArr, 0);
                long[] jArr3 = this.f34196i;
                jArr3[5] = jArr3[5] ^ o.v(this.f34190c, 8);
            }
            long[] jArr4 = this.f34196i;
            long j11 = jArr2[6];
            jArr4[6] = j11;
            jArr4[7] = jArr2[7];
            byte[] bArr2 = this.f34191d;
            if (bArr2 != null) {
                jArr4[6] = o.v(bArr2, 0) ^ j11;
                long[] jArr5 = this.f34196i;
                jArr5[7] = jArr5[7] ^ o.v(this.f34191d, 8);
            }
        }
    }

    private void k() {
        long[] jArr = this.f34196i;
        System.arraycopy(jArr, 0, this.f34195h, 0, jArr.length);
        long[] jArr2 = f34184m;
        System.arraycopy(jArr2, 0, this.f34195h, this.f34196i.length, 4);
        long[] jArr3 = this.f34195h;
        jArr3[12] = this.f34197j ^ jArr2[4];
        jArr3[13] = this.f34198k ^ jArr2[5];
        jArr3[14] = this.f34199l ^ jArr2[6];
        jArr3[15] = jArr2[7];
    }

    public String b() {
        return "BLAKE2b";
    }

    public void c() {
        byte[] bArr = this.f34192e;
        if (bArr != null) {
            org.bouncycastle.util.a.d0(bArr, (byte) 0);
            org.bouncycastle.util.a.d0(this.f34193f, (byte) 0);
        }
    }

    public void d() {
        byte[] bArr = this.f34190c;
        if (bArr != null) {
            org.bouncycastle.util.a.d0(bArr, (byte) 0);
        }
    }

    public int doFinal(byte[] bArr, int i10) {
        long[] jArr;
        int i11;
        this.f34199l = -1;
        long j10 = this.f34197j;
        int i12 = this.f34194g;
        long j11 = j10 + ((long) i12);
        this.f34197j = j11;
        if (i12 > 0 && j11 == 0) {
            this.f34198k++;
        }
        i(this.f34193f, 0);
        org.bouncycastle.util.a.d0(this.f34193f, (byte) 0);
        org.bouncycastle.util.a.k0(this.f34195h, 0);
        int i13 = 0;
        while (true) {
            jArr = this.f34196i;
            if (i13 >= jArr.length || (i11 = i13 * 8) >= this.f34188a) {
                org.bouncycastle.util.a.k0(jArr, 0);
                reset();
            } else {
                byte[] I = o.I(jArr[i13]);
                int i14 = this.f34188a;
                if (i11 < i14 - 8) {
                    System.arraycopy(I, 0, bArr, i11 + i10, 8);
                } else {
                    System.arraycopy(I, 0, bArr, i10 + i11, i14 - i11);
                }
                i13++;
            }
        }
        org.bouncycastle.util.a.k0(jArr, 0);
        reset();
        return this.f34188a;
    }

    public int e() {
        return this.f34188a;
    }

    public int h() {
        return 128;
    }

    public void reset() {
        this.f34194g = 0;
        this.f34199l = 0;
        this.f34197j = 0;
        this.f34198k = 0;
        this.f34196i = null;
        org.bouncycastle.util.a.d0(this.f34193f, (byte) 0);
        byte[] bArr = this.f34192e;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.f34193f, 0, bArr.length);
            this.f34194g = 128;
        }
        j();
    }

    public void update(byte b10) {
        int i10 = this.f34194g;
        if (128 - i10 == 0) {
            long j10 = this.f34197j + 128;
            this.f34197j = j10;
            if (j10 == 0) {
                this.f34198k++;
            }
            i(this.f34193f, 0);
            org.bouncycastle.util.a.d0(this.f34193f, (byte) 0);
            this.f34193f[0] = b10;
            this.f34194g = 1;
            return;
        }
        this.f34193f[i10] = b10;
        this.f34194g = i10 + 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void update(byte[] r12, int r13, int r14) {
        /*
            r11 = this;
            if (r12 == 0) goto L_0x0061
            if (r14 != 0) goto L_0x0005
            goto L_0x0061
        L_0x0005:
            int r0 = r11.f34194g
            r1 = 1
            r3 = 0
            r5 = 128(0x80, double:6.32E-322)
            r7 = 0
            if (r0 == 0) goto L_0x003f
            int r8 = 128 - r0
            if (r8 >= r14) goto L_0x0034
            byte[] r9 = r11.f34193f
            java.lang.System.arraycopy(r12, r13, r9, r0, r8)
            long r9 = r11.f34197j
            long r9 = r9 + r5
            r11.f34197j = r9
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0027
            long r9 = r11.f34198k
            long r9 = r9 + r1
            r11.f34198k = r9
        L_0x0027:
            byte[] r0 = r11.f34193f
            r11.i(r0, r7)
            r11.f34194g = r7
            byte[] r0 = r11.f34193f
            org.bouncycastle.util.a.d0(r0, r7)
            goto L_0x0040
        L_0x0034:
            byte[] r1 = r11.f34193f
            java.lang.System.arraycopy(r12, r13, r1, r0, r14)
        L_0x0039:
            int r12 = r11.f34194g
            int r12 = r12 + r14
            r11.f34194g = r12
            return
        L_0x003f:
            r8 = r7
        L_0x0040:
            int r14 = r14 + r13
            int r0 = r14 + -128
            int r13 = r13 + r8
        L_0x0044:
            if (r13 >= r0) goto L_0x005a
            long r8 = r11.f34197j
            long r8 = r8 + r5
            r11.f34197j = r8
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 != 0) goto L_0x0054
            long r8 = r11.f34198k
            long r8 = r8 + r1
            r11.f34198k = r8
        L_0x0054:
            r11.i(r12, r13)
            int r13 = r13 + 128
            goto L_0x0044
        L_0x005a:
            byte[] r0 = r11.f34193f
            int r14 = r14 - r13
            java.lang.System.arraycopy(r12, r13, r0, r7, r14)
            goto L_0x0039
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.digests.a.update(byte[], int, int):void");
    }
}
