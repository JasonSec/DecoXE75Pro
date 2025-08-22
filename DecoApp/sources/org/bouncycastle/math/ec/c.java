package org.bouncycastle.math.ec;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.endo.a;
import org.bouncycastle.math.ec.endo.d;
import org.bouncycastle.math.field.b;
import org.bouncycastle.math.field.g;
import vo.o;

public class c {
    public static i a(e eVar, i iVar) {
        if (eVar.m(iVar.i())) {
            return eVar.k(iVar.l(false));
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    static i b(i iVar) {
        if (iVar.y()) {
            return iVar;
        }
        throw new IllegalStateException("Invalid result");
    }

    private static i c(i iVar, BigInteger bigInteger, i iVar2, BigInteger bigInteger2) {
        i a10;
        i b10;
        BigInteger bigInteger3 = bigInteger;
        BigInteger bigInteger4 = bigInteger2;
        e i10 = iVar.i();
        int a11 = m.a(i10);
        if (bigInteger.bitLength() > a11 || bigInteger2.bitLength() > a11) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        l c10 = m.c(iVar);
        l c11 = m.c(iVar2);
        g a12 = c10.a();
        g a13 = c11.a();
        int c12 = c10.c();
        if (c12 != c11.c()) {
            k kVar = new k();
            a10 = kVar.a(iVar, bigInteger3);
            b10 = kVar.a(iVar2, bigInteger4);
        } else {
            int i11 = ((a11 + c12) - 1) / c12;
            i w10 = i10.w();
            int i12 = c12 * i11;
            int[] T = o.T(i12, bigInteger3);
            int[] T2 = o.T(i12, bigInteger4);
            int i13 = i12 - 1;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = 0;
                int i16 = 0;
                for (int i17 = i13 - i14; i17 >= 0; i17 -= i11) {
                    int i18 = i17 >>> 5;
                    int i19 = i17 & 31;
                    int i20 = T[i18] >>> i19;
                    i15 = ((i15 ^ (i20 >>> 1)) << 1) ^ i20;
                    int i21 = T2[i18] >>> i19;
                    i16 = ((i16 ^ (i21 >>> 1)) << 1) ^ i21;
                }
                w10 = w10.N(a12.c(i15).a(a13.c(i16)));
            }
            a10 = w10.a(c10.b());
            b10 = c11.b();
        }
        return a10.a(b10);
    }

    static i d(i iVar, BigInteger bigInteger, i iVar2, BigInteger bigInteger2) {
        e i10 = iVar.i();
        i w10 = i10.w();
        i[] iVarArr = {iVar2, iVar.J(iVar2), iVar, iVar.a(iVar2)};
        i10.C(iVarArr);
        i[] iVarArr2 = {iVarArr[3].A(), iVarArr[2].A(), iVarArr[1].A(), iVarArr[0].A(), w10, iVarArr[0], iVarArr[1], iVarArr[2], iVarArr[3]};
        byte[] f10 = b0.f(bigInteger, bigInteger2);
        int length = f10.length;
        while (true) {
            length--;
            if (length < 0) {
                return w10;
            }
            byte b10 = f10[length];
            w10 = w10.N(iVarArr2[(((b10 << BinaryMemcacheOpcodes.FLUSHQ) >> 28) * 3) + 4 + ((b10 << BinaryMemcacheOpcodes.TOUCH) >> 28)]);
        }
    }

    static i e(i iVar, BigInteger bigInteger, i iVar2, BigInteger bigInteger2) {
        boolean z10 = false;
        boolean z11 = bigInteger.signum() < 0;
        if (bigInteger2.signum() < 0) {
            z10 = true;
        }
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        int m10 = b0.m(abs.bitLength(), 8);
        int m11 = b0.m(abs2.bitLength(), 8);
        a0 p10 = b0.p(iVar, m10, true);
        a0 p11 = b0.p(iVar2, m11, true);
        int a10 = m.a(iVar.i());
        if (!z11 && !z10 && bigInteger.bitLength() <= a10 && bigInteger2.bitLength() <= a10 && p10.h() && p11.h()) {
            return c(iVar, bigInteger, iVar2, bigInteger2);
        }
        return g(z11 ? p10.d() : p10.c(), z11 ? p10.c() : p10.d(), b0.h(Math.min(8, p10.g()), abs), z10 ? p11.d() : p11.c(), z10 ? p11.c() : p11.d(), b0.h(Math.min(8, p11.g()), abs2));
    }

    static i f(a aVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        boolean z10 = false;
        boolean z11 = bigInteger.signum() < 0;
        if (bigInteger2.signum() < 0) {
            z10 = true;
        }
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        a0 p10 = b0.p(iVar, b0.m(Math.max(abs.bitLength(), abs2.bitLength()), 8), true);
        a0 q10 = b0.q(org.bouncycastle.math.ec.endo.c.c(aVar, iVar), aVar.b(), p10, true);
        return g(z11 ? p10.d() : p10.c(), z11 ? p10.c() : p10.d(), b0.h(Math.min(8, p10.g()), abs), z10 ? q10.d() : q10.c(), z10 ? q10.c() : q10.d(), b0.h(Math.min(8, q10.g()), abs2));
    }

    private static i g(i[] iVarArr, i[] iVarArr2, byte[] bArr, i[] iVarArr3, i[] iVarArr4, byte[] bArr2) {
        i iVar;
        int max = Math.max(bArr.length, bArr2.length);
        i w10 = iVarArr[0].i().w();
        int i10 = max - 1;
        int i11 = 0;
        i iVar2 = w10;
        while (i10 >= 0) {
            byte b10 = i10 < bArr.length ? bArr[i10] : 0;
            byte b11 = i10 < bArr2.length ? bArr2[i10] : 0;
            if ((b10 | b11) == 0) {
                i11++;
            } else {
                if (b10 != 0) {
                    iVar = w10.a((b10 < 0 ? iVarArr2 : iVarArr)[Math.abs(b10) >>> 1]);
                } else {
                    iVar = w10;
                }
                if (b11 != 0) {
                    iVar = iVar.a((b11 < 0 ? iVarArr4 : iVarArr3)[Math.abs(b11) >>> 1]);
                }
                if (i11 > 0) {
                    iVar2 = iVar2.L(i11);
                    i11 = 0;
                }
                iVar2 = iVar2.N(iVar);
            }
            i10--;
        }
        return i11 > 0 ? iVar2.L(i11) : iVar2;
    }

    static i h(a aVar, i[] iVarArr, BigInteger[] bigIntegerArr) {
        i[] iVarArr2 = iVarArr;
        int length = iVarArr2.length;
        int i10 = length << 1;
        boolean[] zArr = new boolean[i10];
        a0[] a0VarArr = new a0[i10];
        byte[][] bArr = new byte[i10][];
        j b10 = aVar.b();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 << 1;
            int i13 = i12 + 1;
            BigInteger bigInteger = bigIntegerArr[i12];
            zArr[i12] = bigInteger.signum() < 0;
            BigInteger abs = bigInteger.abs();
            BigInteger bigInteger2 = bigIntegerArr[i13];
            zArr[i13] = bigInteger2.signum() < 0;
            BigInteger abs2 = bigInteger2.abs();
            int m10 = b0.m(Math.max(abs.bitLength(), abs2.bitLength()), 8);
            i iVar = iVarArr2[i11];
            a0 p10 = b0.p(iVar, m10, true);
            a0 q10 = b0.q(org.bouncycastle.math.ec.endo.c.c(aVar, iVar), b10, p10, true);
            int min = Math.min(8, p10.g());
            int min2 = Math.min(8, q10.g());
            a0VarArr[i12] = p10;
            a0VarArr[i13] = q10;
            bArr[i12] = b0.h(min, abs);
            bArr[i13] = b0.h(min2, abs2);
            i11++;
            iVarArr2 = iVarArr;
        }
        return j(zArr, a0VarArr, bArr);
    }

