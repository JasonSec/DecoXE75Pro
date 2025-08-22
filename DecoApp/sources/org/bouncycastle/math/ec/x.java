package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

class x {

    /* renamed from: a  reason: collision with root package name */
    private static final BigInteger f100404a;

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f100405b = d.f100196c.negate();

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f100406c;

    /* renamed from: d  reason: collision with root package name */
    public static final byte f100407d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final byte f100408e = 16;

    /* renamed from: f  reason: collision with root package name */
    public static final e0[] f100409f;

    /* renamed from: g  reason: collision with root package name */
    public static final byte[][] f100410g = {null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};

    /* renamed from: h  reason: collision with root package name */
    public static final e0[] f100411h;

    /* renamed from: i  reason: collision with root package name */
    public static final byte[][] f100412i = {null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};

    static {
        BigInteger bigInteger = d.f100195b;
        BigInteger negate = bigInteger.negate();
        f100404a = negate;
        BigInteger negate2 = d.f100197d.negate();
        f100406c = negate2;
        BigInteger bigInteger2 = d.f100194a;
        f100409f = new e0[]{null, new e0(bigInteger, bigInteger2), null, new e0(negate2, negate), null, new e0(negate, negate), null, new e0(bigInteger, negate), null};
        f100411h = new e0[]{null, new e0(bigInteger, bigInteger2), null, new e0(negate2, bigInteger), null, new e0(negate, bigInteger), null, new e0(bigInteger, bigInteger), null};
    }

    x() {
    }

