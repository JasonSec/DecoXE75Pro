package org.apache.commons.codec.digest;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.apache.commons.codec.binary.p;

public final class h {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final long f94483a = 2862933555777941757L;

    /* renamed from: b  reason: collision with root package name */
    public static final int f94484b = 104729;

    /* renamed from: c  reason: collision with root package name */
    static final int f94485c = 8;

    /* renamed from: d  reason: collision with root package name */
    static final int f94486d = 4;

    /* renamed from: e  reason: collision with root package name */
    static final int f94487e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f94488f = -862048943;

    /* renamed from: g  reason: collision with root package name */
    private static final int f94489g = 461845907;

    /* renamed from: h  reason: collision with root package name */
    private static final int f94490h = 15;

    /* renamed from: i  reason: collision with root package name */
    private static final int f94491i = 13;

    /* renamed from: j  reason: collision with root package name */
    private static final int f94492j = 5;

    /* renamed from: k  reason: collision with root package name */
    private static final int f94493k = -430675100;

    /* renamed from: l  reason: collision with root package name */
    private static final long f94494l = -8663945395140668459L;

    /* renamed from: m  reason: collision with root package name */
    private static final long f94495m = 5545529020109919103L;

    /* renamed from: n  reason: collision with root package name */
    private static final int f94496n = 31;

    /* renamed from: o  reason: collision with root package name */
    private static final int f94497o = 27;

    /* renamed from: p  reason: collision with root package name */
    private static final int f94498p = 33;

    /* renamed from: q  reason: collision with root package name */
    private static final int f94499q = 5;

    /* renamed from: r  reason: collision with root package name */
    private static final int f94500r = 1390208809;

    /* renamed from: s  reason: collision with root package name */
    private static final int f94501s = 944331445;