    static i i(i[] iVarArr, BigInteger[] bigIntegerArr) {
        int length = iVarArr.length;
        boolean[] zArr = new boolean[length];
        a0[] a0VarArr = new a0[length];
        byte[][] bArr = new byte[length][];
        for (int i10 = 0; i10 < length; i10++) {
            BigInteger bigInteger = bigIntegerArr[i10];
            zArr[i10] = bigInteger.signum() < 0;
            BigInteger abs = bigInteger.abs();
            a0 p10 = b0.p(iVarArr[i10], b0.m(abs.bitLength(), 8), true);
            int min = Math.min(8, p10.g());
            a0VarArr[i10] = p10;
            bArr[i10] = b0.h(min, abs);
        }
        return j(zArr, a0VarArr, bArr);
    }

    private static i j(boolean[] zArr, a0[] a0VarArr, byte[][] bArr) {
        int i10 = 0;
        for (byte[] length : bArr) {
            i10 = Math.max(i10, length.length);
        }
        i w10 = a0VarArr[0].c()[0].i().w();
        int i11 = i10 - 1;
        int i12 = 0;
        i iVar = w10;
        while (i11 >= 0) {
            i iVar2 = w10;
            for (int i13 = 0; i13 < r0; i13++) {
                byte[] bArr2 = bArr[i13];
                byte b10 = i11 < bArr2.length ? bArr2[i11] : 0;
                if (b10 != 0) {
                    int abs = Math.abs(b10);
                    a0 a0Var = a0VarArr[i13];
                    iVar2 = iVar2.a(((b10 < 0) == zArr[i13] ? a0Var.c() : a0Var.d())[abs >>> 1]);
                }
            }
            if (iVar2 == w10) {
                i12++;
            } else {
                if (i12 > 0) {
                    iVar = iVar.L(i12);
                    i12 = 0;
                }
                iVar = iVar.N(iVar2);
            }
            i11--;
        }
        return i12 > 0 ? iVar.L(i12) : iVar;
    }

