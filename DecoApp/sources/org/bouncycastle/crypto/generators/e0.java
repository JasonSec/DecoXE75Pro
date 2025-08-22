package org.bouncycastle.crypto.generators;

import androidx.constraintlayout.core.motion.utils.v;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Vector;
import jcifs.https.a;
import jcifs.smb.e1;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.nntp.h;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.r1;
import org.bouncycastle.crypto.params.s1;
import org.bouncycastle.crypto.params.t1;
import org.bouncycastle.crypto.y;
import org.bouncycastle.util.b;
import org.xbill.DNS.WKSRecord;

public class e0 implements d {

    /* renamed from: h  reason: collision with root package name */
    private static int[] f50392h = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, 127, 131, WKSRecord.Service.NETBIOS_NS, WKSRecord.Service.NETBIOS_SSN, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, h.f95111k, l.f94888p, l.f94889q, e1.Z2, f.f95301r, 241, 251, 257, 263, 269, 271, 277, h.f95116p, 283, 293, 307, 311, 313, v.a.f6140r, l.f94893u, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, 401, 409, 419, 421, l.S, 433, 439, a.f91020h, 449, 457, 461, 463, 467, 479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 557};

    /* renamed from: i  reason: collision with root package name */
    private static final BigInteger f50393i = BigInteger.valueOf(1);

    /* renamed from: g  reason: collision with root package name */
    private r1 f50394g;

    private static Vector c(int i10) {
        Vector vector = new Vector(i10);
        for (int i11 = 0; i11 != i10; i11++) {
            vector.addElement(BigInteger.valueOf((long) f50392h[i11]));
        }
        return vector;
    }

    private static BigInteger d(int i10, int i11, SecureRandom secureRandom) {
        BigInteger h10;
        do {
            h10 = b.h(i10, i11, secureRandom);
        } while (h10.bitLength() != i10);
        return h10;
    }

    private static int e(SecureRandom secureRandom, int i10) {
        int nextInt;
        int i11;
        if (((-i10) & i10) == i10) {
            return (int) ((((long) i10) * ((long) (secureRandom.nextInt() & Integer.MAX_VALUE))) >> 31);
        }
        do {
            nextInt = secureRandom.nextInt() & Integer.MAX_VALUE;
            i11 = nextInt % i10;
        } while ((nextInt - i11) + (i10 - 1) < 0);
        return i11;
    }

    private static Vector f(Vector vector, SecureRandom secureRandom) {
        Vector vector2 = new Vector();
        Vector vector3 = new Vector();
        for (int i10 = 0; i10 < vector.size(); i10++) {
            vector3.addElement(vector.elementAt(i10));
        }
        vector2.addElement(vector3.elementAt(0));
        while (true) {
            vector3.removeElementAt(0);
            if (vector3.size() == 0) {
                return vector2;
            }
            vector2.insertElementAt(vector3.elementAt(0), e(secureRandom, vector2.size() + 1));
        }
    }

    public void a(y yVar) {
        this.f50394g = (r1) yVar;
    }

    public c b() {
        long j10;
        BigInteger d10;
        BigInteger add;
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger d11;
        BigInteger bigInteger3;
        BigInteger add2;
        BigInteger bigInteger4;
        BigInteger bigInteger5;
        BigInteger bigInteger6;
        BigInteger bigInteger7;
        boolean z10;
        int i10;
        BigInteger bigInteger8;
        BigInteger bigInteger9;
        PrintStream printStream;
        StringBuilder sb2;
        String str;
        long j11;
        BigInteger h10;
        int i11;
        int b10 = this.f50394g.b();
        SecureRandom a10 = this.f50394g.a();
        int c10 = this.f50394g.c();
        boolean e10 = this.f50394g.e();
        if (e10) {
            PrintStream printStream2 = System.out;
            printStream2.println("Fetching first " + this.f50394g.d() + " primes.");
        }
        Vector f10 = f(c(this.f50394g.d()), a10);
        BigInteger bigInteger10 = f50393i;
        BigInteger bigInteger11 = bigInteger10;
        for (int i12 = 0; i12 < f10.size() / 2; i12++) {
            bigInteger11 = bigInteger11.multiply((BigInteger) f10.elementAt(i12));
        }
        for (int size = f10.size() / 2; size < f10.size(); size++) {
            bigInteger10 = bigInteger10.multiply((BigInteger) f10.elementAt(size));
        }
        BigInteger multiply = bigInteger11.multiply(bigInteger10);
        int bitLength = (((b10 - multiply.bitLength()) - 48) / 2) + 1;
        BigInteger d12 = d(bitLength, c10, a10);
        BigInteger d13 = d(bitLength, c10, a10);
        if (e10) {
            System.out.println("generating p and q");
        }
        BigInteger shiftLeft = d12.multiply(bigInteger11).shiftLeft(1);
        BigInteger shiftLeft2 = d13.multiply(bigInteger10).shiftLeft(1);
        long j12 = 0;
        while (true) {
            j10 = j12 + 1;
            d10 = d(24, c10, a10);
            add = d10.multiply(shiftLeft).add(f50393i);
            if (!add.isProbablePrime(c10)) {
                bigInteger2 = shiftLeft2;
                bigInteger = shiftLeft;
            } else {
                while (true) {
                    do {
                        d11 = d(24, c10, a10);
                    } while (d10.equals(d11));
                    BigInteger multiply2 = d11.multiply(shiftLeft2);
                    bigInteger2 = shiftLeft2;
                    bigInteger3 = f50393i;
                    add2 = multiply2.add(bigInteger3);
                    if (add2.isProbablePrime(c10)) {
                        break;
                    }
                    shiftLeft2 = bigInteger2;
                }
                bigInteger = shiftLeft;
                if (multiply.gcd(d10.multiply(d11)).equals(bigInteger3)) {
                    if (add.multiply(add2).bitLength() >= b10) {
                        break;
                    } else if (e10) {
                        PrintStream printStream3 = System.out;
                        printStream3.println("key size too small. Should be " + b10 + " but is actually " + add.multiply(add2).bitLength());
                    }
                } else {
                    continue;
                }
            }
            j12 = j10;
            shiftLeft2 = bigInteger2;
            shiftLeft = bigInteger;
        }
        BigInteger bigInteger12 = d13;
        if (e10) {
            PrintStream printStream4 = System.out;
            bigInteger4 = d12;
            printStream4.println("needed " + j10 + " tries to generate p and q.");
        } else {
            bigInteger4 = d12;
        }
        BigInteger multiply3 = add.multiply(add2);
        BigInteger multiply4 = add.subtract(bigInteger3).multiply(add2.subtract(bigInteger3));
        if (e10) {
            System.out.println("generating g");
        }
        long j13 = 0;
        while (true) {
            Vector vector = new Vector();
            bigInteger5 = add;
            bigInteger6 = add2;
            int i13 = 0;
            while (i13 != f10.size()) {
                BigInteger divide = multiply4.divide((BigInteger) f10.elementAt(i13));
                while (true) {
                    j11 = j13 + 1;
                    h10 = b.h(b10, c10, a10);
                    i11 = b10;
                    if (!h10.modPow(divide, multiply3).equals(f50393i)) {
                        break;
                    }
                    j13 = j11;
                    b10 = i11;
                }
                vector.addElement(h10);
                i13++;
                j13 = j11;
                b10 = i11;
            }
            int i14 = b10;
            bigInteger7 = f50393i;
            int i15 = 0;
            while (i15 < f10.size()) {
                bigInteger7 = bigInteger7.multiply(((BigInteger) vector.elementAt(i15)).modPow(multiply.divide((BigInteger) f10.elementAt(i15)), multiply3)).mod(multiply3);
                i15++;
                a10 = a10;
            }
            SecureRandom secureRandom = a10;
            int i16 = 0;
            while (true) {
                if (i16 >= f10.size()) {
                    z10 = false;
                    break;
                } else if (bigInteger7.modPow(multiply4.divide((BigInteger) f10.elementAt(i16)), multiply3).equals(f50393i)) {
                    if (e10) {
                        PrintStream printStream5 = System.out;
                        printStream5.println("g has order phi(n)/" + f10.elementAt(i16) + "\n g: " + bigInteger7);
                    }
                    z10 = true;
                } else {
                    i16++;
                }
            }
            if (!z10) {
                BigInteger modPow = bigInteger7.modPow(multiply4.divide(BigInteger.valueOf(4)), multiply3);
                BigInteger bigInteger13 = f50393i;
                if (modPow.equals(bigInteger13)) {
                    if (e10) {
                        printStream = System.out;
                        sb2 = new StringBuilder();
                        str = "g has order phi(n)/4\n g:";
                    }
                } else if (bigInteger7.modPow(multiply4.divide(d10), multiply3).equals(bigInteger13)) {
                    if (e10) {
                        printStream = System.out;
                        sb2 = new StringBuilder();
                        str = "g has order phi(n)/p'\n g: ";
                    }
                } else if (!bigInteger7.modPow(multiply4.divide(d11), multiply3).equals(bigInteger13)) {
                    bigInteger9 = bigInteger4;
                    if (!bigInteger7.modPow(multiply4.divide(bigInteger9), multiply3).equals(bigInteger13)) {
                        bigInteger8 = bigInteger12;
                        if (!bigInteger7.modPow(multiply4.divide(bigInteger8), multiply3).equals(bigInteger13)) {
                            break;
                        } else if (e10) {
                            PrintStream printStream6 = System.out;
                            StringBuilder sb3 = new StringBuilder();
                            i10 = c10;
                            sb3.append("g has order phi(n)/b\n g: ");
                            sb3.append(bigInteger7);
                            printStream6.println(sb3.toString());
                            bigInteger4 = bigInteger9;
                            c10 = i10;
                            add2 = bigInteger6;
                            add = bigInteger5;
                            b10 = i14;
                            a10 = secureRandom;
                            bigInteger12 = bigInteger8;
                        }
                    } else {
                        if (e10) {
                            PrintStream printStream7 = System.out;
                            printStream7.println("g has order phi(n)/a\n g: " + bigInteger7);
                        }
                        bigInteger8 = bigInteger12;
                    }
                    i10 = c10;
                    bigInteger4 = bigInteger9;
                    c10 = i10;
                    add2 = bigInteger6;
                    add = bigInteger5;
                    b10 = i14;
                    a10 = secureRandom;
                    bigInteger12 = bigInteger8;
                } else if (e10) {
                    printStream = System.out;
                    sb2 = new StringBuilder();
                    str = "g has order phi(n)/q'\n g: ";
                }
                sb2.append(str);
                sb2.append(bigInteger7);
                printStream.println(sb2.toString());
            }
            bigInteger8 = bigInteger12;
            bigInteger9 = bigInteger4;
            i10 = c10;
            bigInteger4 = bigInteger9;
            c10 = i10;
            add2 = bigInteger6;
            add = bigInteger5;
            b10 = i14;
            a10 = secureRandom;
            bigInteger12 = bigInteger8;
        }
        if (e10) {
            PrintStream printStream8 = System.out;
            printStream8.println("needed " + j13 + " tries to generate g");
            System.out.println();
            System.out.println("found new NaccacheStern cipher variables:");
            PrintStream printStream9 = System.out;
            printStream9.println("smallPrimes: " + f10);
            PrintStream printStream10 = System.out;
            printStream10.println("sigma:...... " + multiply + " (" + multiply.bitLength() + " bits)");
            PrintStream printStream11 = System.out;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("a:.......... ");
            sb4.append(bigInteger9);
            printStream11.println(sb4.toString());
            PrintStream printStream12 = System.out;
            printStream12.println("b:.......... " + bigInteger8);
            PrintStream printStream13 = System.out;
            printStream13.println("p':......... " + d10);
            PrintStream printStream14 = System.out;
            printStream14.println("q':......... " + d11);
            PrintStream printStream15 = System.out;
            printStream15.println("p:.......... " + bigInteger5);
            PrintStream printStream16 = System.out;
            printStream16.println("q:.......... " + bigInteger6);
            PrintStream printStream17 = System.out;
            printStream17.println("n:.......... " + multiply3);
            PrintStream printStream18 = System.out;
            printStream18.println("phi(n):..... " + multiply4);
            PrintStream printStream19 = System.out;
            printStream19.println("g:.......... " + bigInteger7);
            System.out.println();
        }
        return new c((org.bouncycastle.crypto.params.c) new s1(false, bigInteger7, multiply3, multiply.bitLength()), (org.bouncycastle.crypto.params.c) new t1(bigInteger7, multiply3, multiply.bitLength(), f10, multiply4));
    }
}