    public static v a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b10, int i10, int i11) {
        int i12 = ((i10 + 5) / 2) + i11;
        BigInteger multiply = bigInteger2.multiply(bigInteger.shiftRight(((i10 - i12) - 2) + b10));
        BigInteger add = multiply.add(bigInteger3.multiply(multiply.shiftRight(i10)));
        int i13 = i12 - i11;
        BigInteger shiftRight = add.shiftRight(i13);
        if (add.testBit(i13 - 1)) {
            shiftRight = shiftRight.add(d.f100195b);
        }
        return new v(shiftRight, i11);
    }

    public static BigInteger[] b(byte b10, int i10, boolean z10) {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        if (b10 == 1 || b10 == -1) {
            if (z10) {
                bigInteger = d.f100196c;
                bigInteger2 = BigInteger.valueOf((long) b10);
            } else {
                bigInteger = d.f100194a;
                bigInteger2 = d.f100195b;
            }
            int i11 = 1;
            while (i11 < i10) {
                i11++;
                BigInteger bigInteger3 = bigInteger2;
                bigInteger2 = (b10 == 1 ? bigInteger2 : bigInteger2.negate()).subtract(bigInteger.shiftLeft(1));
                bigInteger = bigInteger3;
            }
            return new BigInteger[]{bigInteger, bigInteger2};
        }
        throw new IllegalArgumentException("mu must be 1 or -1");
    }

    public static byte c(int i10) {
        return (byte) (i10 == 0 ? -1 : 1);
    }

    public static byte d(e.b bVar) {
        if (bVar.N()) {
            return bVar.o().j() ? (byte) -1 : 1;
        }
        throw new IllegalArgumentException("No Koblitz curve (ABC), TNAF multiplication not possible");
    }

    public static byte e(f fVar) {
        return (byte) (fVar.j() ? -1 : 1);
    }

    public static i.b[] f(i.b bVar, byte b10) {
        byte[][] bArr = b10 == 0 ? f100410g : f100412i;
        i.b[] bVarArr = new i.b[((bArr.length + 1) >>> 1)];
        bVarArr[0] = bVar;
        int length = bArr.length;
        for (int i10 = 3; i10 < length; i10 += 2) {
            bVarArr[i10 >>> 1] = k(bVar, bArr[i10]);
        }
        bVar.i().C(bVarArr);
        return bVarArr;
    }

    protected static int g(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(d.f100196c)) {
                return 1;
            }
            if (bigInteger.equals(d.f100198e)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger[] h(int i10, int i11, BigInteger bigInteger) {
        byte c10 = c(i11);
        int g10 = g(bigInteger);
        BigInteger[] b10 = b(c10, (i10 + 3) - i11, false);
        if (c10 == 1) {
            b10[0] = b10[0].negate();
            b10[1] = b10[1].negate();
        }
        BigInteger bigInteger2 = d.f100195b;
        return new BigInteger[]{bigInteger2.add(b10[1]).shiftRight(g10), bigInteger2.add(b10[0]).shiftRight(g10).negate()};
    }

    public static BigInteger[] i(e.b bVar) {
        if (bVar.N()) {
            int v10 = bVar.v();
            int intValue = bVar.o().v().intValue();
            byte c10 = c(intValue);
            int g10 = g(bVar.r());
            BigInteger[] b10 = b(c10, (v10 + 3) - intValue, false);
            if (c10 == 1) {
                b10[0] = b10[0].negate();
                b10[1] = b10[1].negate();
            }
            BigInteger bigInteger = d.f100195b;
            return new BigInteger[]{bigInteger.add(b10[1]).shiftRight(g10), bigInteger.add(b10[0]).shiftRight(g10).negate()};
        }
        throw new IllegalArgumentException("si is defined for Koblitz curves only");
    }

    public static BigInteger j(byte b10, int i10) {
        if (i10 == 4) {
            return b10 == 1 ? BigInteger.valueOf(6) : BigInteger.valueOf(10);
        }
        BigInteger[] b11 = b(b10, i10, false);
        BigInteger bit = d.f100194a.setBit(i10);
        return d.f100196c.multiply(b11[0]).multiply(b11[1].modInverse(bit)).mod(bit);
    }

    public static i.b k(i.b bVar, byte[] bArr) {
        i.b bVar2 = (i.b) bVar.i().w();
        i.b bVar3 = (i.b) bVar.A();
        int i10 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i10++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                bVar2 = (i.b) bVar2.P(i10).a(b10 > 0 ? bVar : bVar3);
                i10 = 0;
            }
        }
        return i10 > 0 ? bVar2.P(i10) : bVar2;
    }

    public static i.b l(i.b bVar, BigInteger bigInteger) {
        e.b bVar2 = (e.b) bVar.i();
        int v10 = bVar2.v();
        int intValue = bVar2.o().v().intValue();
        byte c10 = c(intValue);
        byte b10 = (byte) intValue;
        return m(bVar, p(bigInteger, v10, b10, bVar2.K(), c10, (byte) 10));
    }

    public static i.b m(i.b bVar, e0 e0Var) {
        return k(bVar, s(e(((e.b) bVar.i()).o()), e0Var));
    }

    public static BigInteger n(byte b10, e0 e0Var) {
        BigInteger subtract;
        BigInteger bigInteger = e0Var.f100241a;
        BigInteger multiply = bigInteger.multiply(bigInteger);
        BigInteger multiply2 = e0Var.f100241a.multiply(e0Var.f100242b);
        BigInteger bigInteger2 = e0Var.f100242b;
        BigInteger shiftLeft = bigInteger2.multiply(bigInteger2).shiftLeft(1);
        if (b10 == 1) {
            subtract = multiply.add(multiply2);
        } else if (b10 == -1) {
            subtract = multiply.subtract(multiply2);
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        return subtract.add(shiftLeft);
    }

    public static v o(byte b10, v vVar, v vVar2) {
        v t10;
        v o10 = vVar.o(vVar);
        v o11 = vVar.o(vVar2);
        v r10 = vVar2.o(vVar2).r(1);
        if (b10 == 1) {
            t10 = o10.b(o11);
        } else if (b10 == -1) {
            t10 = o10.t(o11);
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        return t10.b(r10);
    }

    public static e0 p(BigInteger bigInteger, int i10, byte b10, BigInteger[] bigIntegerArr, byte b11, byte b12) {
        byte b13 = b11;
        BigInteger add = b13 == 1 ? bigIntegerArr[0].add(bigIntegerArr[1]) : bigIntegerArr[0].subtract(bigIntegerArr[1]);
        int i11 = i10;
        BigInteger bigInteger2 = bigInteger;
        BigInteger bigInteger3 = b(b13, i10, true)[1];
        byte b14 = b10;
        int i12 = i10;
        byte b15 = b12;
        e0 q10 = q(a(bigInteger2, bigIntegerArr[0], bigInteger3, b14, i12, b15), a(bigInteger2, bigIntegerArr[1], bigInteger3, b14, i12, b15), b13);
        BigInteger bigInteger4 = bigInteger;
        return new e0(bigInteger.subtract(add.multiply(q10.f100241a)).subtract(BigInteger.valueOf(2).multiply(bigIntegerArr[1]).multiply(q10.f100242b)), bigIntegerArr[1].multiply(q10.f100241a).subtract(bigIntegerArr[0].multiply(q10.f100242b)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        if (r5.e(f100404a) < 0) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0081, code lost:
        if (r5.e(r9) >= 0) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008a, code lost:
        if (r8.e(f100405b) < 0) goto L_0x008c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.math.ec.e0 q(org.bouncycastle.math.ec.v r8, org.bouncycastle.math.ec.v r9, byte r10) {
        /*
            int r0 = r8.k()
            int r1 = r9.k()
            if (r1 != r0) goto L_0x00a7
            r0 = -1
            r1 = 1
            if (r10 == r1) goto L_0x0019
            if (r10 != r0) goto L_0x0011
            goto L_0x0019
        L_0x0011:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "mu must be 1 or -1"
            r8.<init>(r9)
            throw r8
        L_0x0019:
            java.math.BigInteger r2 = r8.q()
            java.math.BigInteger r3 = r9.q()
            org.bouncycastle.math.ec.v r8 = r8.s(r2)
            org.bouncycastle.math.ec.v r9 = r9.s(r3)
            org.bouncycastle.math.ec.v r4 = r8.b(r8)
            if (r10 != r1) goto L_0x0034
            org.bouncycastle.math.ec.v r4 = r4.b(r9)
            goto L_0x0038
        L_0x0034:
            org.bouncycastle.math.ec.v r4 = r4.t(r9)
        L_0x0038:
            org.bouncycastle.math.ec.v r5 = r9.b(r9)
            org.bouncycastle.math.ec.v r5 = r5.b(r9)
            org.bouncycastle.math.ec.v r9 = r5.b(r9)
            if (r10 != r1) goto L_0x004f
            org.bouncycastle.math.ec.v r5 = r8.t(r5)
            org.bouncycastle.math.ec.v r8 = r8.b(r9)
            goto L_0x0057
        L_0x004f:
            org.bouncycastle.math.ec.v r5 = r8.b(r5)
            org.bouncycastle.math.ec.v r8 = r8.t(r9)
        L_0x0057:
            java.math.BigInteger r9 = org.bouncycastle.math.ec.d.f100195b
            int r6 = r4.e(r9)
            r7 = 0
            if (r6 < 0) goto L_0x0069
            java.math.BigInteger r6 = f100404a
            int r6 = r5.e(r6)
            if (r6 >= 0) goto L_0x0075
            goto L_0x0071
        L_0x0069:
            java.math.BigInteger r1 = org.bouncycastle.math.ec.d.f100196c
            int r1 = r8.e(r1)
            if (r1 < 0) goto L_0x0074
        L_0x0071:
            r1 = r7
            r7 = r10
            goto L_0x0075
        L_0x0074:
            r1 = r7
        L_0x0075:
            java.math.BigInteger r6 = f100404a
            int r4 = r4.e(r6)
            if (r4 >= 0) goto L_0x0084
            int r8 = r5.e(r9)
            if (r8 < 0) goto L_0x008f
            goto L_0x008c
        L_0x0084:
            java.math.BigInteger r9 = f100405b
            int r8 = r8.e(r9)
            if (r8 >= 0) goto L_0x008e
        L_0x008c:
            int r8 = -r10
            byte r7 = (byte) r8
        L_0x008e:
            r0 = r1
        L_0x008f:
            long r8 = (long) r0
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r8)
            java.math.BigInteger r8 = r2.add(r8)
            long r9 = (long) r7
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r9)
            java.math.BigInteger r9 = r3.add(r9)
            org.bouncycastle.math.ec.e0 r10 = new org.bouncycastle.math.ec.e0
            r10.<init>(r8, r9)
            return r10
        L_0x00a7:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "lambda0 and lambda1 do not have same scale"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.x.q(org.bouncycastle.math.ec.v, org.bouncycastle.math.ec.v, byte):org.bouncycastle.math.ec.e0");
    }

    public static i.b r(i.b bVar) {
        return bVar.O();
    }

    public static byte[] s(byte b10, e0 e0Var) {
        BigInteger bigInteger;
        if (b10 == 1 || b10 == -1) {
            int bitLength = n(b10, e0Var).bitLength();
            byte[] bArr = new byte[(bitLength > 30 ? bitLength + 4 : 34)];
            BigInteger bigInteger2 = e0Var.f100241a;
            BigInteger bigInteger3 = e0Var.f100242b;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                BigInteger bigInteger4 = d.f100194a;
                if (!bigInteger.equals(bigInteger4) || !bigInteger3.equals(bigInteger4)) {
                    if (bigInteger.testBit(0)) {
                        byte intValue = (byte) d.f100196c.subtract(bigInteger.subtract(bigInteger3.shiftLeft(1)).mod(d.f100198e)).intValue();
                        bArr[i11] = intValue;
                        bigInteger = intValue == 1 ? bigInteger.clearBit(0) : bigInteger.add(d.f100195b);
                        i10 = i11;
                    } else {
                        bArr[i11] = 0;
                    }
                    BigInteger shiftRight = bigInteger.shiftRight(1);
                    BigInteger add = b10 == 1 ? bigInteger3.add(shiftRight) : bigInteger3.subtract(shiftRight);
                    i11++;
                    BigInteger negate = bigInteger.shiftRight(1).negate();
                    bigInteger2 = add;
                    bigInteger3 = negate;
                } else {
                    int i12 = i10 + 1;
                    byte[] bArr2 = new byte[i12];
                    System.arraycopy(bArr, 0, bArr2, 0, i12);
                    return bArr2;
                }
            }
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
    }

    public static byte[] t(byte b10, e0 e0Var, byte b11, BigInteger bigInteger, BigInteger bigInteger2, e0[] e0VarArr) {
        boolean z10;
        if (b10 == 1 || b10 == -1) {
            int bitLength = n(b10, e0Var).bitLength();
            byte[] bArr = new byte[(bitLength > 30 ? bitLength + 4 + b11 : b11 + 34)];
            BigInteger shiftRight = bigInteger.shiftRight(1);
            BigInteger bigInteger3 = e0Var.f100241a;
            BigInteger bigInteger4 = e0Var.f100242b;
            int i10 = 0;
            while (true) {
                BigInteger bigInteger5 = d.f100194a;
                if (bigInteger3.equals(bigInteger5) && bigInteger4.equals(bigInteger5)) {
                    return bArr;
                }
                if (bigInteger3.testBit(0)) {
                    BigInteger mod = bigInteger3.add(bigInteger4.multiply(bigInteger2)).mod(bigInteger);
                    if (mod.compareTo(shiftRight) >= 0) {
                        mod = mod.subtract(bigInteger);
                    }
                    byte intValue = (byte) mod.intValue();
                    bArr[i10] = intValue;
                    if (intValue < 0) {
                        intValue = (byte) (-intValue);
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        bigInteger3 = bigInteger3.subtract(e0VarArr[intValue].f100241a);
                        bigInteger4 = bigInteger4.subtract(e0VarArr[intValue].f100242b);
                    } else {
                        bigInteger3 = bigInteger3.add(e0VarArr[intValue].f100241a);
                        bigInteger4 = bigInteger4.add(e0VarArr[intValue].f100242b);
                    }
                } else {
                    bArr[i10] = 0;
                }
                BigInteger shiftRight2 = bigInteger3.shiftRight(1);
                BigInteger add = b10 == 1 ? bigInteger4.add(shiftRight2) : bigInteger4.subtract(shiftRight2);
                i10++;
                BigInteger negate = bigInteger3.shiftRight(1).negate();
                bigInteger3 = add;
                bigInteger4 = negate;
            }
        } else {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
    }
}
