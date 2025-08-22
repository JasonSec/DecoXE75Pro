package org.bouncycastle.math.ec;

import java.math.BigInteger;

public abstract class b0 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f99837a = "bc_wnaf";

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f99838b = {13, 41, 121, 337, 897, 2305};

    /* renamed from: c  reason: collision with root package name */
    private static final int f99839c = 16;

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f99840d = new byte[0];

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f99841e = new int[0];
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final i[] f99842f = new i[0];

    static class a implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99843a;

        a(int i10) {
            this.f99843a = i10;
        }

        public q a(q qVar) {
            a0 a0Var = qVar instanceof a0 ? (a0) qVar : null;
            if (a0Var == null || a0Var.b() != this.f99843a) {
                a0 a0Var2 = new a0();
                a0Var2.l(0);
                a0Var2.i(this.f99843a);
                if (a0Var != null) {
                    a0Var2.j(a0Var.c());
                    a0Var2.k(a0Var.d());
                    a0Var2.m(a0Var.f());
                    a0Var2.n(a0Var.g());
                }
                return a0Var2;
            }
            a0Var.l(0);
            return a0Var;
        }
    }

    static class b implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f99844a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f99845b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i f99846c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f99847d;

        b(int i10, boolean z10, i iVar, e eVar) {
            this.f99844a = i10;
            this.f99845b = z10;
            this.f99846c = iVar;
            this.f99847d = eVar;
        }

        private boolean b(a0 a0Var, int i10, int i11, boolean z10) {
            return a0Var != null && a0Var.g() >= Math.max(a0Var.b(), i10) && c(a0Var.c(), i11) && (!z10 || c(a0Var.d(), i11));
        }

        private boolean c(i[] iVarArr, int i10) {
            return iVarArr != null && iVarArr.length >= i10;
        }

        /* JADX WARNING: Removed duplicated region for block: B:44:0x00f2 A[LOOP:0: B:43:0x00f0->B:44:0x00f2, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0117 A[LOOP:1: B:54:0x0115->B:55:0x0117, LOOP_END] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public org.bouncycastle.math.ec.q a(org.bouncycastle.math.ec.q r14) {
            /*
                r13 = this;
                boolean r0 = r14 instanceof org.bouncycastle.math.ec.a0
                r1 = 0
                if (r0 == 0) goto L_0x0008
                org.bouncycastle.math.ec.a0 r14 = (org.bouncycastle.math.ec.a0) r14
                goto L_0x0009
            L_0x0008:
                r14 = r1
            L_0x0009:
                int r0 = r13.f99844a
                r2 = 16
                int r0 = java.lang.Math.min(r2, r0)
                r3 = 2
                int r0 = java.lang.Math.max(r3, r0)
                int r4 = r0 + -2
                r5 = 1
                int r4 = r5 << r4
                boolean r6 = r13.f99845b
                boolean r4 = r13.b(r14, r0, r4, r6)
                if (r4 == 0) goto L_0x0027
                r14.a()
                return r14
            L_0x0027:
                org.bouncycastle.math.ec.a0 r4 = new org.bouncycastle.math.ec.a0
                r4.<init>()
                if (r14 == 0) goto L_0x0049
                int r6 = r14.a()
                r4.l(r6)
                int r6 = r14.b()
                r4.i(r6)
                org.bouncycastle.math.ec.i[] r6 = r14.c()
                org.bouncycastle.math.ec.i[] r7 = r14.d()
                org.bouncycastle.math.ec.i r14 = r14.f()
                goto L_0x004c
            L_0x0049:
                r14 = r1
                r6 = r14
                r7 = r6
            L_0x004c:
                int r8 = r4.b()
                int r0 = java.lang.Math.max(r8, r0)
                int r0 = java.lang.Math.min(r2, r0)
                int r2 = r0 + -2
                int r2 = r5 << r2
                r8 = 0
                if (r6 != 0) goto L_0x0065
                org.bouncycastle.math.ec.i[] r6 = org.bouncycastle.math.ec.b0.f99842f
                r9 = r8
                goto L_0x0066
            L_0x0065:
                int r9 = r6.length
            L_0x0066:
                if (r9 >= r2) goto L_0x0103
                org.bouncycastle.math.ec.i[] r6 = org.bouncycastle.math.ec.b0.r(r6, r2)
                if (r2 != r5) goto L_0x0078
                org.bouncycastle.math.ec.i r1 = r13.f99846c
                org.bouncycastle.math.ec.i r1 = r1.B()
                r6[r8] = r1
                goto L_0x0103
            L_0x0078:
                if (r9 != 0) goto L_0x0080
                org.bouncycastle.math.ec.i r10 = r13.f99846c
                r6[r8] = r10
                r10 = r5
                goto L_0x0081
            L_0x0080:
                r10 = r9
            L_0x0081:
                if (r2 != r3) goto L_0x008d
                org.bouncycastle.math.ec.i r3 = r13.f99846c
                org.bouncycastle.math.ec.i r3 = r3.K()
                r6[r5] = r3
                goto L_0x00fc
            L_0x008d:
                int r5 = r10 + -1
                r5 = r6[r5]
                if (r14 != 0) goto L_0x00ef
                r14 = r6[r8]
                org.bouncycastle.math.ec.i r14 = r14.M()
                boolean r11 = r14.v()
                if (r11 != 0) goto L_0x00ef
                org.bouncycastle.math.ec.e r11 = r13.f99847d
                boolean r11 = org.bouncycastle.math.ec.c.o(r11)
                if (r11 == 0) goto L_0x00ef
                org.bouncycastle.math.ec.e r11 = r13.f99847d
                int r11 = r11.v()
                r12 = 64
                if (r11 < r12) goto L_0x00ef
                org.bouncycastle.math.ec.e r11 = r13.f99847d
                int r11 = r11.s()
                if (r11 == r3) goto L_0x00c0
                r3 = 3
                if (r11 == r3) goto L_0x00c0
                r3 = 4
                if (r11 == r3) goto L_0x00c0
                goto L_0x00ef
            L_0x00c0:
                org.bouncycastle.math.ec.f r1 = r14.s(r8)
                org.bouncycastle.math.ec.e r3 = r13.f99847d
                org.bouncycastle.math.ec.f r11 = r14.q()
                java.math.BigInteger r11 = r11.v()
                org.bouncycastle.math.ec.f r12 = r14.r()
                java.math.BigInteger r12 = r12.v()
                org.bouncycastle.math.ec.i r3 = r3.h(r11, r12)
                org.bouncycastle.math.ec.f r11 = r1.p()
                org.bouncycastle.math.ec.f r12 = r11.k(r1)
                org.bouncycastle.math.ec.i r5 = r5.F(r11)
                org.bouncycastle.math.ec.i r5 = r5.H(r12)
                if (r9 != 0) goto L_0x00f0
                r6[r8] = r5
                goto L_0x00f0
            L_0x00ef:
                r3 = r14
            L_0x00f0:
                if (r10 >= r2) goto L_0x00fc
                int r11 = r10 + 1
                org.bouncycastle.math.ec.i r5 = r5.a(r3)
                r6[r10] = r5
                r10 = r11
                goto L_0x00f0
            L_0x00fc:
                org.bouncycastle.math.ec.e r3 = r13.f99847d
                int r5 = r2 - r9
                r3.D(r6, r9, r5, r1)
            L_0x0103:
                boolean r1 = r13.f99845b
                if (r1 == 0) goto L_0x0122
                if (r7 != 0) goto L_0x010d
                org.bouncycastle.math.ec.i[] r1 = new org.bouncycastle.math.ec.i[r2]
            L_0x010b:
                r7 = r1
                goto L_0x0115
            L_0x010d:
                int r8 = r7.length
                if (r8 >= r2) goto L_0x0115
                org.bouncycastle.math.ec.i[] r1 = org.bouncycastle.math.ec.b0.r(r7, r2)
                goto L_0x010b
            L_0x0115:
                if (r8 >= r2) goto L_0x0122
                r1 = r6[r8]
                org.bouncycastle.math.ec.i r1 = r1.A()
                r7[r8] = r1
                int r8 = r8 + 1
                goto L_0x0115
            L_0x0122:
                r4.j(r6)
                r4.k(r7)
                r4.m(r14)
                r4.n(r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.b0.b.a(org.bouncycastle.math.ec.q):org.bouncycastle.math.ec.q");
        }
    }

    static class c implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f99848a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f99849b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ j f99850c;

        c(a0 a0Var, boolean z10, j jVar) {
            this.f99848a = a0Var;
            this.f99849b = z10;
            this.f99850c = jVar;
        }

        private boolean b(a0 a0Var, int i10, int i11, boolean z10) {
            return a0Var != null && a0Var.g() >= i10 && c(a0Var.c(), i11) && (!z10 || c(a0Var.d(), i11));
        }

        private boolean c(i[] iVarArr, int i10) {
            return iVarArr != null && iVarArr.length >= i10;
        }

        public q a(q qVar) {
            a0 a0Var = qVar instanceof a0 ? (a0) qVar : null;
            int g10 = this.f99848a.g();
            if (b(a0Var, g10, this.f99848a.c().length, this.f99849b)) {
                a0Var.a();
                return a0Var;
            }
            a0 a0Var2 = new a0();
            a0Var2.l(this.f99848a.e());
            i f10 = this.f99848a.f();
            if (f10 != null) {
                a0Var2.m(this.f99850c.a(f10));
            }
            i[] c10 = this.f99848a.c();
            int length = c10.length;
            i[] iVarArr = new i[length];
            for (int i10 = 0; i10 < c10.length; i10++) {
                iVarArr[i10] = this.f99850c.a(c10[i10]);
            }
            a0Var2.j(iVarArr);
            a0Var2.n(g10);
            if (this.f99849b) {
                i[] iVarArr2 = new i[length];
                for (int i11 = 0; i11 < length; i11++) {
                    iVarArr2[i11] = iVarArr[i11].A();
                }
                a0Var2.k(iVarArr2);
            }
            return a0Var2;
        }
    }

    public static void c(i iVar) {
        e i10 = iVar.i();
        if (i10 != null) {
            BigInteger y10 = i10.y();
            i10.E(iVar, f99837a, new a(Math.min(16, l(y10 == null ? i10.v() + 1 : y10.bitLength()) + 3)));
        }
    }

    public static int[] d(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        } else if (bigInteger.signum() == 0) {
            return f99841e;
        } else {
            BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
            int bitLength = add.bitLength();
            int i10 = bitLength >> 1;
            int[] iArr = new int[i10];
            BigInteger xor = add.xor(bigInteger);
            int i11 = bitLength - 1;
            int i12 = 0;
            int i13 = 1;
            int i14 = 0;
            while (i13 < i11) {
                if (!xor.testBit(i13)) {
                    i14++;
                } else {
                    iArr[i12] = i14 | ((bigInteger.testBit(i13) ? -1 : 1) << 16);
                    i13++;
                    i14 = 1;
                    i12++;
                }
                i13++;
            }
            int i15 = i12 + 1;
            iArr[i12] = 65536 | i14;
            return i10 > i15 ? t(iArr, i15) : iArr;
        }
    }

    public static int[] e(int i10, BigInteger bigInteger) {
        if (i10 == 2) {
            return d(bigInteger);
        }
        if (i10 < 2 || i10 > 16) {
            throw new IllegalArgumentException("'width' must be in the range [2, 16]");
        } else if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        } else if (bigInteger.signum() == 0) {
            return f99841e;
        } else {
            int bitLength = (bigInteger.bitLength() / i10) + 1;
            int[] iArr = new int[bitLength];
            int i11 = 1 << i10;
            int i12 = i11 - 1;
            int i13 = i11 >>> 1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i14) == z10) {
                    i14++;
                } else {
                    bigInteger = bigInteger.shiftRight(i14);
                    int intValue = bigInteger.intValue() & i12;
                    if (z10) {
                        intValue++;
                    }
                    z10 = (intValue & i13) != 0;
                    if (z10) {
                        intValue -= i11;
                    }
                    if (i15 > 0) {
                        i14--;
                    }
                    iArr[i15] = i14 | (intValue << 16);
                    i14 = i10;
                    i15++;
                }
            }
            return bitLength > i15 ? t(iArr, i15) : iArr;
        }
    }

    public static byte[] f(BigInteger bigInteger, BigInteger bigInteger2) {
        int max = Math.max(bigInteger.bitLength(), bigInteger2.bitLength()) + 1;
        byte[] bArr = new byte[max];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if ((i10 | i11) == 0 && bigInteger.bitLength() <= i12 && bigInteger2.bitLength() <= i12) {
                break;
            }
            int intValue = ((bigInteger.intValue() >>> i12) + i10) & 7;
            int intValue2 = ((bigInteger2.intValue() >>> i12) + i11) & 7;
            int i14 = intValue & 1;
            if (i14 != 0) {
                i14 -= intValue & 2;
                if (intValue + i14 == 4 && (intValue2 & 3) == 2) {
                    i14 = -i14;
                }
            }
            int i15 = intValue2 & 1;
            if (i15 != 0) {
                i15 -= intValue2 & 2;
                if (intValue2 + i15 == 4 && (intValue & 3) == 2) {
                    i15 = -i15;
                }
            }
            if ((i10 << 1) == i14 + 1) {
                i10 ^= 1;
            }
            if ((i11 << 1) == i15 + 1) {
                i11 ^= 1;
            }
            i12++;
            if (i12 == 30) {
                bigInteger = bigInteger.shiftRight(30);
                bigInteger2 = bigInteger2.shiftRight(30);
                i12 = 0;
            }
            bArr[i13] = (byte) ((i14 << 4) | (i15 & 15));
            i13++;
        }
        return max > i13 ? s(bArr, i13) : bArr;
    }

    public static byte[] g(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return f99840d;
        }
        BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
        int bitLength = add.bitLength() - 1;
        byte[] bArr = new byte[bitLength];
        BigInteger xor = add.xor(bigInteger);
        int i10 = 1;
        while (i10 < bitLength) {
            if (xor.testBit(i10)) {
                bArr[i10 - 1] = (byte) (bigInteger.testBit(i10) ? -1 : 1);
                i10++;
            }
            i10++;
        }
        bArr[bitLength - 1] = 1;
        return bArr;
    }

    public static byte[] h(int i10, BigInteger bigInteger) {
        if (i10 == 2) {
            return g(bigInteger);
        }
        if (i10 < 2 || i10 > 8) {
            throw new IllegalArgumentException("'width' must be in the range [2, 8]");
        } else if (bigInteger.signum() == 0) {
            return f99840d;
        } else {
            int bitLength = bigInteger.bitLength() + 1;
            byte[] bArr = new byte[bitLength];
            int i11 = 1 << i10;
            int i12 = i11 - 1;
            int i13 = i11 >>> 1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i14) == z10) {
                    i14++;
                } else {
                    bigInteger = bigInteger.shiftRight(i14);
                    int intValue = bigInteger.intValue() & i12;
                    if (z10) {
                        intValue++;
                    }
                    z10 = (intValue & i13) != 0;
                    if (z10) {
                        intValue -= i11;
                    }
                    if (i15 > 0) {
                        i14--;
                    }
                    int i16 = i15 + i14;
                    bArr[i16] = (byte) intValue;
                    i15 = i16 + 1;
                    i14 = i10;
                }
            }
            return bitLength > i15 ? s(bArr, i15) : bArr;
        }
    }

    public static int i(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static a0 j(i iVar) {
        return k(iVar.i().z(iVar, f99837a));
    }

    public static a0 k(q qVar) {
        if (qVar instanceof a0) {
            return (a0) qVar;
        }
        return null;
    }

    public static int l(int i10) {
        return o(i10, f99838b, 16);
    }

    public static int m(int i10, int i11) {
        return o(i10, f99838b, i11);
    }

    public static int n(int i10, int[] iArr) {
        return o(i10, iArr, 16);
    }

    public static int o(int i10, int[] iArr, int i11) {
        int i12 = 0;
        while (i12 < iArr.length && i10 >= iArr[i12]) {
            i12++;
        }
        return Math.max(2, Math.min(i11, i12 + 2));
    }

    public static a0 p(i iVar, int i10, boolean z10) {
        e i11 = iVar.i();
        return (a0) i11.E(iVar, f99837a, new b(i10, z10, iVar, i11));
    }

    public static a0 q(i iVar, j jVar, a0 a0Var, boolean z10) {
        return (a0) iVar.i().E(iVar, f99837a, new c(a0Var, z10, jVar));
    }

    /* access modifiers changed from: private */
    public static i[] r(i[] iVarArr, int i10) {
        i[] iVarArr2 = new i[i10];
        System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
        return iVarArr2;
    }

    private static byte[] s(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    private static int[] t(int[] iArr, int i10) {
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }
}