    @Deprecated
    public static class a extends b {
        /* access modifiers changed from: package-private */
        @Deprecated
        public int c(int i10, int i11, byte[] bArr, int i12) {
            byte b10;
            byte b11;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        b11 = (bArr[2] << 16) ^ 0;
                    }
                    return h.d(i10 ^ i12);
                }
                b11 = 0;
                b10 = b11 ^ (bArr[1] << 8);
            } else {
                b10 = 0;
            }
            i10 ^= Integer.rotateLeft((b10 ^ bArr[0]) * h.f94488f, 15) * h.f94489g;
            return h.d(i10 ^ i12);
        }
    }

    public static class b {

        /* renamed from: e  reason: collision with root package name */
        private static final int f94502e = 4;

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f94503a = new byte[3];

        /* renamed from: b  reason: collision with root package name */
        private int f94504b;

        /* renamed from: c  reason: collision with root package name */
        private int f94505c;

        /* renamed from: d  reason: collision with root package name */
        private int f94506d;

        private static int d(byte b10, byte b11, byte b12, byte b13) {
            return (b10 & 255) | ((b11 & 255) << 8) | ((b12 & 255) << 16) | ((b13 & 255) << BinaryMemcacheOpcodes.FLUSHQ);
        }

        public final void a(byte[] bArr, int i10, int i11) {
            int i12;
            if (i11 > 0) {
                this.f94505c += i11;
                int i13 = this.f94504b;
                if ((i13 + i11) - 4 < 0) {
                    System.arraycopy(bArr, i10, this.f94503a, i13, i11);
                    this.f94504b += i11;
                    return;
                }
                if (i13 > 0) {
                    if (i13 == 1) {
                        i12 = d(this.f94503a[0], bArr[i10], bArr[i10 + 1], bArr[i10 + 2]);
                    } else if (i13 == 2) {
                        byte[] bArr2 = this.f94503a;
                        i12 = d(bArr2[0], bArr2[1], bArr[i10], bArr[i10 + 1]);
                    } else if (i13 == 3) {
                        byte[] bArr3 = this.f94503a;
                        i12 = d(bArr3[0], bArr3[1], bArr3[2], bArr[i10]);
                    } else {
                        throw new IllegalStateException("Unprocessed length should be 1, 2, or 3: " + this.f94504b);
                    }
                    this.f94506d = h.E(i12, this.f94506d);
                    int i14 = 4 - this.f94504b;
                    i10 += i14;
                    i11 -= i14;
                }
                int i15 = i11 >> 2;
                for (int i16 = 0; i16 < i15; i16++) {
                    this.f94506d = h.E(h.f(bArr, (i16 << 2) + i10), this.f94506d);
                }
                int i17 = i15 << 2;
                int i18 = i11 - i17;
                this.f94504b = i18;
                if (i18 != 0) {
                    System.arraycopy(bArr, i10 + i17, this.f94503a, 0, i18);
                }
            }
        }

        public final int b() {
            return c(this.f94506d, this.f94504b, this.f94503a, this.f94505c);
        }

        /* access modifiers changed from: package-private */
        public int c(int i10, int i11, byte[] bArr, int i12) {
            byte b10;
            byte b11;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        b11 = ((bArr[2] & 255) << 16) ^ 0;
                    }
                    return h.d(i10 ^ i12);
                }
                b11 = 0;
                b10 = b11 ^ ((bArr[1] & 255) << 8);
            } else {
                b10 = 0;
            }
            i10 ^= Integer.rotateLeft((b10 ^ (bArr[0] & 255)) * h.f94488f, 15) * h.f94489g;
            return h.d(i10 ^ i12);
        }

        public final void e(int i10) {
            this.f94505c = 0;
            this.f94504b = 0;
            this.f94506d = i10;
        }
    }

    private h() {
    }

    @Deprecated
    public static long A(short s10) {
        return e(((Long.rotateLeft(((((((long) s10) & 255) << 8) ^ 0) ^ (255 & ((long) ((s10 & 65280) >> 8)))) * f94494l, 31) * f94495m) ^ 104729) ^ 2);
    }

    @Deprecated
    public static long B(byte[] bArr) {
        return D(bArr, 0, bArr.length, f94484b);
    }

    @Deprecated
    public static long C(byte[] bArr, int i10, int i11) {
        return D(bArr, i10, i11, f94484b);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x006e, code lost:
        r13 = r13 ^ ((((long) r0[r4 + 2]) & 255) << 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0078, code lost:
        r13 = r13 ^ ((((long) r0[r4 + 1]) & 255) << 8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0082, code lost:
        r2 = r2 ^ (java.lang.Long.rotateLeft(((((long) r0[r4]) & 255) ^ r13) * f94494l, 31) * f94495m);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0099, code lost:
        return e(((long) r1) ^ r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0050, code lost:
        r13 = r13 ^ ((((long) r0[r4 + 5]) & 255) << 40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005a, code lost:
        r13 = r13 ^ ((((long) r0[r4 + 4]) & 255) << 32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0064, code lost:
        r13 = r13 ^ ((((long) r0[r4 + 3]) & 255) << 24);
     */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long D(byte[] r15, int r16, int r17, int r18) {
        /*
            r0 = r15
            r1 = r17
            r2 = r18
            long r2 = (long) r2
            int r4 = r1 >> 3
            r5 = 0
        L_0x0009:
            r6 = 5545529020109919103(0x4cf5ad432745937f, double:5.573325460219186E62)
            r8 = 31
            r9 = -8663945395140668459(0x87c37b91114253d5, double:-2.8811287363897357E-271)
            if (r5 >= r4) goto L_0x0036
            int r11 = r5 << 3
            int r11 = r16 + r11
            long r11 = g(r15, r11)
            long r11 = r11 * r9
            long r8 = java.lang.Long.rotateLeft(r11, r8)
            long r8 = r8 * r6
            long r2 = r2 ^ r8
            r6 = 27
            long r2 = java.lang.Long.rotateLeft(r2, r6)
            r6 = 5
            long r2 = r2 * r6
            r6 = 1390208809(0x52dce729, double:6.86854413E-315)
            long r2 = r2 + r6
            int r5 = r5 + 1
            goto L_0x0009
        L_0x0036:
            int r4 = r4 << 3
            int r4 = r16 + r4
            int r5 = r16 + r1
            int r5 = r5 - r4
            r11 = 255(0xff, double:1.26E-321)
            r13 = 0
            switch(r5) {
                case 1: goto L_0x0082;
                case 2: goto L_0x0078;
                case 3: goto L_0x006e;
                case 4: goto L_0x0064;
                case 5: goto L_0x005a;
                case 6: goto L_0x0050;
                case 7: goto L_0x0045;
                default: goto L_0x0044;
            }
        L_0x0044:
            goto L_0x0093
        L_0x0045:
            int r5 = r4 + 6
            byte r5 = r0[r5]
            long r6 = (long) r5
            long r5 = r6 & r11
            r7 = 48
            long r5 = r5 << r7
            long r13 = r13 ^ r5
        L_0x0050:
            int r5 = r4 + 5
            byte r5 = r0[r5]
            long r5 = (long) r5
            long r5 = r5 & r11
            r7 = 40
            long r5 = r5 << r7
            long r13 = r13 ^ r5
        L_0x005a:
            int r5 = r4 + 4
            byte r5 = r0[r5]
            long r5 = (long) r5
            long r5 = r5 & r11
            r7 = 32
            long r5 = r5 << r7
            long r13 = r13 ^ r5
        L_0x0064:
            int r5 = r4 + 3
            byte r5 = r0[r5]
            long r5 = (long) r5
            long r5 = r5 & r11
            r7 = 24
            long r5 = r5 << r7
            long r13 = r13 ^ r5
        L_0x006e:
            int r5 = r4 + 2
            byte r5 = r0[r5]
            long r5 = (long) r5
            long r5 = r5 & r11
            r7 = 16
            long r5 = r5 << r7
            long r13 = r13 ^ r5
        L_0x0078:
            int r5 = r4 + 1
            byte r5 = r0[r5]
            long r5 = (long) r5
            long r5 = r5 & r11
            r7 = 8
            long r5 = r5 << r7
            long r13 = r13 ^ r5
        L_0x0082:
            byte r0 = r0[r4]
            long r4 = (long) r0
            long r4 = r4 & r11
            long r4 = r4 ^ r13
            long r4 = r4 * r9
            long r4 = java.lang.Long.rotateLeft(r4, r8)
            r6 = 5545529020109919103(0x4cf5ad432745937f, double:5.573325460219186E62)
            long r4 = r4 * r6
            long r2 = r2 ^ r4
        L_0x0093:
            long r0 = (long) r1
            long r0 = r0 ^ r2
            long r0 = e(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.digest.h.D(byte[], int, int, int):long");
    }

    /* access modifiers changed from: private */
    public static int E(int i10, int i11) {
        return (Integer.rotateLeft((Integer.rotateLeft(i10 * f94488f, 15) * f94489g) ^ i11, 13) * 5) + f94493k;
    }

    /* access modifiers changed from: private */
    public static int d(int i10) {
        int i11 = (i10 ^ (i10 >>> 16)) * -2048144789;
        int i12 = (i11 ^ (i11 >>> 13)) * -1028477387;
        return i12 ^ (i12 >>> 16);
    }

    private static long e(long j10) {
        long j11 = (j10 ^ (j10 >>> 33)) * -49064778989728563L;
        long j12 = (j11 ^ (j11 >>> 33)) * -4265267296055464877L;
        return j12 ^ (j12 >>> 33);
    }

    /* access modifiers changed from: private */
    public static int f(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private static long g(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    @Deprecated
    public static long[] h(String str) {
        byte[] k10 = p.k(str);
        return j(k10, 0, k10.length, f94484b);
    }

    public static long[] i(byte[] bArr) {
        return j(bArr, 0, bArr.length, f94484b);
    }

    @Deprecated
    public static long[] j(byte[] bArr, int i10, int i11, int i12) {
        return m(bArr, i10, i11, (long) i12);
    }

    public static long[] k(byte[] bArr) {
        return l(bArr, 0, bArr.length, 0);
    }

    public static long[] l(byte[] bArr, int i10, int i11, int i12) {
        return m(bArr, i10, i11, ((long) i12) & 4294967295L);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0096, code lost:
        r2 = r2 ^ ((((long) r25[r0 + 12]) & 255) << 32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00a5, code lost:
        r2 = r2 ^ ((((long) r25[r0 + 11]) & 255) << 24);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00b4, code lost:
        r2 = r2 ^ ((((long) r25[r0 + 10]) & 255) << 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00c3, code lost:
        r2 = r2 ^ ((((long) r25[r0 + 9]) & 255) << 8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00d1, code lost:
        r6 = r6 ^ (java.lang.Long.rotateLeft((r2 ^ ((long) (r25[r0 + 8] & 255))) * f94495m, 33) * f94494l);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00e8, code lost:
        r19 = 0 ^ ((((long) r25[r0 + 7]) & 255) << 56);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00f7, code lost:
        r19 = r19 ^ ((((long) r25[r0 + 6]) & 255) << 48);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0106, code lost:
        r19 = r19 ^ ((((long) r25[r0 + 5]) & 255) << 40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0113, code lost:
        r19 = r19 ^ ((((long) r25[r0 + 4]) & 255) << 32);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0121, code lost:
        r19 = r19 ^ ((((long) r25[r0 + 3]) & 255) << 24);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x012f, code lost:
        r19 = r19 ^ ((((long) r25[r0 + 2]) & 255) << 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x013d, code lost:
        r19 = r19 ^ ((((long) r25[r0 + 1]) & 255) << 8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x014a, code lost:
        r4 = r23 ^ (java.lang.Long.rotateLeft((r19 ^ ((long) (r25[r0] & 255))) * f94494l, 31) * f94495m);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x015e, code lost:
        r0 = (long) r1;
        r2 = r4 ^ r0;
        r0 = r0 ^ r6;
        r2 = r2 + r0;
        r0 = r0 + r2;
        r2 = e(r2);
        r0 = e(r0);
        r2 = r2 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0177, code lost:
        return new long[]{r2, r0 + r2};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0086, code lost:
        r23 = r4;
        r2 = ((((long) r25[r0 + 13]) & 255) << 40) ^ r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static long[] m(byte[] r25, int r26, int r27, long r28) {
        /*
            r0 = r25
            r1 = r27
            int r2 = r1 >> 4
            r4 = r28
            r6 = r4
            r8 = 0
        L_0x000a:
            r9 = 33
            r10 = 31
            r11 = 5545529020109919103(0x4cf5ad432745937f, double:5.573325460219186E62)
            r13 = -8663945395140668459(0x87c37b91114253d5, double:-2.8811287363897357E-271)
            r15 = 8
            if (r8 >= r2) goto L_0x005b
            int r16 = r8 << 4
            int r3 = r26 + r16
            long r17 = g(r0, r3)
            int r3 = r3 + r15
            long r15 = g(r0, r3)
            long r0 = r17 * r13
            long r0 = java.lang.Long.rotateLeft(r0, r10)
            long r0 = r0 * r11
            long r0 = r0 ^ r4
            r3 = 27
            long r0 = java.lang.Long.rotateLeft(r0, r3)
            long r0 = r0 + r6
            r3 = 5
            long r0 = r0 * r3
            r17 = 1390208809(0x52dce729, double:6.86854413E-315)
            long r0 = r0 + r17
            long r11 = r11 * r15
            long r11 = java.lang.Long.rotateLeft(r11, r9)
            long r11 = r11 * r13
            long r5 = r6 ^ r11
            long r5 = java.lang.Long.rotateLeft(r5, r10)
            long r5 = r5 + r0
            long r5 = r5 * r3
            r3 = 944331445(0x38495ab5, double:4.665617253E-315)
            long r6 = r5 + r3
            int r8 = r8 + 1
            r4 = r0
            r0 = r25
            r1 = r27
            goto L_0x000a
        L_0x005b:
            int r0 = r2 << 4
            int r0 = r26 + r0
            r1 = r27
            int r2 = r26 + r1
            int r2 = r2 - r0
            r3 = 48
            r8 = 40
            r16 = 32
            r17 = 24
            r18 = 16
            r19 = 0
            r21 = 255(0xff, double:1.26E-321)
            switch(r2) {
                case 1: goto L_0x0148;
                case 2: goto L_0x013b;
                case 3: goto L_0x012d;
                case 4: goto L_0x011f;
                case 5: goto L_0x0111;
                case 6: goto L_0x0104;
                case 7: goto L_0x00f5;
                case 8: goto L_0x00e6;
                case 9: goto L_0x00cd;
                case 10: goto L_0x00bf;
                case 11: goto L_0x00b0;
                case 12: goto L_0x00a1;
                case 13: goto L_0x0092;
                case 14: goto L_0x0084;
                case 15: goto L_0x0079;
                default: goto L_0x0075;
            }
        L_0x0075:
            r23 = r4
            goto L_0x015e
        L_0x0079:
            int r2 = r0 + 14
            byte r2 = r25[r2]
            long r13 = (long) r2
            long r13 = r13 & r21
            long r13 = r13 << r3
            long r13 = r13 ^ r19
            goto L_0x0086
        L_0x0084:
            r13 = r19
        L_0x0086:
            int r2 = r0 + 13
            byte r2 = r25[r2]
            r23 = r4
            long r3 = (long) r2
            long r2 = r3 & r21
            long r2 = r2 << r8
            long r2 = r2 ^ r13
            goto L_0x0096
        L_0x0092:
            r23 = r4
            r2 = r19
        L_0x0096:
            int r4 = r0 + 12
            byte r4 = r25[r4]
            long r4 = (long) r4
            long r4 = r4 & r21
            long r4 = r4 << r16
            long r2 = r2 ^ r4
            goto L_0x00a5
        L_0x00a1:
            r23 = r4
            r2 = r19
        L_0x00a5:
            int r4 = r0 + 11
            byte r4 = r25[r4]
            long r4 = (long) r4
            long r4 = r4 & r21
            long r4 = r4 << r17
            long r2 = r2 ^ r4
            goto L_0x00b4
        L_0x00b0:
            r23 = r4
            r2 = r19
        L_0x00b4:
            int r4 = r0 + 10
            byte r4 = r25[r4]
            long r4 = (long) r4
            long r4 = r4 & r21
            long r4 = r4 << r18
            long r2 = r2 ^ r4
            goto L_0x00c3
        L_0x00bf:
            r23 = r4
            r2 = r19
        L_0x00c3:
            int r4 = r0 + 9
            byte r4 = r25[r4]
            long r4 = (long) r4
            long r4 = r4 & r21
            long r4 = r4 << r15
            long r2 = r2 ^ r4
            goto L_0x00d1
        L_0x00cd:
            r23 = r4
            r2 = r19
        L_0x00d1:
            int r4 = r0 + 8
            byte r4 = r25[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            long r4 = (long) r4
            long r2 = r2 ^ r4
            long r2 = r2 * r11
            long r2 = java.lang.Long.rotateLeft(r2, r9)
            r4 = -8663945395140668459(0x87c37b91114253d5, double:-2.8811287363897357E-271)
            long r2 = r2 * r4
            long r6 = r6 ^ r2
            goto L_0x00e8
        L_0x00e6:
            r23 = r4
        L_0x00e8:
            int r2 = r0 + 7
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            r4 = 56
            long r2 = r2 << r4
            long r19 = r19 ^ r2
            goto L_0x00f7
        L_0x00f5:
            r23 = r4
        L_0x00f7:
            int r2 = r0 + 6
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            r4 = 48
            long r2 = r2 << r4
            long r19 = r19 ^ r2
            goto L_0x0106
        L_0x0104:
            r23 = r4
        L_0x0106:
            int r2 = r0 + 5
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            long r2 = r2 << r8
            long r19 = r19 ^ r2
            goto L_0x0113
        L_0x0111:
            r23 = r4
        L_0x0113:
            int r2 = r0 + 4
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            long r2 = r2 << r16
            long r19 = r19 ^ r2
            goto L_0x0121
        L_0x011f:
            r23 = r4
        L_0x0121:
            int r2 = r0 + 3
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            long r2 = r2 << r17
            long r19 = r19 ^ r2
            goto L_0x012f
        L_0x012d:
            r23 = r4
        L_0x012f:
            int r2 = r0 + 2
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            long r2 = r2 << r18
            long r19 = r19 ^ r2
            goto L_0x013d
        L_0x013b:
            r23 = r4
        L_0x013d:
            int r2 = r0 + 1
            byte r2 = r25[r2]
            long r2 = (long) r2
            long r2 = r2 & r21
            long r2 = r2 << r15
            long r19 = r19 ^ r2
            goto L_0x014a
        L_0x0148:
            r23 = r4
        L_0x014a:
            byte r0 = r25[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            long r2 = (long) r0
            long r2 = r19 ^ r2
            r4 = -8663945395140668459(0x87c37b91114253d5, double:-2.8811287363897357E-271)
            long r2 = r2 * r4
            long r2 = java.lang.Long.rotateLeft(r2, r10)
            long r2 = r2 * r11
            long r4 = r23 ^ r2
        L_0x015e:
            long r0 = (long) r1
            long r2 = r4 ^ r0
            long r0 = r0 ^ r6
            long r2 = r2 + r0
            long r0 = r0 + r2
            long r2 = e(r2)
            long r0 = e(r0)
            long r2 = r2 + r0
            long r0 = r0 + r2
            r4 = 2
            long[] r4 = new long[r4]
            r5 = 0
            r4[r5] = r2
            r2 = 1
            r4[r2] = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.digest.h.m(byte[], int, int, long):long[]");
    }

    public static int n(long j10) {
        return o(j10, f94484b);
    }

    public static int o(long j10, int i10) {
        long reverseBytes = Long.reverseBytes(j10);
        return d(E((int) (reverseBytes >>> 32), E((int) reverseBytes, i10)) ^ 8);
    }

    public static int p(long j10, long j11) {
        return q(j10, j11, f94484b);
    }

    public static int q(long j10, long j11, int i10) {
        long reverseBytes = Long.reverseBytes(j10);
        long reverseBytes2 = Long.reverseBytes(j11);
        int i11 = (int) reverseBytes2;
        return d(E((int) (reverseBytes2 >>> 32), E(i11, E((int) (reverseBytes >>> 32), E((int) reverseBytes, i10)))) ^ 16);
    }

    @Deprecated
    public static int r(String str) {
        byte[] k10 = p.k(str);
        return v(k10, 0, k10.length, f94484b);
    }

    @Deprecated
    public static int s(byte[] bArr) {
        return v(bArr, 0, bArr.length, f94484b);
    }

    @Deprecated
    public static int t(byte[] bArr, int i10) {
        return u(bArr, i10, f94484b);
    }

    @Deprecated
    public static int u(byte[] bArr, int i10, int i11) {
        return v(bArr, 0, i10, i11);
    }

    @Deprecated
    public static int v(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i11 >> 2;
        byte b10 = 0;
        for (int i14 = 0; i14 < i13; i14++) {
            i12 = E(f(bArr, (i14 << 2) + i10), i12);
        }
        int i15 = (i13 << 2) + i10;
        int i16 = (i10 + i11) - i15;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 == 3) {
                    b10 = 0 ^ (bArr[i15 + 2] << 16);
                }
                return d(i12 ^ i11);
            }
            b10 ^= bArr[i15 + 1] << 8;
        }
        i12 ^= Integer.rotateLeft((bArr[i15] ^ b10) * f94488f, 15) * f94489g;
        return d(i12 ^ i11);
    }

    public static int w(byte[] bArr) {
        return x(bArr, 0, bArr.length, 0);
    }

    public static int x(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i11 >> 2;
        byte b10 = 0;
        for (int i14 = 0; i14 < i13; i14++) {
            i12 = E(f(bArr, (i14 << 2) + i10), i12);
        }
        int i15 = (i13 << 2) + i10;
        int i16 = (i10 + i11) - i15;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 == 3) {
                    b10 = 0 ^ ((bArr[i15 + 2] & 255) << 16);
                }
                return d(i12 ^ i11);
            }
            b10 ^= (bArr[i15 + 1] & 255) << 8;
        }
        i12 ^= Integer.rotateLeft(((bArr[i15] & 255) ^ b10) * f94488f, 15) * f94489g;
        return d(i12 ^ i11);
    }

    @Deprecated
    public static long y(int i10) {
        return e(((Long.rotateLeft((((long) Integer.reverseBytes(i10)) & 4294967295L) * f94494l, 31) * f94495m) ^ 104729) ^ 4);
    }

    @Deprecated
    public static long z(long j10) {
        return e(((Long.rotateLeft((Long.rotateLeft(Long.reverseBytes(j10) * f94494l, 31) * f94495m) ^ 104729, 27) * 5) + 1390208809) ^ 8);
    }
}
