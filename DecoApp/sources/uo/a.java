package uo;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.TreeSet;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.b;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f104384a = 16;

    private static void A(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger[] i10 = i(bigInteger, bigInteger2);
        BigInteger[] bigIntegerArr = {i10[2], i10[3].negate()};
        BigInteger[] c10 = c(new BigInteger[]{i10[0], i10[1].negate()}, new BigInteger[]{i10[4], i10[5].negate()});
        if (!p(c10, bigInteger) && a(bigIntegerArr[0], bigIntegerArr[1])) {
            BigInteger bigInteger3 = bigIntegerArr[0];
            BigInteger bigInteger4 = bigIntegerArr[1];
            BigInteger divide = bigInteger3.add(bigInteger4.multiply(bigInteger2)).divide(bigInteger);
            BigInteger[] h10 = h(new BigInteger[]{divide.abs(), bigInteger4.abs()});
            if (h10 != null) {
                BigInteger bigInteger5 = h10[0];
                BigInteger bigInteger6 = h10[1];
                if (divide.signum() < 0) {
                    bigInteger5 = bigInteger5.negate();
                }
                if (bigInteger4.signum() > 0) {
                    bigInteger6 = bigInteger6.negate();
                }
                BigInteger subtract = divide.multiply(bigInteger5).subtract(bigInteger4.multiply(bigInteger6));
                BigInteger bigInteger7 = d.f100195b;
                if (subtract.equals(bigInteger7)) {
                    BigInteger subtract2 = bigInteger6.multiply(bigInteger).subtract(bigInteger5.multiply(bigInteger2));
                    BigInteger negate = bigInteger5.negate();
                    BigInteger negate2 = subtract2.negate();
                    BigInteger add = q(bigInteger.subtract(bigInteger7)).add(bigInteger7);
                    BigInteger[] m10 = m(b(negate, add, bigInteger4), b(negate2, add, bigInteger3));
                    if (m10 != null) {
                        for (BigInteger bigInteger8 = m10[0]; bigInteger8.compareTo(m10[1]) <= 0; bigInteger8 = bigInteger8.add(d.f100195b)) {
                            BigInteger[] bigIntegerArr2 = {subtract2.add(bigInteger8.multiply(bigInteger3)), bigInteger5.add(bigInteger8.multiply(bigInteger4))};
                            if (o(bigIntegerArr2, c10)) {
                                c10 = bigIntegerArr2;
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }
        BigInteger subtract3 = bigIntegerArr[0].multiply(c10[1]).subtract(bigIntegerArr[1].multiply(c10[0]));
        int bitLength = (bigInteger.bitLength() + 16) - (bigInteger.bitLength() & 7);
        BigInteger B = B(c10[1].shiftLeft(bitLength), subtract3);
        BigInteger negate3 = B(bigIntegerArr[1].shiftLeft(bitLength), subtract3).negate();
        z("v1", "{ " + bigIntegerArr[0].toString(16) + ", " + bigIntegerArr[1].toString(16) + " }");
        z("v2", "{ " + c10[0].toString(16) + ", " + c10[1].toString(16) + " }");
        z("d", subtract3.toString(16));
        z("(OPT) g1", B.toString(16));
        z("(OPT) g2", negate3.toString(16));
        z("(OPT) bits", Integer.toString(bitLength));
    }

    private static BigInteger B(BigInteger bigInteger, BigInteger bigInteger2) {
        boolean z10 = bigInteger.signum() != bigInteger2.signum();
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        BigInteger divide = abs.add(abs2.shiftRight(1)).divide(abs2);
        return z10 ? divide.negate() : divide;
    }

    private static BigInteger[] C(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        BigInteger s10 = s(bigInteger3.multiply(bigInteger3).subtract(bigInteger2.multiply(bigInteger4).shiftLeft(2)).mod(bigInteger), bigInteger);
        if (s10 != null) {
            BigInteger modInverse = bigInteger2.shiftLeft(1).modInverse(bigInteger);
            return new BigInteger[]{s10.subtract(bigInteger3).multiply(modInverse).mod(bigInteger), s10.negate().subtract(bigInteger3).multiply(modInverse).mod(bigInteger)};
        }
        throw new IllegalStateException("Solving quadratic equation failed unexpectedly");
    }

    private static void D(BigInteger[] bigIntegerArr) {
        BigInteger bigInteger = bigIntegerArr[0];
        bigIntegerArr[0] = bigIntegerArr[1];
        bigIntegerArr[1] = bigInteger;
    }

    private static boolean a(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger.gcd(bigInteger2).equals(d.f100195b);
    }

    private static BigInteger[] b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return u(bigInteger.subtract(bigInteger2).divide(bigInteger3), bigInteger.add(bigInteger2).divide(bigInteger3));
    }

    private static BigInteger[] c(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2) {
        return o(bigIntegerArr, bigIntegerArr2) ? bigIntegerArr : bigIntegerArr2;
    }

    private static void d(String str) {
        l j10 = org.bouncycastle.crypto.ec.a.j(str);
        if (j10 == null && (j10 = e.b(str)) == null) {
            PrintStream printStream = System.err;
            printStream.println("Unknown curve: " + str);
            return;
        }
        f(j10, str);
    }

    public static void e(l lVar) {
        if (lVar != null) {
            f(lVar, "<UNKNOWN>");
            return;
        }
        throw new NullPointerException("x9");
    }

    private static void f(l lVar, String str) {
        org.bouncycastle.math.ec.e K = lVar.K();
        if (c.o(K)) {
            BigInteger c10 = K.u().c();
            if (K.q().j() && c10.mod(d.f100198e).equals(d.f100195b)) {
                PrintStream printStream = System.out;
                printStream.println("Curve '" + str + "' has a 'GLV Type A' endomorphism with these parameters:");
                v(lVar);
            }
            if (K.o().j() && c10.mod(d.f100197d).equals(d.f100195b)) {
                PrintStream printStream2 = System.out;
                printStream2.println("Curve '" + str + "' has a 'GLV Type B' endomorphism with these parameters:");
                x(lVar);
            }
        }
    }

    private static ArrayList g(Enumeration enumeration) {
        ArrayList arrayList = new ArrayList();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        return arrayList;
    }

    private static BigInteger[] h(BigInteger[] bigIntegerArr) {
        boolean z10 = bigIntegerArr[0].compareTo(bigIntegerArr[1]) < 0;
        if (z10) {
            D(bigIntegerArr);
        }
        BigInteger bigInteger = bigIntegerArr[0];
        BigInteger bigInteger2 = bigIntegerArr[1];
        BigInteger bigInteger3 = d.f100195b;
        BigInteger bigInteger4 = d.f100194a;
        BigInteger bigInteger5 = bigInteger3;
        BigInteger bigInteger6 = bigInteger4;
        BigInteger bigInteger7 = bigInteger;
        BigInteger bigInteger8 = bigInteger2;
        BigInteger bigInteger9 = bigInteger7;
        while (bigInteger8.compareTo(d.f100195b) > 0) {
            BigInteger[] divideAndRemainder = bigInteger9.divideAndRemainder(bigInteger8);
            BigInteger bigInteger10 = divideAndRemainder[0];
            BigInteger bigInteger11 = bigInteger8;
            bigInteger8 = divideAndRemainder[1];
            bigInteger9 = bigInteger11;
            BigInteger bigInteger12 = bigInteger4;
            bigInteger4 = bigInteger3.subtract(bigInteger10.multiply(bigInteger4));
            bigInteger3 = bigInteger12;
            BigInteger subtract = bigInteger6.subtract(bigInteger10.multiply(bigInteger5));
            bigInteger6 = bigInteger5;
            bigInteger5 = subtract;
        }
        if (bigInteger8.signum() <= 0) {
            return null;
        }
        BigInteger[] bigIntegerArr2 = {bigInteger4, bigInteger5};
        if (z10) {
            D(bigIntegerArr2);
        }
        return bigIntegerArr2;
    }

    private static BigInteger[] i(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = d.f100194a;
        BigInteger bigInteger4 = d.f100195b;
        BigInteger bigInteger5 = bigInteger;
        while (true) {
            BigInteger[] divideAndRemainder = bigInteger5.divideAndRemainder(bigInteger2);
            BigInteger bigInteger6 = divideAndRemainder[0];
            BigInteger bigInteger7 = divideAndRemainder[1];
            BigInteger subtract = bigInteger3.subtract(bigInteger6.multiply(bigInteger4));
            if (n(bigInteger2, bigInteger)) {
                return new BigInteger[]{bigInteger5, bigInteger3, bigInteger2, bigInteger4, bigInteger7, subtract};
            }
            bigInteger5 = bigInteger2;
            bigInteger3 = bigInteger4;
            bigInteger2 = bigInteger7;
            bigInteger4 = subtract;
        }
    }

    private static f[] j(org.bouncycastle.math.ec.e eVar) {
        BigInteger modPow;
        BigInteger c10 = eVar.u().c();
        BigInteger divide = c10.divide(d.f100197d);
        SecureRandom secureRandom = new SecureRandom();
        do {
            BigInteger bigInteger = d.f100196c;
            modPow = b.g(bigInteger, c10.subtract(bigInteger), secureRandom).modPow(divide, c10);
        } while (modPow.equals(d.f100195b));
        f n10 = eVar.n(modPow);
        return new f[]{n10, n10.p()};
    }

    private static f[] k(org.bouncycastle.math.ec.e eVar) {
        f o10 = eVar.n(d.f100195b).n().o();
        if (o10 != null) {
            return new f[]{o10, o10.n()};
        }
        throw new IllegalStateException("Calculation of non-trivial order-4  field elements failed unexpectedly");
    }

    private static BigInteger l(BigInteger bigInteger, BigInteger bigInteger2) {
        for (int i10 = 2; i10 < 1000; i10++) {
            BigInteger valueOf = BigInteger.valueOf((long) i10);
            if (!valueOf.modPow(bigInteger2, bigInteger).equals(d.f100195b)) {
                return valueOf;
            }
        }
        throw new IllegalStateException();
    }

    private static BigInteger[] m(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2) {
        BigInteger max = bigIntegerArr[0].max(bigIntegerArr2[0]);
        BigInteger min = bigIntegerArr[1].min(bigIntegerArr2[1]);
        if (max.compareTo(min) > 0) {
            return null;
        }
        return new BigInteger[]{max, min};
    }

    private static boolean n(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger abs = bigInteger.abs();
        BigInteger abs2 = bigInteger2.abs();
        int bitLength = abs2.bitLength();
        int bitLength2 = abs.bitLength() * 2;
        return bitLength2 + -1 <= bitLength && (bitLength2 < bitLength || abs.multiply(abs).compareTo(abs2) < 0);
    }

    private static boolean o(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2) {
        BigInteger abs = bigIntegerArr[0].abs();
        BigInteger abs2 = bigIntegerArr[1].abs();
        BigInteger abs3 = bigIntegerArr2[0].abs();
        BigInteger abs4 = bigIntegerArr2[1].abs();
        boolean z10 = abs.compareTo(abs3) < 0;
        return z10 == (abs2.compareTo(abs4) < 0) ? z10 : abs.multiply(abs).add(abs2.multiply(abs2)).compareTo(abs3.multiply(abs3).add(abs4.multiply(abs4))) < 0;
    }

    private static boolean p(BigInteger[] bigIntegerArr, BigInteger bigInteger) {
        return n(bigIntegerArr[0].abs().max(bigIntegerArr[1].abs()), bigInteger);
    }

    private static BigInteger q(BigInteger bigInteger) {
        BigInteger shiftRight = bigInteger.shiftRight(bigInteger.bitLength() / 2);
        while (true) {
            BigInteger shiftRight2 = shiftRight.add(bigInteger.divide(shiftRight)).shiftRight(1);
            if (shiftRight2.equals(shiftRight)) {
                return shiftRight2;
            }
            shiftRight = shiftRight2;
        }
    }

    public static void r(String[] strArr) {
        if (strArr.length > 0) {
            for (String d10 : strArr) {
                d(d10);
            }
            return;
        }
        TreeSet<String> treeSet = new TreeSet<>(g(e.e()));
        treeSet.addAll(g(org.bouncycastle.crypto.ec.a.m()));
        for (String d11 : treeSet) {
            d(d11);
        }
    }

    private static BigInteger s(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.testBit(0)) {
            BigInteger bigInteger3 = d.f100195b;
            BigInteger shiftRight = bigInteger2.subtract(bigInteger3).shiftRight(1);
            if (!bigInteger.modPow(shiftRight, bigInteger2).equals(bigInteger3)) {
                return null;
            }
            BigInteger bigInteger4 = shiftRight;
            while (!bigInteger4.testBit(0)) {
                bigInteger4 = bigInteger4.shiftRight(1);
                if (!bigInteger.modPow(bigInteger4, bigInteger2).equals(d.f100195b)) {
                    return t(bigInteger, bigInteger4, bigInteger2, shiftRight);
                }
            }
            return bigInteger.modPow(bigInteger4.add(d.f100195b).shiftRight(1), bigInteger2);
        }
        throw new IllegalStateException();
    }

    private static BigInteger t(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        BigInteger l10 = l(bigInteger3, bigInteger4);
        BigInteger bigInteger5 = bigInteger4;
        while (!bigInteger2.testBit(0)) {
            bigInteger2 = bigInteger2.shiftRight(1);
            bigInteger5 = bigInteger5.shiftRight(1);
            if (!bigInteger.modPow(bigInteger2, bigInteger3).equals(l10.modPow(bigInteger5, bigInteger3))) {
                bigInteger5 = bigInteger5.add(bigInteger4);
            }
        }
        return bigInteger.modInverse(bigInteger3).modPow(bigInteger2.subtract(d.f100195b).shiftRight(1), bigInteger3).multiply(l10.modPow(bigInteger5.shiftRight(1), bigInteger3)).mod(bigInteger3);
    }

    private static BigInteger[] u(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger.compareTo(bigInteger2) <= 0) {
            return new BigInteger[]{bigInteger, bigInteger2};
        }
        return new BigInteger[]{bigInteger2, bigInteger};
    }

    private static void v(l lVar) {
        BigInteger W = lVar.W();
        BigInteger bigInteger = d.f100195b;
        BigInteger[] C = C(W, bigInteger, d.f100194a, bigInteger);
        f[] k10 = k(lVar.K());
        w(lVar, C[0], k10);
        System.out.println("OR");
        w(lVar, C[1], k10);
    }

    private static void w(l lVar, BigInteger bigInteger, f[] fVarArr) {
        i B = lVar.S().B();
        i B2 = B.z(bigInteger).B();
        if (B.q().n().equals(B2.q())) {
            f fVar = fVarArr[0];
            if (!B.r().k(fVar).equals(B2.r())) {
                fVar = fVarArr[1];
                if (!B.r().k(fVar).equals(B2.r())) {
                    throw new IllegalStateException("Derivation of GLV Type A parameters failed unexpectedly");
                }
            }
            z("Point map", "lambda * (x, y) = (-x, i * y)");
            z("i", fVar.v().toString(16));
            z("lambda", bigInteger.toString(16));
            A(lVar.W(), bigInteger);
            return;
        }
        throw new IllegalStateException("Derivation of GLV Type A parameters failed unexpectedly");
    }

    private static void x(l lVar) {
        BigInteger W = lVar.W();
        BigInteger bigInteger = d.f100195b;
        BigInteger[] C = C(W, bigInteger, bigInteger, bigInteger);
        f[] j10 = j(lVar.K());
        y(lVar, C[0], j10);
        System.out.println("OR");
        y(lVar, C[1], j10);
    }

    private static void y(l lVar, BigInteger bigInteger, f[] fVarArr) {
        i B = lVar.S().B();
        i B2 = B.z(bigInteger).B();
        if (B.r().equals(B2.r())) {
            f fVar = fVarArr[0];
            if (!B.q().k(fVar).equals(B2.q())) {
                fVar = fVarArr[1];
                if (!B.q().k(fVar).equals(B2.q())) {
                    throw new IllegalStateException("Derivation of GLV Type B parameters failed unexpectedly");
                }
            }
            z("Point map", "lambda * (x, y) = (beta * x, y)");
            z(AppEnvironment.BETA, fVar.v().toString(16));
            z("lambda", bigInteger.toString(16));
            A(lVar.W(), bigInteger);
            return;
        }
        throw new IllegalStateException("Derivation of GLV Type B parameters failed unexpectedly");
    }

    private static void z(String str, Object obj) {
        StringBuffer stringBuffer = new StringBuffer("  ");
        stringBuffer.append(str);
        while (stringBuffer.length() < 20) {
            stringBuffer.append(' ');
        }
        stringBuffer.append(kl.a.f87086c);
        stringBuffer.append(obj.toString());
        System.out.println(stringBuffer.toString());
    }
}
