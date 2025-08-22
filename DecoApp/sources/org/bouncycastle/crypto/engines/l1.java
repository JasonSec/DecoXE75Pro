package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.k2;
import org.bouncycastle.crypto.params.n1;

public class l1 implements f {

    /* renamed from: h  reason: collision with root package name */
    public static final int f49967h = 256;

    /* renamed from: i  reason: collision with root package name */
    public static final int f49968i = 512;

    /* renamed from: j  reason: collision with root package name */
    public static final int f49969j = 1024;

    /* renamed from: k  reason: collision with root package name */
    private static final int f49970k = 16;

    /* renamed from: l  reason: collision with root package name */
    private static final int f49971l = 2;

    /* renamed from: m  reason: collision with root package name */
    private static final int f49972m = 72;

    /* renamed from: n  reason: collision with root package name */
    private static final int f49973n = 72;

    /* renamed from: o  reason: collision with root package name */
    private static final int f49974o = 80;

    /* renamed from: p  reason: collision with root package name */
    private static final int f49975p = 80;

    /* renamed from: q  reason: collision with root package name */
    private static final long f49976q = 2004413935125273122L;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static int[] f49977r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static int[] f49978s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static int[] f49979t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static int[] f49980u;

    /* renamed from: a  reason: collision with root package name */
    private int f49981a;

    /* renamed from: b  reason: collision with root package name */
    private int f49982b;

    /* renamed from: c  reason: collision with root package name */
    private long[] f49983c;

    /* renamed from: d  reason: collision with root package name */
    private long[] f49984d;

    /* renamed from: e  reason: collision with root package name */
    private long[] f49985e;

    /* renamed from: f  reason: collision with root package name */
    private d f49986f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f49987g;

    private static final class a extends d {
        private static final int A = 5;
        private static final int B = 20;
        private static final int C = 48;
        private static final int D = 41;
        private static final int E = 47;
        private static final int F = 28;
        private static final int G = 16;
        private static final int H = 25;
        private static final int I = 41;
        private static final int J = 9;
        private static final int K = 37;
        private static final int L = 31;
        private static final int M = 12;
        private static final int N = 47;
        private static final int O = 44;
        private static final int P = 30;
        private static final int Q = 16;
        private static final int R = 34;
        private static final int S = 56;
        private static final int T = 51;
        private static final int U = 4;
        private static final int V = 53;
        private static final int W = 42;
        private static final int X = 41;
        private static final int Y = 31;
        private static final int Z = 44;

        /* renamed from: a0  reason: collision with root package name */
        private static final int f49988a0 = 47;

        /* renamed from: b0  reason: collision with root package name */
        private static final int f49989b0 = 46;

        /* renamed from: c  reason: collision with root package name */
        private static final int f49990c = 24;

        /* renamed from: c0  reason: collision with root package name */
        private static final int f49991c0 = 19;

        /* renamed from: d  reason: collision with root package name */
        private static final int f49992d = 13;

        /* renamed from: d0  reason: collision with root package name */
        private static final int f49993d0 = 42;

        /* renamed from: e  reason: collision with root package name */
        private static final int f49994e = 8;

        /* renamed from: e0  reason: collision with root package name */
        private static final int f49995e0 = 44;

        /* renamed from: f  reason: collision with root package name */
        private static final int f49996f = 47;

        /* renamed from: f0  reason: collision with root package name */
        private static final int f49997f0 = 25;

        /* renamed from: g  reason: collision with root package name */
        private static final int f49998g = 8;

        /* renamed from: g0  reason: collision with root package name */
        private static final int f49999g0 = 9;

        /* renamed from: h  reason: collision with root package name */
        private static final int f50000h = 17;

        /* renamed from: h0  reason: collision with root package name */
        private static final int f50001h0 = 48;

        /* renamed from: i  reason: collision with root package name */
        private static final int f50002i = 22;

        /* renamed from: i0  reason: collision with root package name */
        private static final int f50003i0 = 35;

        /* renamed from: j  reason: collision with root package name */
        private static final int f50004j = 37;

        /* renamed from: j0  reason: collision with root package name */
        private static final int f50005j0 = 52;

        /* renamed from: k  reason: collision with root package name */
        private static final int f50006k = 38;

        /* renamed from: k0  reason: collision with root package name */
        private static final int f50007k0 = 23;

        /* renamed from: l  reason: collision with root package name */
        private static final int f50008l = 19;

        /* renamed from: l0  reason: collision with root package name */
        private static final int f50009l0 = 31;

        /* renamed from: m  reason: collision with root package name */
        private static final int f50010m = 10;

        /* renamed from: m0  reason: collision with root package name */
        private static final int f50011m0 = 37;

        /* renamed from: n  reason: collision with root package name */
        private static final int f50012n = 55;

        /* renamed from: n0  reason: collision with root package name */
        private static final int f50013n0 = 20;

        /* renamed from: o  reason: collision with root package name */
        private static final int f50014o = 49;

        /* renamed from: p  reason: collision with root package name */
        private static final int f50015p = 18;

        /* renamed from: q  reason: collision with root package name */
        private static final int f50016q = 23;

        /* renamed from: r  reason: collision with root package name */
        private static final int f50017r = 52;

        /* renamed from: s  reason: collision with root package name */
        private static final int f50018s = 33;

        /* renamed from: t  reason: collision with root package name */
        private static final int f50019t = 4;

        /* renamed from: u  reason: collision with root package name */
        private static final int f50020u = 51;

        /* renamed from: v  reason: collision with root package name */
        private static final int f50021v = 13;

        /* renamed from: w  reason: collision with root package name */
        private static final int f50022w = 34;

        /* renamed from: x  reason: collision with root package name */
        private static final int f50023x = 41;

        /* renamed from: y  reason: collision with root package name */
        private static final int f50024y = 59;

        /* renamed from: z  reason: collision with root package name */
        private static final int f50025z = 17;