    static i k(i[] iVarArr, BigInteger[] bigIntegerArr, d dVar) {
        BigInteger y10 = iVarArr[0].i().y();
        int i10 = r2 << 1;
        BigInteger[] bigIntegerArr2 = new BigInteger[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < r2; i12++) {
            BigInteger[] c10 = dVar.c(bigIntegerArr[i12].mod(y10));
            int i13 = i11 + 1;
            bigIntegerArr2[i11] = c10[0];
            i11 = i13 + 1;
            bigIntegerArr2[i13] = c10[1];
        }
        if (dVar.a()) {
            return h(dVar, iVarArr, bigIntegerArr2);
        }
        i[] iVarArr2 = new i[i10];
        int i14 = 0;
        for (i iVar : iVarArr) {
            i c11 = org.bouncycastle.math.ec.endo.c.c(dVar, iVar);
            int i15 = i14 + 1;
            iVarArr2[i14] = iVar;
            i14 = i15 + 1;
            iVarArr2[i15] = c11;
        }
        return i(iVarArr2, bigIntegerArr2);
    }

    public static i l(e eVar, i iVar) {
        if (eVar.m(iVar.i())) {
            return eVar.A(iVar);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static boolean m(e eVar) {
        return n(eVar.u());
    }

    public static boolean n(b bVar) {
        return bVar.b() > 1 && bVar.c().equals(d.f100196c) && (bVar instanceof g);
    }

    public static boolean o(e eVar) {
        return p(eVar.u());
    }

    public static boolean p(b bVar) {
        return bVar.b() == 1;
    }

    public static void q(f[] fVarArr, int i10, int i11) {
        r(fVarArr, i10, i11, (f) null);
    }

    public static void r(f[] fVarArr, int i10, int i11, f fVar) {
        f[] fVarArr2 = new f[i11];
        int i12 = 0;
        fVarArr2[0] = fVarArr[i10];
        while (true) {
            i12++;
            if (i12 >= i11) {
                break;
            }
            fVarArr2[i12] = fVarArr2[i12 - 1].k(fVarArr[i10 + i12]);
        }
        int i13 = i12 - 1;
        if (fVar != null) {
            fVarArr2[i13] = fVarArr2[i13].k(fVar);
        }
        f h10 = fVarArr2[i13].h();
        while (i13 > 0) {
            int i14 = i13 - 1;
            int i15 = i13 + i10;
            f fVar2 = fVarArr[i15];
            fVarArr[i15] = fVarArr2[i14].k(h10);
            h10 = h10.k(fVar2);
            i13 = i14;
        }
        fVarArr[i10] = h10;
    }

    public static i s(i iVar, BigInteger bigInteger) {
        BigInteger abs = bigInteger.abs();
        i w10 = iVar.i().w();
        int bitLength = abs.bitLength();
        if (bitLength > 0) {
            if (abs.testBit(0)) {
                w10 = iVar;
            }
            for (int i10 = 1; i10 < bitLength; i10++) {
                iVar = iVar.M();
                if (abs.testBit(i10)) {
                    w10 = w10.a(iVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? w10.A() : w10;
    }

    public static i t(i iVar, BigInteger bigInteger, i iVar2, BigInteger bigInteger2) {
        return b(d(iVar, bigInteger, l(iVar.i(), iVar2), bigInteger2));
    }

    public static i u(i[] iVarArr, BigInteger[] bigIntegerArr) {
        if (!(iVarArr == null || bigIntegerArr == null || iVarArr.length != bigIntegerArr.length)) {
            if (iVarArr.length >= 1) {
                int length = iVarArr.length;
                if (length == 1) {
                    return iVarArr[0].z(bigIntegerArr[0]);
                }
                if (length == 2) {
                    return v(iVarArr[0], bigIntegerArr[0], iVarArr[1], bigIntegerArr[1]);
                }
                i iVar = iVarArr[0];
                e i10 = iVar.i();
                i[] iVarArr2 = new i[length];
                iVarArr2[0] = iVar;
                for (int i11 = 1; i11 < length; i11++) {
                    iVarArr2[i11] = l(i10, iVarArr[i11]);
                }
                a t10 = i10.t();
                return t10 instanceof d ? b(k(iVarArr2, bigIntegerArr, (d) t10)) : b(i(iVarArr2, bigIntegerArr));
            }
        }
        throw new IllegalArgumentException("point and scalar arrays should be non-null, and of equal, non-zero, length");
    }

    public static i v(i iVar, BigInteger bigInteger, i iVar2, BigInteger bigInteger2) {
        i e10;
        e i10 = iVar.i();
        i l10 = l(i10, iVar2);
        if (!(i10 instanceof e.b) || !((e.b) i10).N()) {
            a t10 = i10.t();
            if (t10 instanceof d) {
                e10 = k(new i[]{iVar, l10}, new BigInteger[]{bigInteger, bigInteger2}, (d) t10);
            } else {
                e10 = e(iVar, bigInteger, l10, bigInteger2);
            }
        } else {
            e10 = iVar.z(bigInteger).a(l10.z(bigInteger2));
        }
        return b(e10);
    }

    public static i w(i iVar) {
        if (iVar.x()) {
            return iVar;
        }
        throw new IllegalStateException("Invalid point");
    }
}