        public a(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        /* JADX WARNING: type inference failed for: r77v0, types: [long[]] */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(long[] r76, long[] r77) {
            /*
                r75 = this;
                r0 = r75
                long[] r1 = r0.f50067b
                long[] r2 = r0.f50066a
                int[] r3 = org.bouncycastle.crypto.engines.l1.f49978s
                int[] r4 = org.bouncycastle.crypto.engines.l1.f49980u
                int r5 = r1.length
                r6 = 33
                if (r5 != r6) goto L_0x04fa
                int r5 = r2.length
                r6 = 5
                if (r5 != r6) goto L_0x04f4
                r5 = 0
                r7 = r76[r5]
                r9 = 1
                r10 = r76[r9]
                r12 = 2
                r13 = r76[r12]
                r15 = 3
                r16 = r76[r15]
                r15 = 4
                r18 = r76[r15]
                r20 = r76[r6]
                r22 = 6
                r23 = r76[r22]
                r25 = 7
                r26 = r76[r25]
                r12 = 8
                r28 = r76[r12]
                r5 = 9
                r30 = r76[r5]
                r12 = 10
                r32 = r76[r12]
                r34 = 11
                r35 = r76[r34]
                r12 = 12
                r37 = r76[r12]
                r6 = 13
                r39 = r76[r6]
                r41 = 14
                r42 = r76[r41]
                r44 = 15
                r45 = r76[r44]
                r12 = 19
            L_0x0052:
                if (r12 < r9) goto L_0x046c
                r47 = r3[r12]
                r48 = r4[r12]
                int r49 = r47 + 1
                r50 = r1[r49]
                long r7 = r7 - r50
                int r50 = r47 + 2
                r51 = r1[r50]
                long r10 = r10 - r51
                int r51 = r47 + 3
                r52 = r1[r51]
                long r13 = r13 - r52
                int r52 = r47 + 4
                r53 = r1[r52]
                r55 = r10
                long r9 = r16 - r53
                int r11 = r47 + 5
                r16 = r1[r11]
                long r5 = r18 - r16
                int r16 = r47 + 6
                r18 = r1[r16]
                r54 = r3
                r57 = r4
                long r3 = r20 - r18
                int r17 = r47 + 7
                r18 = r1[r17]
                r58 = r9
                long r9 = r23 - r18
                int r18 = r47 + 8
                r19 = r1[r18]
                r60 = r3
                long r3 = r26 - r19
                int r19 = r47 + 9
                r20 = r1[r19]
                r23 = r3
                long r3 = r28 - r20
                int r20 = r47 + 10
                r26 = r1[r20]
                r28 = r3
                long r3 = r30 - r26
                int r21 = r47 + 11
                r26 = r1[r21]
                r30 = r3
                long r3 = r32 - r26
                int r26 = r47 + 12
                r32 = r1[r26]
                r62 = r3
                long r3 = r35 - r32
                int r27 = r47 + 13
                r32 = r1[r27]
                r64 = r5
                long r5 = r37 - r32
                int r32 = r47 + 14
                r35 = r1[r32]
                int r33 = r48 + 1
                r37 = r2[r33]
                long r35 = r35 + r37
                r37 = r5
                long r5 = r39 - r35
                int r35 = r47 + 15
                r39 = r1[r35]
                int r36 = r48 + 2
                r66 = r2[r36]
                long r39 = r39 + r66
                r66 = r5
                long r5 = r42 - r39
                int r36 = r47 + 16
                r39 = r1[r36]
                r68 = r1
                long r0 = (long) r12
                long r39 = r39 + r0
                r42 = 1
                long r39 = r39 + r42
                r42 = r0
                long r0 = r45 - r39
                r15 = 9
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r15, r7)
                long r7 = r7 - r0
                r15 = 48
                long r3 = org.bouncycastle.crypto.engines.l1.o(r3, r15, r13)
                long r13 = r13 - r3
                r15 = 35
                r70 = r11
                r69 = r12
                r11 = r66
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r15, r9)
                long r9 = r9 - r11
                r15 = 52
                r66 = r2
                r39 = r3
                r2 = r64
                r73 = r11
                r11 = r30
                r30 = r73
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r15, r2)
                long r2 = r2 - r11
                r4 = 23
                r45 = r11
                r11 = r55
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r4, r5)
                long r5 = r5 - r11
                r4 = 31
                r55 = r5
                r5 = r60
                r73 = r0
                r0 = r28
                r28 = r73
                long r5 = org.bouncycastle.crypto.engines.l1.o(r5, r4, r0)
                long r0 = r0 - r5
                r15 = 37
                r60 = r5
                r4 = r58
                r58 = r0
                r0 = r62
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r15, r0)
                long r0 = r0 - r4
                r6 = 20
                r62 = r0
                r0 = r23
                r23 = r9
                r9 = r37
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r9)
                long r9 = r9 - r0
                r6 = 31
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r7)
                long r7 = r7 - r0
                r6 = 44
                r37 = r0
                r0 = r60
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r13)
                long r13 = r13 - r0
                r6 = 47
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r2)
                long r2 = r2 - r4
                r6 = 46
                r64 = r0
                r0 = r23
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r0)
                long r0 = r0 - r11
                r23 = r11
                r11 = r28
                r6 = 19
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r9)
                long r9 = r9 - r11
                r6 = 42
                r28 = r4
                r4 = r30
                r30 = r9
                r9 = r55
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r9)
                long r9 = r9 - r4
                r6 = 44
                r55 = r9
                r9 = r39
                r39 = r2
                r2 = r58
                long r9 = org.bouncycastle.crypto.engines.l1.o(r9, r6, r2)
                long r2 = r2 - r9
                r6 = 25
                r58 = r2
                r2 = r45
                r45 = r11
                r11 = r62
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r11)
                long r11 = r11 - r2
                r6 = 16
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r7)
                long r7 = r7 - r2
                r6 = 34
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r13)
                long r13 = r13 - r4
                r6 = 56
                long r9 = org.bouncycastle.crypto.engines.l1.o(r9, r6, r0)
                long r0 = r0 - r9
                r6 = 51
                r62 = r4
                r4 = r39
                r39 = r9
                r9 = r45
                long r9 = org.bouncycastle.crypto.engines.l1.o(r9, r6, r4)
                long r4 = r4 - r9
                r45 = r9
                r9 = r37
                r6 = 4
                long r9 = org.bouncycastle.crypto.engines.l1.o(r9, r6, r11)
                long r11 = r11 - r9
                r6 = 53
                r37 = r11
                r11 = r28
                r28 = r2
                r2 = r30
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r2)
                long r2 = r2 - r11
                r6 = 42
                r30 = r2
                r2 = r64
                r73 = r0
                r0 = r55
                r55 = r73
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r0)
                long r0 = r0 - r2
                r6 = 41
                r64 = r0
                r0 = r23
                r23 = r9
                r9 = r58
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r9)
                long r9 = r9 - r0
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r7)
                long r7 = r7 - r0
                r6 = 9
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r13)
                long r13 = r13 - r11
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r15, r4)
                long r4 = r4 - r2
                r71 = r2
                r2 = r55
                r6 = 31
                r73 = r4
                r4 = r23
                r23 = r73
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r2)
                long r2 = r2 - r4
                r55 = r4
                r4 = r28
                r6 = 12
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r9)
                long r9 = r9 - r4
                r28 = r4
                r4 = r39
                r6 = 47
                r73 = r9
                r9 = r37
                r37 = r73
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r9)
                long r9 = r9 - r4
                r6 = 44
                r39 = r4
                r4 = r62
                r73 = r9
                r9 = r30
                r30 = r73
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r9)
                long r9 = r9 - r4
                r6 = 30
                r62 = r4
                r4 = r45
                r45 = r9
                r9 = r64
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r9)
                long r9 = r9 - r4
                r64 = r68[r47]
                long r7 = r7 - r64
                r64 = r68[r49]
                long r0 = r0 - r64
                r49 = r68[r50]
                long r13 = r13 - r49
                r49 = r68[r51]
                long r11 = r11 - r49
                r49 = r68[r52]
                r51 = r11
                long r11 = r23 - r49
                r23 = r68[r70]
                r49 = r0
                long r0 = r71 - r23
                r23 = r68[r16]
                long r2 = r2 - r23
                r16 = r68[r17]
                r23 = r0
                long r0 = r55 - r16
                r16 = r68[r18]
                r55 = r0
                long r0 = r37 - r16
                r16 = r68[r19]
                r18 = r0
                long r0 = r28 - r16
                r16 = r68[r20]
                r28 = r0
                long r0 = r30 - r16
                r16 = r68[r21]
                r20 = r0
                long r0 = r39 - r16
                r16 = r68[r26]
                r30 = r11
                long r11 = r45 - r16
                r16 = r68[r27]
                r26 = r66[r48]
                long r16 = r16 + r26
                r26 = r11
                long r11 = r62 - r16
                r16 = r68[r32]
                r32 = r66[r33]
                long r16 = r16 + r32
                long r9 = r9 - r16
                r16 = r68[r35]
                long r16 = r16 + r42
                long r4 = r4 - r16
                r6 = 5
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r7)
                long r7 = r7 - r4
                r6 = 20
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r13)
                long r13 = r13 - r0
                r6 = 48
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r2)
                long r2 = r2 - r11
                r16 = r0
                r0 = r30
                r6 = 41
                r73 = r11
                r11 = r28
                r28 = r73
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r0)
                long r0 = r0 - r11
                r30 = r11
                r11 = r49
                r6 = 47
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r9)
                long r9 = r9 - r11
                r6 = 28
                r32 = r9
                r9 = r23
                r73 = r4
                r4 = r18
                r18 = r73
                long r9 = org.bouncycastle.crypto.engines.l1.o(r9, r6, r4)
                long r4 = r4 - r9
                r23 = r4
                r4 = r51
                r6 = 16
                r73 = r2
                r2 = r20
                r20 = r73
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r2)
                long r2 = r2 - r4
                r6 = 25
                r35 = r2
                r2 = r55
                r73 = r11
                r11 = r26
                r26 = r73
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r11)
                long r11 = r11 - r2
                r6 = 33
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r7)
                long r7 = r7 - r2
                r6 = 4
                long r9 = org.bouncycastle.crypto.engines.l1.o(r9, r6, r13)
                long r13 = r13 - r9
                r6 = 51
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r0)
                long r0 = r0 - r4
                r37 = r9
                r9 = r20
                r6 = 13
                r20 = r4
                r4 = r26
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r9)
                long r9 = r9 - r4
                r6 = 34
                r26 = r4
                r4 = r18
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r11)
                long r11 = r11 - r4
                r18 = r11
                r11 = r28
                r6 = 41
                r28 = r2
                r2 = r32
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r2)
                long r2 = r2 - r11
                r6 = 59
                r32 = r2
                r2 = r16
                r16 = r0
                r0 = r23
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r0)
                long r0 = r0 - r2
                r6 = 17
                r23 = r0
                r0 = r30
                r30 = r4
                r4 = r35
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r4)
                long r4 = r4 - r0
                r6 = 38
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r7)
                long r7 = r7 - r0
                r6 = 19
                long r11 = org.bouncycastle.crypto.engines.l1.o(r11, r6, r13)
                long r13 = r13 - r11
                r6 = 10
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r9)
                long r9 = r9 - r2
                r6 = 55
                r35 = r11
                r11 = r16
                r16 = r2
                r2 = r30
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r11)
                long r11 = r11 - r2
                r6 = 49
                r30 = r2
                r2 = r28
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r4)
                long r4 = r4 - r2
                r6 = 18
                r28 = r4
                r4 = r20
                r73 = r0
                r0 = r18
                r18 = r73
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r0)
                long r0 = r0 - r4
                r6 = 23
                r20 = r0
                r0 = r37
                r73 = r2
                r2 = r32
                r32 = r73
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r2)
                long r2 = r2 - r0
                r6 = 52
                r37 = r2
                r2 = r26
                r73 = r9
                r9 = r23
                r23 = r73
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r9)
                long r9 = r9 - r2
                r6 = 24
                long r2 = org.bouncycastle.crypto.engines.l1.o(r2, r6, r7)
                long r7 = r7 - r2
                r6 = 13
                long r4 = org.bouncycastle.crypto.engines.l1.o(r4, r6, r13)
                long r13 = r13 - r4
                r6 = 8
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r6, r11)
                long r11 = r11 - r0
                r26 = r7
                r6 = r23
                r8 = 47
                r23 = r0
                r0 = r32
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r8, r6)
                long r6 = r6 - r0
                r32 = r0
                r0 = r18
                r8 = 8
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r8, r9)
                long r8 = r9 - r0
                r10 = 17
                r18 = r0
                r0 = r16
                r16 = r2
                r2 = r28
                long r0 = org.bouncycastle.crypto.engines.l1.o(r0, r10, r2)
                long r2 = r2 - r0
                r10 = 22
                r28 = r0
                r0 = r35
                r73 = r2
                r2 = r20
                r20 = r73
                long r39 = org.bouncycastle.crypto.engines.l1.o(r0, r10, r2)
                long r0 = r2 - r39
                r2 = r30
                r30 = r0
                r0 = r37
                long r45 = org.bouncycastle.crypto.engines.l1.o(r2, r15, r0)
                long r42 = r0 - r45
                int r0 = r69 + -2
                r35 = r28
                r37 = r30
                r3 = r54
                r2 = r66
                r1 = r68
                r15 = 4
                r28 = r8
                r30 = r18
                r9 = 1
                r18 = r11
                r10 = r16
                r12 = r0
                r16 = r4
                r4 = r57
                r5 = 9
                r0 = r75
                r73 = r26
                r26 = r32
                r32 = r20
                r20 = r23
                r23 = r6
                r7 = r73
                goto L_0x0052
            L_0x046c:
                r68 = r1
                r66 = r2
                r0 = 0
                r1 = r68[r0]
                long r7 = r7 - r1
                r0 = 1
                r1 = r68[r0]
                long r10 = r10 - r1
                r0 = 2
                r1 = r68[r0]
                long r13 = r13 - r1
                r0 = 3
                r1 = r68[r0]
                long r16 = r16 - r1
                r0 = 4
                r1 = r68[r0]
                long r18 = r18 - r1
                r0 = 5
                r1 = r68[r0]
                long r20 = r20 - r1
                r0 = r68[r22]
                long r23 = r23 - r0
                r0 = r68[r25]
                long r26 = r26 - r0
                r0 = 8
                r1 = r68[r0]
                long r28 = r28 - r1
                r0 = 9
                r1 = r68[r0]
                long r30 = r30 - r1
                r0 = 10
                r1 = r68[r0]
                long r32 = r32 - r1
                r0 = r68[r34]
                long r35 = r35 - r0
                r0 = 12
                r1 = r68[r0]
                long r37 = r37 - r1
                r0 = 13
                r1 = r68[r0]
                r0 = 0
                r3 = r66[r0]
                long r1 = r1 + r3
                long r39 = r39 - r1
                r1 = r68[r41]
                r3 = 1
                r4 = r66[r3]
                long r1 = r1 + r4
                long r42 = r42 - r1
                r1 = r68[r44]
                long r45 = r45 - r1
                r77[r0] = r7
                r77[r3] = r10
                r0 = 2
                r77[r0] = r13
                r0 = 3
                r77[r0] = r16
                r0 = 4
                r77[r0] = r18
                r0 = 5
                r77[r0] = r20
                r77[r22] = r23
                r77[r25] = r26
                r0 = 8
                r77[r0] = r28
                r0 = 9
                r77[r0] = r30
                r0 = 10
                r77[r0] = r32
                r77[r34] = r35
                r0 = 12
                r77[r0] = r37
                r0 = 13
                r77[r0] = r39
                r77[r41] = r42
                r77[r44] = r45
                return
            L_0x04f4:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>()
                throw r0
            L_0x04fa:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.engines.l1.a.a(long[], long[]):void");
        }

        /* JADX WARNING: type inference failed for: r86v0, types: [long[]] */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(long[] r85, long[] r86) {
            /*
                r84 = this;
                r0 = r84
                long[] r1 = r0.f50067b
                long[] r2 = r0.f50066a
                int[] r3 = org.bouncycastle.crypto.engines.l1.f49978s
                int[] r4 = org.bouncycastle.crypto.engines.l1.f49980u
                int r5 = r1.length
                r6 = 33
                if (r5 != r6) goto L_0x04b6
                int r5 = r2.length
                r6 = 5
                if (r5 != r6) goto L_0x04b0
                r5 = 0
                r7 = r85[r5]
                r9 = 1
                r10 = r85[r9]
                r12 = 2
                r13 = r85[r12]
                r15 = 3
                r16 = r85[r15]
                r15 = 4
                r19 = r85[r15]
                r21 = r85[r6]
                r23 = 6
                r24 = r85[r23]
                r26 = 7
                r27 = r85[r26]
                r6 = 8
                r30 = r85[r6]
                r6 = 9
                r33 = r85[r6]
                r6 = 10
                r36 = r85[r6]
                r38 = 11
                r39 = r85[r38]
                r6 = 12
                r42 = r85[r6]
                r6 = 13
                r45 = r85[r6]
                r47 = 14
                r48 = r85[r47]
                r50 = 15
                r51 = r85[r50]
                r53 = r1[r5]
                long r7 = r7 + r53
                r53 = r1[r9]
                long r10 = r10 + r53
                r53 = r1[r12]
                long r13 = r13 + r53
                r18 = 3
                r53 = r1[r18]
                long r16 = r16 + r53
                r53 = r1[r15]
                long r19 = r19 + r53
                r29 = 5
                r53 = r1[r29]
                long r21 = r21 + r53
                r53 = r1[r23]
                long r24 = r24 + r53
                r53 = r1[r26]
                long r27 = r27 + r53
                r32 = 8
                r53 = r1[r32]
                long r30 = r30 + r53
                r35 = 9
                r53 = r1[r35]
                long r33 = r33 + r53
                r41 = 10
                r53 = r1[r41]
                long r36 = r36 + r53
                r53 = r1[r38]
                long r39 = r39 + r53
                r44 = 12
                r53 = r1[r44]
                long r42 = r42 + r53
                r53 = r1[r6]
                r55 = r2[r5]
                long r53 = r53 + r55
                long r45 = r45 + r53
                r53 = r1[r47]
                r55 = r2[r9]
                long r53 = r53 + r55
                long r48 = r48 + r53
                r53 = r1[r50]
                long r51 = r51 + r53
                r5 = r16
                r57 = r21
                r59 = r27
                r61 = r33
                r63 = r39
                r65 = r45
                r67 = r51
            L_0x00b2:
                r12 = 20
                if (r9 >= r12) goto L_0x0473
                r27 = r3[r9]
                r28 = r4[r9]
                long r7 = r7 + r10
                r12 = 24
                long r10 = org.bouncycastle.crypto.engines.l1.k(r10, r12, r7)
                long r13 = r13 + r5
                r12 = 13
                long r5 = org.bouncycastle.crypto.engines.l1.k(r5, r12, r13)
                r12 = r1
                r33 = r3
                r34 = r4
                r3 = r57
                long r0 = r19 + r3
                r15 = 8
                long r3 = org.bouncycastle.crypto.engines.l1.k(r3, r15, r0)
                r40 = r9
                r45 = r10
                r51 = r12
                r9 = r59
                long r11 = r24 + r9
                r15 = 47
                long r9 = org.bouncycastle.crypto.engines.l1.k(r9, r15, r11)
                r52 = r2
                r19 = r3
                r53 = r5
                r2 = r61
                long r4 = r30 + r2
                r6 = 8
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r4)
                r24 = r4
                r55 = r9
                r4 = r63
                long r9 = r36 + r4
                r6 = 17
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r6, r9)
                r57 = r0
                r30 = r9
                r9 = r65
                long r0 = r42 + r9
                r6 = 22
                long r9 = org.bouncycastle.crypto.engines.l1.k(r9, r6, r0)
                r36 = r0
                r59 = r4
                r0 = r67
                long r4 = r48 + r0
                r6 = 37
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r4)
                long r7 = r7 + r2
                r6 = 38
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r7)
                long r13 = r13 + r9
                r6 = 19
                long r9 = org.bouncycastle.crypto.engines.l1.k(r9, r6, r13)
                long r11 = r11 + r59
                r48 = r2
                r2 = r59
                r6 = 10
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r11)
                r59 = r2
                long r2 = r57 + r0
                r6 = 55
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r2)
                r57 = r9
                long r9 = r30 + r55
                r6 = 49
                r30 = r0
                r0 = r55
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r9)
                r55 = r9
                long r9 = r36 + r53
                r6 = 18
                r36 = r11
                r11 = r53
                long r11 = org.bouncycastle.crypto.engines.l1.k(r11, r6, r9)
                long r4 = r4 + r19
                r6 = 23
                r53 = r9
                r9 = r19
                long r9 = org.bouncycastle.crypto.engines.l1.k(r9, r6, r4)
                r19 = r4
                long r4 = r24 + r45
                r6 = 52
                r24 = r2
                r2 = r45
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r4)
                long r7 = r7 + r0
                r6 = 33
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r7)
                long r13 = r13 + r9
                r6 = 4
                long r9 = org.bouncycastle.crypto.engines.l1.k(r9, r6, r13)
                r45 = r0
                long r0 = r24 + r11
                r6 = 51
                long r11 = org.bouncycastle.crypto.engines.l1.k(r11, r6, r0)
                r24 = r11
                long r11 = r36 + r2
                r6 = 13
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r11)
                r36 = r9
                long r9 = r53 + r30
                r6 = 34
                r53 = r2
                r2 = r30
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r9)
                r30 = r9
                long r9 = r19 + r57
                r6 = 41
                r19 = r0
                r0 = r57
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r9)
                long r4 = r4 + r59
                r15 = 59
                r61 = r7
                r6 = r59
                long r6 = org.bouncycastle.crypto.engines.l1.k(r6, r15, r4)
                r58 = r9
                long r8 = r55 + r48
                r15 = 17
                r55 = r11
                r10 = r48
                long r10 = org.bouncycastle.crypto.engines.l1.k(r10, r15, r8)
                r48 = r8
                long r8 = r61 + r2
                r15 = 5
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r15, r8)
                long r13 = r13 + r6
                r15 = 20
                long r6 = org.bouncycastle.crypto.engines.l1.k(r6, r15, r13)
                r60 = r13
                long r12 = r55 + r0
                r14 = 48
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r14, r12)
                long r14 = r19 + r10
                r19 = r2
                r2 = 41
                long r10 = org.bouncycastle.crypto.engines.l1.k(r10, r2, r14)
                long r2 = r58 + r53
                r55 = r0
                r0 = r53
                r53 = r6
                r6 = 47
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r2)
                long r4 = r4 + r36
                r6 = 28
                r58 = r2
                r2 = r36
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r4)
                long r6 = r48 + r24
                r36 = r10
                r10 = 16
                r48 = r4
                r4 = r24
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r10, r6)
                long r10 = r30 + r45
                r30 = r6
                r6 = 25
                r62 = r12
                r12 = r45
                long r6 = org.bouncycastle.crypto.engines.l1.k(r12, r6, r10)
                r12 = r51[r27]
                long r8 = r8 + r12
                int r12 = r27 + 1
                r45 = r51[r12]
                long r0 = r0 + r45
                int r13 = r27 + 2
                r45 = r51[r13]
                long r45 = r60 + r45
                int r25 = r27 + 3
                r60 = r51[r25]
                long r4 = r4 + r60
                int r60 = r27 + 4
                r64 = r51[r60]
                long r14 = r14 + r64
                int r61 = r27 + 5
                r64 = r51[r61]
                long r2 = r2 + r64
                int r64 = r27 + 6
                r65 = r51[r64]
                long r62 = r62 + r65
                int r65 = r27 + 7
                r66 = r51[r65]
                long r6 = r6 + r66
                int r66 = r27 + 8
                r67 = r51[r66]
                long r48 = r48 + r67
                int r67 = r27 + 9
                r68 = r51[r67]
                r70 = r12
                r71 = r13
                long r12 = r36 + r68
                int r36 = r27 + 10
                r68 = r51[r36]
                long r30 = r30 + r68
                int r37 = r27 + 11
                r68 = r51[r37]
                r72 = r12
                long r12 = r53 + r68
                int r53 = r27 + 12
                r68 = r51[r53]
                long r10 = r10 + r68
                int r54 = r27 + 13
                r68 = r51[r54]
                r74 = r52[r28]
                long r68 = r68 + r74
                r74 = r10
                long r10 = r55 + r68
                int r55 = r27 + 14
                r68 = r51[r55]
                int r56 = r28 + 1
                r76 = r52[r56]
                long r68 = r68 + r76
                long r58 = r58 + r68
                int r68 = r27 + 15
                r76 = r51[r68]
                r78 = r10
                r80 = r12
                r10 = r40
                long r11 = (long) r10
                long r76 = r76 + r11
                r82 = r11
                long r10 = r19 + r76
                long r12 = r8 + r0
                r8 = 41
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r8, r12)
                long r8 = r45 + r4
                r19 = r0
                r0 = 9
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r0, r8)
                long r14 = r14 + r2
                r0 = 37
                long r1 = org.bouncycastle.crypto.engines.l1.k(r2, r0, r14)
                r45 = r1
                long r0 = r62 + r6
                r2 = 31
                long r6 = org.bouncycastle.crypto.engines.l1.k(r6, r2, r0)
                long r2 = r48 + r72
                r48 = r4
                r4 = r72
                r72 = r6
                r6 = 12
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r6, r2)
                long r6 = r30 + r80
                r30 = r2
                r76 = r14
                r2 = r80
                r14 = 47
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r14, r6)
                long r14 = r74 + r78
                r74 = r6
                r6 = 44
                r80 = r0
                r0 = r78
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r14)
                long r6 = r58 + r10
                r58 = r14
                r14 = 30
                long r10 = org.bouncycastle.crypto.engines.l1.k(r10, r14, r6)
                long r12 = r12 + r4
                r14 = 16
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r14, r12)
                long r8 = r8 + r0
                r14 = 34
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r14, r8)
                long r14 = r80 + r2
                r78 = r4
                r4 = 56
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r4, r14)
                long r4 = r76 + r10
                r76 = r2
                r2 = 51
                long r2 = org.bouncycastle.crypto.engines.l1.k(r10, r2, r4)
                long r10 = r74 + r72
                r74 = r0
                r0 = r72
                r72 = r2
                r2 = 4
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r2, r10)
                long r2 = r58 + r48
                r58 = r10
                r10 = 53
                r80 = r14
                r14 = r48
                long r10 = org.bouncycastle.crypto.engines.l1.k(r14, r10, r2)
                long r6 = r6 + r45
                r14 = 42
                r48 = r2
                r2 = r45
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r14, r6)
                long r14 = r30 + r19
                r30 = r6
                r6 = r19
                r19 = r4
                r4 = 41
                long r4 = org.bouncycastle.crypto.engines.l1.k(r6, r4, r14)
                long r12 = r12 + r0
                r6 = 31
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r6, r12)
                long r8 = r8 + r2
                r6 = 44
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r8)
                long r6 = r19 + r10
                r19 = r0
                r0 = 47
                long r0 = org.bouncycastle.crypto.engines.l1.k(r10, r0, r6)
                long r10 = r80 + r4
                r45 = r0
                r0 = 46
                long r0 = org.bouncycastle.crypto.engines.l1.k(r4, r0, r10)
                long r4 = r48 + r72
                r48 = r2
                r2 = 19
                r80 = r0
                r0 = r72
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r2, r4)
                long r2 = r30 + r74
                r30 = r4
                r4 = 42
                r72 = r6
                r5 = r74
                long r4 = org.bouncycastle.crypto.engines.l1.k(r5, r4, r2)
                long r14 = r14 + r76
                r6 = 44
                r74 = r2
                r2 = r76
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r6, r14)
                long r6 = r58 + r78
                r57 = r14
                r14 = 25
                r76 = r4
                r4 = r78
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r14, r6)
                long r12 = r12 + r0
                r14 = 9
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r14, r12)
                long r8 = r8 + r2
                r14 = 48
                long r2 = org.bouncycastle.crypto.engines.l1.k(r2, r14, r8)
                long r10 = r10 + r76
                r14 = 35
                r78 = r0
                r0 = r76
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r14, r10)
                long r14 = r72 + r4
                r72 = r0
                r0 = 52
                long r0 = org.bouncycastle.crypto.engines.l1.k(r4, r0, r14)
                long r4 = r74 + r80
                r74 = r2
                r2 = 23
                r76 = r0
                r0 = r80
                long r0 = org.bouncycastle.crypto.engines.l1.k(r0, r2, r4)
                long r2 = r57 + r48
                r57 = r4
                r4 = r48
                r48 = r10
                r10 = 31
                long r4 = org.bouncycastle.crypto.engines.l1.k(r4, r10, r2)
                long r6 = r6 + r45
                r42 = r2
                r10 = r45
                r2 = 37
                long r2 = org.bouncycastle.crypto.engines.l1.k(r10, r2, r6)
                long r10 = r30 + r19
                r30 = r6
                r6 = r19
                r19 = r4
                r4 = 20
                long r4 = org.bouncycastle.crypto.engines.l1.k(r6, r4, r10)
                r6 = r51[r70]
                long r6 = r6 + r12
                r12 = r51[r71]
                long r0 = r0 + r12
                r12 = r51[r25]
                long r8 = r8 + r12
                r12 = r51[r60]
                long r2 = r2 + r12
                r12 = r51[r61]
                long r12 = r12 + r14
                r14 = r51[r64]
                long r14 = r19 + r14
                r19 = r51[r65]
                long r19 = r48 + r19
                r45 = r51[r66]
                long r59 = r4 + r45
                r4 = r51[r67]
                long r4 = r42 + r4
                r42 = r51[r36]
                long r61 = r76 + r42
                r36 = r51[r37]
                long r36 = r30 + r36
                r30 = r51[r53]
                long r63 = r74 + r30
                r30 = r51[r54]
                long r42 = r10 + r30
                r10 = r51[r55]
                r30 = r52[r56]
                long r10 = r10 + r30
                long r65 = r72 + r10
                r10 = r51[r68]
                r22 = 2
                int r28 = r28 + 2
                r30 = r52[r28]
                long r10 = r10 + r30
                long r48 = r57 + r10
                r10 = 16
                int r27 = r27 + 16
                r10 = r51[r27]
                long r10 = r10 + r82
                r24 = 1
                long r10 = r10 + r24
                long r67 = r78 + r10
                int r10 = r40 + 2
                r30 = r4
                r57 = r14
                r24 = r19
                r4 = r34
                r15 = 4
                r19 = r12
                r13 = r8
                r9 = r10
                r10 = r0
                r7 = r6
                r1 = r51
                r0 = r84
                r5 = r2
                r3 = r33
                r2 = r52
                goto L_0x00b2
            L_0x0473:
                r15 = r5
                r11 = r10
                r27 = r57
                r2 = r61
                r4 = r63
                r9 = r65
                r0 = r67
                r6 = 0
                r86[r6] = r7
                r6 = 1
                r86[r6] = r11
                r6 = 2
                r86[r6] = r13
                r6 = 3
                r86[r6] = r15
                r6 = 4
                r86[r6] = r19
                r6 = 5
                r86[r6] = r27
                r86[r23] = r24
                r86[r26] = r59
                r6 = 8
                r86[r6] = r30
                r6 = 9
                r86[r6] = r2
                r2 = 10
                r86[r2] = r36
                r86[r38] = r4
                r2 = 12
                r86[r2] = r42
                r2 = 13
                r86[r2] = r9
                r86[r47] = r48
                r86[r50] = r0
                return
            L_0x04b0:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>()
                throw r0
            L_0x04b6:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.engines.l1.a.b(long[], long[]):void");
        }
    }

    private static final class b extends d {

        /* renamed from: c  reason: collision with root package name */
        private static final int f50026c = 14;

        /* renamed from: d  reason: collision with root package name */
        private static final int f50027d = 16;

        /* renamed from: e  reason: collision with root package name */
        private static final int f50028e = 52;

        /* renamed from: f  reason: collision with root package name */
        private static final int f50029f = 57;

        /* renamed from: g  reason: collision with root package name */
        private static final int f50030g = 23;

        /* renamed from: h  reason: collision with root package name */
        private static final int f50031h = 40;

        /* renamed from: i  reason: collision with root package name */
        private static final int f50032i = 5;

        /* renamed from: j  reason: collision with root package name */
        private static final int f50033j = 37;

        /* renamed from: k  reason: collision with root package name */
        private static final int f50034k = 25;

        /* renamed from: l  reason: collision with root package name */
        private static final int f50035l = 33;

        /* renamed from: m  reason: collision with root package name */
        private static final int f50036m = 46;

        /* renamed from: n  reason: collision with root package name */
        private static final int f50037n = 12;

        /* renamed from: o  reason: collision with root package name */
        private static final int f50038o = 58;

        /* renamed from: p  reason: collision with root package name */
        private static final int f50039p = 22;

        /* renamed from: q  reason: collision with root package name */
        private static final int f50040q = 32;

        /* renamed from: r  reason: collision with root package name */
        private static final int f50041r = 32;

        public b(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        /* access modifiers changed from: package-private */
        public void a(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.f50067b;
            long[] jArr4 = this.f50066a;
            int[] c10 = l1.f49979t;
            int[] e10 = l1.f49980u;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                boolean z10 = false;
                long j10 = jArr[0];
                long j11 = jArr[1];
                long j12 = jArr[2];
                long j13 = jArr[3];
                int i10 = 17;
                for (int i11 = 1; i10 >= i11; i11 = 1) {
                    int i12 = c10[i10];
                    int i13 = e10[i10];
                    int i14 = i12 + 1;
                    long j14 = j10 - jArr3[i14];
                    int i15 = i12 + 2;
                    int i16 = i13 + 1;
                    long j15 = j11 - (jArr3[i15] + jArr4[i16]);
                    int i17 = i12 + 3;
                    long j16 = j12 - (jArr3[i17] + jArr4[i13 + 2]);
                    long j17 = (long) i10;
                    long o10 = l1.o(j13 - ((jArr3[i12 + 4] + j17) + 1), 32, j14);
                    long j18 = j14 - o10;
                    int[] iArr = c10;
                    long o11 = l1.o(j15, 32, j16);
                    long j19 = j16 - o11;
                    long o12 = l1.o(o11, 58, j18);
                    long j20 = j18 - o12;
                    long o13 = l1.o(o10, 22, j19);
                    long j21 = j19 - o13;
                    long o14 = l1.o(o13, 46, j20);
                    long j22 = j20 - o14;
                    long o15 = l1.o(o12, 12, j21);
                    long j23 = j21 - o15;
                    long o16 = l1.o(o15, 25, j22);
                    long o17 = l1.o(o14, 33, j23);
                    long j24 = (j22 - o16) - jArr3[i12];
                    long j25 = o16 - (jArr3[i14] + jArr4[i13]);
                    long j26 = (j23 - o17) - (jArr3[i15] + jArr4[i16]);
                    long o18 = l1.o(o17 - (jArr3[i17] + j17), 5, j24);
                    long j27 = j24 - o18;
                    long o19 = l1.o(j25, 37, j26);
                    long j28 = j26 - o19;
                    long o20 = l1.o(o19, 23, j27);
                    long j29 = j27 - o20;
                    long o21 = l1.o(o18, 40, j28);
                    long j30 = j28 - o21;
                    long o22 = l1.o(o21, 52, j29);
                    long j31 = j29 - o22;
                    long o23 = l1.o(o20, 57, j30);
                    long j32 = j30 - o23;
                    long o24 = l1.o(o23, 14, j31);
                    j10 = j31 - o24;
                    j13 = l1.o(o22, 16, j32);
                    j12 = j32 - j13;
                    i10 -= 2;
                    j11 = o24;
                    c10 = iArr;
                    e10 = e10;
                    z10 = false;
                }
                char c11 = z10;
                long j33 = j11 - (jArr3[1] + jArr4[c11]);
                long j34 = j12 - (jArr3[2] + jArr4[1]);
                jArr2[c11] = j10 - jArr3[c11];
                jArr2[1] = j33;
                jArr2[2] = j34;
                jArr2[3] = j13 - jArr3[3];
            } else {
                throw new IllegalArgumentException();
            }
        }

        /* access modifiers changed from: package-private */
        public void b(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.f50067b;
            long[] jArr4 = this.f50066a;
            int[] c10 = l1.f49979t;
            int[] e10 = l1.f49980u;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j10 = jArr[0];
                long j11 = jArr[1];
                long j12 = jArr[2];
                long j13 = jArr[3];
                long j14 = j10 + jArr3[0];
                long j15 = j11 + jArr3[1] + jArr4[0];
                long j16 = j12 + jArr3[2] + jArr4[1];
                int i10 = 1;
                long j17 = j13 + jArr3[3];
                while (i10 < 18) {
                    int i11 = c10[i10];
                    int i12 = e10[i10];
                    long j18 = j14 + j15;
                    long k10 = l1.k(j15, 14, j18);
                    long j19 = j16 + j17;
                    long k11 = l1.k(j17, 16, j19);
                    long j20 = j18 + k11;
                    long k12 = l1.k(k11, 52, j20);
                    long j21 = j19 + k10;
                    long k13 = l1.k(k10, 57, j21);
                    long j22 = j20 + k13;
                    long k14 = l1.k(k13, 23, j22);
                    long j23 = j21 + k12;
                    long k15 = l1.k(k12, 40, j23);
                    long j24 = j22 + k15;
                    long k16 = l1.k(k15, 5, j24);
                    long j25 = j23 + k14;
                    long k17 = l1.k(k14, 37, j25);
                    long j26 = j24 + jArr3[i11];
                    int i13 = i11 + 1;
                    long j27 = k17 + jArr3[i13] + jArr4[i12];
                    int i14 = i11 + 2;
                    int i15 = i12 + 1;
                    long j28 = j25 + jArr3[i14] + jArr4[i15];
                    int i16 = i11 + 3;
                    int[] iArr = c10;
                    long j29 = (long) i10;
                    long j30 = k16 + jArr3[i16] + j29;
                    long j31 = j26 + j27;
                    long k18 = l1.k(j27, 25, j31);
                    long j32 = j28 + j30;
                    long k19 = l1.k(j30, 33, j32);
                    long j33 = j31 + k19;
                    long k20 = l1.k(k19, 46, j33);
                    long j34 = j32 + k18;
                    long k21 = l1.k(k18, 12, j34);
                    long j35 = j33 + k21;
                    long k22 = l1.k(k21, 58, j35);
                    long j36 = j34 + k20;
                    long k23 = l1.k(k20, 22, j36);
                    long j37 = j35 + k23;
                    long k24 = l1.k(k23, 32, j37);
                    long j38 = j36 + k22;
                    long k25 = l1.k(k22, 32, j38);
                    j14 = j37 + jArr3[i13];
                    j15 = k25 + jArr3[i14] + jArr4[i15];
                    j16 = j38 + jArr3[i16] + jArr4[i12 + 2];
                    j17 = k24 + jArr3[i11 + 4] + j29 + 1;
                    i10 += 2;
                    c10 = iArr;
                    e10 = e10;
                }
                jArr2[0] = j14;
                jArr2[1] = j15;
                jArr2[2] = j16;
                jArr2[3] = j17;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    private static final class c extends d {
        private static final int A = 25;
        private static final int B = 29;
        private static final int C = 39;
        private static final int D = 43;
        private static final int E = 8;
        private static final int F = 35;
        private static final int G = 56;
        private static final int H = 22;

        /* renamed from: c  reason: collision with root package name */
        private static final int f50042c = 46;

        /* renamed from: d  reason: collision with root package name */
        private static final int f50043d = 36;

        /* renamed from: e  reason: collision with root package name */
        private static final int f50044e = 19;

        /* renamed from: f  reason: collision with root package name */
        private static final int f50045f = 37;

        /* renamed from: g  reason: collision with root package name */
        private static final int f50046g = 33;

        /* renamed from: h  reason: collision with root package name */
        private static final int f50047h = 27;

        /* renamed from: i  reason: collision with root package name */
        private static final int f50048i = 14;

        /* renamed from: j  reason: collision with root package name */
        private static final int f50049j = 42;

        /* renamed from: k  reason: collision with root package name */
        private static final int f50050k = 17;

        /* renamed from: l  reason: collision with root package name */
        private static final int f50051l = 49;

        /* renamed from: m  reason: collision with root package name */
        private static final int f50052m = 36;

        /* renamed from: n  reason: collision with root package name */
        private static final int f50053n = 39;

        /* renamed from: o  reason: collision with root package name */
        private static final int f50054o = 44;

        /* renamed from: p  reason: collision with root package name */
        private static final int f50055p = 9;

        /* renamed from: q  reason: collision with root package name */
        private static final int f50056q = 54;

        /* renamed from: r  reason: collision with root package name */
        private static final int f50057r = 56;

        /* renamed from: s  reason: collision with root package name */
        private static final int f50058s = 39;

        /* renamed from: t  reason: collision with root package name */
        private static final int f50059t = 30;

        /* renamed from: u  reason: collision with root package name */
        private static final int f50060u = 34;

        /* renamed from: v  reason: collision with root package name */
        private static final int f50061v = 24;

        /* renamed from: w  reason: collision with root package name */
        private static final int f50062w = 13;

        /* renamed from: x  reason: collision with root package name */
        private static final int f50063x = 50;

        /* renamed from: y  reason: collision with root package name */
        private static final int f50064y = 10;

        /* renamed from: z  reason: collision with root package name */
        private static final int f50065z = 17;

        protected c(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        public void a(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.f50067b;
            long[] jArr4 = this.f50066a;
            int[] f10 = l1.f49977r;
            int[] e10 = l1.f49980u;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                boolean z10 = false;
                long j10 = jArr[0];
                int i10 = 1;
                long j11 = jArr[1];
                long j12 = jArr[2];
                long j13 = jArr[3];
                long j14 = jArr[4];
                long j15 = jArr[5];
                long j16 = jArr[6];
                long j17 = jArr[7];
                int i11 = 17;
                while (i11 >= i10) {
                    int i12 = f10[i11];
                    int i13 = e10[i11];
                    int i14 = i12 + 1;
                    long j18 = j10 - jArr3[i14];
                    int i15 = i12 + 2;
                    long j19 = j11 - jArr3[i15];
                    int i16 = i12 + 3;
                    long j20 = j12 - jArr3[i16];
                    int i17 = i12 + 4;
                    long j21 = j13 - jArr3[i17];
                    int i18 = i12 + 5;
                    long j22 = j14 - jArr3[i18];
                    int i19 = i12 + 6;
                    int i20 = i13 + 1;
                    long j23 = j15 - (jArr3[i19] + jArr4[i20]);
                    int i21 = i12 + 7;
                    int[] iArr = f10;
                    int[] iArr2 = e10;
                    long j24 = j16 - (jArr3[i21] + jArr4[i13 + 2]);
                    long[] jArr5 = jArr3;
                    long j25 = (long) i11;
                    long j26 = j25;
                    int i22 = i11;
                    long j27 = j21;
                    long o10 = l1.o(j19, 8, j24);
                    long j28 = j24 - o10;
                    long o11 = l1.o(j17 - ((jArr3[i12 + 8] + j25) + 1), 35, j18);
                    long j29 = j18 - o11;
                    long j30 = o11;
                    long j31 = j20;
                    long o12 = l1.o(j23, 56, j31);
                    long j32 = j31 - o12;
                    long o13 = l1.o(j27, 22, j22);
                    long j33 = j22 - o13;
                    long o14 = l1.o(o10, 25, j33);
                    long j34 = j33 - o14;
                    long o15 = l1.o(o13, 29, j28);
                    long j35 = j28 - o15;
                    long o16 = l1.o(o12, 39, j29);
                    long j36 = o15;
                    long j37 = j30;
                    long j38 = j29 - o16;
                    long j39 = j32;
                    long o17 = l1.o(j37, 43, j39);
                    long j40 = j39 - o17;
                    long o18 = l1.o(o14, 13, j40);
                    long j41 = j40 - o18;
                    long o19 = l1.o(o17, 50, j34);
                    long j42 = j34 - o19;
                    long o20 = l1.o(o16, 10, j35);
                    long j43 = j35 - o20;
                    long j44 = o19;
                    long j45 = j38;
                    long o21 = l1.o(j36, 17, j45);
                    long j46 = j45 - o21;
                    long o22 = l1.o(o18, 39, j46);
                    long o23 = l1.o(o21, 30, j41);
                    long o24 = l1.o(o20, 34, j42);
                    long j47 = j42 - o24;
                    long j48 = o24;
                    long o25 = l1.o(j44, 24, j43);
                    long j49 = (j46 - o22) - jArr5[i12];
                    long j50 = o22 - jArr5[i14];
                    long j51 = (j41 - o23) - jArr5[i15];
                    long j52 = o23 - jArr5[i16];
                    long j53 = j47 - jArr5[i17];
                    long j54 = j52;
                    long j55 = (j43 - o25) - (jArr5[i19] + jArr4[i20]);
                    long o26 = l1.o(j50, 44, j55);
                    long j56 = j55 - o26;
                    long o27 = l1.o(o25 - (jArr5[i21] + j26), 9, j49);
                    long j57 = j49 - o27;
                    long o28 = l1.o(j48 - (jArr5[i18] + jArr4[i13]), 54, j51);
                    long j58 = j51 - o28;
                    long o29 = l1.o(j54, 56, j53);
                    long j59 = j53 - o29;
                    long o30 = l1.o(o26, 17, j59);
                    long j60 = j59 - o30;
                    long o31 = l1.o(o29, 49, j56);
                    long j61 = j56 - o31;
                    long o32 = l1.o(o28, 36, j57);
                    long j62 = j57 - o32;
                    long j63 = j58;
                    long o33 = l1.o(o27, 39, j63);
                    long j64 = j63 - o33;
                    long o34 = l1.o(o30, 33, j64);
                    long j65 = j64 - o34;
                    long o35 = l1.o(o33, 27, j60);
                    long j66 = j60 - o35;
                    long o36 = l1.o(o32, 14, j61);
                    long[] jArr6 = jArr4;
                    long j67 = j62;
                    long o37 = l1.o(o31, 42, j67);
                    long j68 = j67 - o37;
                    long o38 = l1.o(o34, 46, j68);
                    long j69 = j68 - o38;
                    j13 = l1.o(o37, 36, j65);
                    long o39 = l1.o(o36, 19, j66);
                    j14 = j66 - o39;
                    long j70 = j61 - o36;
                    j17 = l1.o(o35, 37, j70);
                    j16 = j70 - j17;
                    j12 = j65 - j13;
                    j11 = o38;
                    j15 = o39;
                    i11 = i22 - 2;
                    e10 = iArr2;
                    jArr3 = jArr5;
                    z10 = false;
                    i10 = 1;
                    j10 = j69;
                    jArr4 = jArr6;
                    f10 = iArr;
                }
                long[] jArr7 = jArr3;
                long[] jArr8 = jArr4;
                char c10 = z10;
                long j71 = j10 - jArr7[c10];
                long j72 = j11 - jArr7[1];
                long j73 = j12 - jArr7[2];
                long j74 = j13 - jArr7[3];
                long j75 = j14 - jArr7[4];
                long j76 = j16 - (jArr7[6] + jArr8[1]);
                jArr2[c10] = j71;
                jArr2[1] = j72;
                jArr2[2] = j73;
                jArr2[3] = j74;
                jArr2[4] = j75;
                jArr2[5] = j15 - (jArr7[5] + jArr8[c10]);
                jArr2[6] = j76;
                jArr2[7] = j17 - jArr7[7];
            } else {
                throw new IllegalArgumentException();
            }
        }

        public void b(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.f50067b;
            long[] jArr4 = this.f50066a;
            int[] f10 = l1.f49977r;
            int[] e10 = l1.f49980u;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j10 = jArr[0];
                long j11 = jArr[1];
                long j12 = jArr[2];
                long j13 = jArr[3];
                long j14 = jArr[4];
                long j15 = jArr[5];
                long j16 = jArr[6];
                long j17 = jArr[7];
                long j18 = j10 + jArr3[0];
                long j19 = j11 + jArr3[1];
                long j20 = j12 + jArr3[2];
                long j21 = j13 + jArr3[3];
                long j22 = j14 + jArr3[4];
                long j23 = j15 + jArr3[5] + jArr4[0];
                long j24 = j16 + jArr3[6] + jArr4[1];
                int i10 = 1;
                long j25 = j21;
                long j26 = j23;
                long j27 = j17 + jArr3[7];
                while (i10 < 18) {
                    int i11 = f10[i10];
                    int i12 = e10[i10];
                    long j28 = j18 + j19;
                    long k10 = l1.k(j19, 46, j28);
                    long j29 = j20 + j25;
                    long k11 = l1.k(j25, 36, j29);
                    int[] iArr = e10;
                    long j30 = j26;
                    int[] iArr2 = f10;
                    long j31 = j22 + j30;
                    long k12 = l1.k(j30, 19, j31);
                    long[] jArr5 = jArr3;
                    long j32 = k11;
                    long j33 = j27;
                    long j34 = j24 + j33;
                    int[] iArr3 = iArr2;
                    long k13 = l1.k(j33, 37, j34);
                    int i13 = i10;
                    long j35 = j29 + k10;
                    long k14 = l1.k(k10, 33, j35);
                    long j36 = j31 + k13;
                    long k15 = l1.k(k13, 27, j36);
                    long j37 = j34 + k12;
                    long k16 = l1.k(k12, 14, j37);
                    int i14 = i11;
                    long j38 = j28 + j32;
                    int i15 = i13;
                    long j39 = k15;
                    long k17 = l1.k(j32, 42, j38);
                    long j40 = j36 + k14;
                    long k18 = l1.k(k14, 17, j40);
                    long j41 = j37 + k17;
                    long k19 = l1.k(k17, 49, j41);
                    long j42 = j38 + k16;
                    long k20 = l1.k(k16, 36, j42);
                    long j43 = j35 + j39;
                    long j44 = k19;
                    long k21 = l1.k(j39, 39, j43);
                    long j45 = j41 + k18;
                    long k22 = l1.k(k18, 44, j45);
                    long j46 = j42 + k21;
                    long k23 = l1.k(k21, 9, j46);
                    long j47 = j43 + k20;
                    long k24 = l1.k(k20, 54, j47);
                    long j48 = j40 + j44;
                    long j49 = k23;
                    long k25 = l1.k(j44, 56, j48);
                    long j50 = j46 + jArr5[i14];
                    int i16 = i14 + 1;
                    long j51 = k22 + jArr5[i16];
                    int i17 = i14 + 2;
                    long j52 = j47 + jArr5[i17];
                    int i18 = i14 + 3;
                    long j53 = k25 + jArr5[i18];
                    int i19 = i14 + 4;
                    long j54 = j48 + jArr5[i19];
                    int i20 = i14 + 5;
                    long j55 = k24 + jArr5[i20] + jArr4[i12];
                    int i21 = i14 + 6;
                    int i22 = i12 + 1;
                    int i23 = i14 + 7;
                    long j56 = j45 + jArr5[i21] + jArr4[i22];
                    long j57 = (long) i15;
                    long j58 = j57;
                    long j59 = j49 + jArr5[i23] + j57;
                    long j60 = j50 + j51;
                    long k26 = l1.k(j51, 39, j60);
                    long j61 = j52 + j53;
                    long k27 = l1.k(j53, 30, j61);
                    long j62 = j54 + j55;
                    long k28 = l1.k(j55, 34, j62);
                    long j63 = k27;
                    long j64 = j56 + j59;
                    long k29 = l1.k(j59, 24, j64);
                    long j65 = j61 + k26;
                    long k30 = l1.k(k26, 13, j65);
                    long j66 = j62 + k29;
                    long k31 = l1.k(k29, 50, j66);
                    long j67 = j64 + k28;
                    long k32 = l1.k(k28, 10, j67);
                    long j68 = j60 + j63;
                    long j69 = k31;
                    long k33 = l1.k(j63, 17, j68);
                    long j70 = j66 + k30;
                    long k34 = l1.k(k30, 25, j70);
                    long j71 = j67 + k33;
                    long k35 = l1.k(k33, 29, j71);
                    long j72 = j68 + k32;
                    long k36 = l1.k(k32, 39, j72);
                    long j73 = j65 + j69;
                    long[] jArr6 = jArr4;
                    long k37 = l1.k(j69, 43, j73);
                    long j74 = j71 + k34;
                    long k38 = l1.k(k34, 8, j74);
                    long j75 = j72 + k37;
                    long k39 = l1.k(k37, 35, j75);
                    long j76 = j73 + k36;
                    long k40 = l1.k(k36, 56, j76);
                    long j77 = k39;
                    long j78 = j70 + k35;
                    long k41 = l1.k(k35, 22, j78);
                    long j79 = j75 + jArr5[i16];
                    j19 = k38 + jArr5[i17];
                    long j80 = j76 + jArr5[i18];
                    j25 = k41 + jArr5[i19];
                    long j81 = j78 + jArr5[i20];
                    j26 = k40 + jArr5[i21] + jArr6[i22];
                    j24 = j74 + jArr5[i23] + jArr6[i12 + 2];
                    int i24 = i15 + 2;
                    j22 = j81;
                    j20 = j80;
                    j18 = j79;
                    f10 = iArr3;
                    jArr4 = jArr6;
                    j27 = j77 + jArr5[i14 + 8] + j58 + 1;
                    i10 = i24;
                    e10 = iArr;
                    jArr3 = jArr5;
                }
                jArr2[0] = j18;
                jArr2[1] = j19;
                jArr2[2] = j20;
                jArr2[3] = j25;
                jArr2[4] = j22;
                jArr2[5] = j26;
                jArr2[6] = j24;
                jArr2[7] = j27;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    private static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        protected final long[] f50066a;

        /* renamed from: b  reason: collision with root package name */
        protected final long[] f50067b;

        protected d(long[] jArr, long[] jArr2) {
            this.f50067b = jArr;
            this.f50066a = jArr2;
        }

        /* access modifiers changed from: package-private */
        public abstract void a(long[] jArr, long[] jArr2);

        /* access modifiers changed from: package-private */
        public abstract void b(long[] jArr, long[] jArr2);
    }

    static {
        int[] iArr = new int[80];
        f49977r = iArr;
        f49978s = new int[iArr.length];
        f49979t = new int[iArr.length];
        f49980u = new int[iArr.length];
        int i10 = 0;
        while (true) {
            int[] iArr2 = f49977r;
            if (i10 < iArr2.length) {
                f49978s[i10] = i10 % 17;
                iArr2[i10] = i10 % 9;
                f49979t[i10] = i10 % 5;
                f49980u[i10] = i10 % 3;
                i10++;
            } else {
                return;
            }
        }
    }

    public l1(int i10) {
        d dVar;
        long[] jArr = new long[5];
        this.f49984d = jArr;
        int i11 = i10 / 8;
        this.f49981a = i11;
        int i12 = i11 / 8;
        this.f49982b = i12;
        this.f49983c = new long[i12];
        long[] jArr2 = new long[((i12 * 2) + 1)];
        this.f49985e = jArr2;
        if (i10 == 256) {
            dVar = new b(jArr2, jArr);
        } else if (i10 == 512) {
            dVar = new c(jArr2, jArr);
        } else if (i10 == 1024) {
            dVar = new a(jArr2, jArr);
        } else {
            throw new IllegalArgumentException("Invalid blocksize - Threefish is defined with block size of 256, 512, or 1024 bits");
        }
        this.f49986f = dVar;
    }

    public static long h(byte[] bArr, int i10) {
        if (i10 + 8 <= bArr.length) {
            int i11 = i10 + 1;
            int i12 = i11 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            return ((((long) bArr[i16 + 1]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i11]) & 255) << 8) | ((((long) bArr[i12]) & 255) << 16) | ((((long) bArr[i13]) & 255) << 24) | ((((long) bArr[i14]) & 255) << 32) | ((((long) bArr[i15]) & 255) << 40) | ((((long) bArr[i16]) & 255) << 48);
        }
        throw new IllegalArgumentException();
    }

    static long k(long j10, int i10, long j11) {
        return ((j10 >>> (-i10)) | (j10 << i10)) ^ j11;
    }

    private void l(long[] jArr) {
        if (jArr.length == this.f49982b) {
            long j10 = f49976q;
            int i10 = 0;
            while (true) {
                int i11 = this.f49982b;
                if (i10 < i11) {
                    long[] jArr2 = this.f49985e;
                    long j11 = jArr[i10];
                    jArr2[i10] = j11;
                    j10 ^= j11;
                    i10++;
                } else {
                    long[] jArr3 = this.f49985e;
                    jArr3[i11] = j10;
                    System.arraycopy(jArr3, 0, jArr3, i11 + 1, i11);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Threefish key must be same size as block (" + this.f49982b + " words)");
        }
    }

    private void m(long[] jArr) {
        if (jArr.length == 2) {
            long[] jArr2 = this.f49984d;
            long j10 = jArr[0];
            jArr2[0] = j10;
            long j11 = jArr[1];
            jArr2[1] = j11;
            jArr2[2] = j10 ^ j11;
            jArr2[3] = j10;
            jArr2[4] = j11;
            return;
        }
        throw new IllegalArgumentException("Tweak must be 2 words.");
    }

    public static void n(long j10, byte[] bArr, int i10) {
        if (i10 + 8 <= bArr.length) {
            int i11 = i10 + 1;
            bArr[i10] = (byte) ((int) j10);
            int i12 = i11 + 1;
            bArr[i11] = (byte) ((int) (j10 >> 8));
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((int) (j10 >> 16));
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((int) (j10 >> 24));
            int i15 = i14 + 1;
            bArr[i14] = (byte) ((int) (j10 >> 32));
            int i16 = i15 + 1;
            bArr[i15] = (byte) ((int) (j10 >> 40));
            bArr[i16] = (byte) ((int) (j10 >> 48));
            bArr[i16 + 1] = (byte) ((int) (j10 >> 56));
            return;
        }
        throw new IllegalArgumentException();
    }

    static long o(long j10, int i10, long j11) {
        long j12 = j10 ^ j11;
        return (j12 << (-i10)) | (j12 >>> i10);
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        byte[] bArr;
        byte[] bArr2;
        long[] jArr;
        long[] jArr2 = null;
        if (kVar instanceof k2) {
            k2 k2Var = (k2) kVar;
            bArr2 = k2Var.a().a();
            bArr = k2Var.b();
        } else if (kVar instanceof n1) {
            bArr2 = ((n1) kVar).a();
            bArr = null;
        } else {
            throw new IllegalArgumentException("Invalid parameter passed to Threefish init - " + kVar.getClass().getName());
        }
        if (bArr2 == null) {
            jArr = null;
        } else if (bArr2.length == this.f49981a) {
            int i10 = this.f49982b;
            jArr = new long[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                jArr[i11] = h(bArr2, i11 * 8);
            }
        } else {
            throw new IllegalArgumentException("Threefish key must be same size as block (" + this.f49981a + " bytes)");
        }
        if (bArr != null) {
            if (bArr.length == 16) {
                jArr2 = new long[]{h(bArr, 0), h(bArr, 8)};
            } else {
                throw new IllegalArgumentException("Threefish tweak must be 16 bytes");
            }
        }
        i(z10, jArr, jArr2);
    }

    public String b() {
        return "Threefish-" + (this.f49981a * 8);
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12 = this.f49981a;
        if (i10 + i12 > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            int i13 = 0;
            for (int i14 = 0; i14 < this.f49981a; i14 += 8) {
                this.f49983c[i14 >> 3] = h(bArr, i10 + i14);
            }
            long[] jArr = this.f49983c;
            j(jArr, jArr);
            while (true) {
                int i15 = this.f49981a;
                if (i13 >= i15) {
                    return i15;
                }
                n(this.f49983c[i13 >> 3], bArr2, i11 + i13);
                i13 += 8;
            }
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public int getBlockSize() {
        return this.f49981a;
    }

    public void i(boolean z10, long[] jArr, long[] jArr2) {
        this.f49987g = z10;
        if (jArr != null) {
            l(jArr);
        }
        if (jArr2 != null) {
            m(jArr2);
        }
    }

    public int j(long[] jArr, long[] jArr2) throws DataLengthException, IllegalStateException {
        long[] jArr3 = this.f49985e;
        int i10 = this.f49982b;
        if (jArr3[i10] == 0) {
            throw new IllegalStateException("Threefish engine not initialised");
        } else if (jArr.length != i10) {
            throw new DataLengthException("Input buffer too short");
        } else if (jArr2.length == i10) {
            if (this.f49987g) {
                this.f49986f.b(jArr, jArr2);
            } else {
                this.f49986f.a(jArr, jArr2);
            }
            return this.f49982b;
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public void reset() {
    }
}
