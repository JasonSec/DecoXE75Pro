package uo;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.TreeSet;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.ec.a;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.j;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final BigInteger f104385a = BigInteger.valueOf(1);

    /* renamed from: b  reason: collision with root package name */
    private static final SecureRandom f104386b = new SecureRandom();

    private static int a(f fVar) {
        int g10 = fVar.g();
        int a10 = 31 - j.a(g10);
        f fVar2 = fVar;
        int i10 = 1;
        while (a10 > 0) {
            fVar2 = fVar2.s(i10).a(fVar2);
            a10--;
            i10 = g10 >>> a10;
            if ((i10 & 1) != 0) {
                fVar2 = fVar2.p().a(fVar);
            }
        }
        if (fVar2.j()) {
            return 0;
        }
        if (fVar2.i()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }

    private static ArrayList b(Enumeration enumeration) {
        ArrayList arrayList = new ArrayList();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        return arrayList;
    }

    public static void c(l lVar) {
        StringBuilder sb2;
        PrintStream printStream;
        e K = lVar.K();
        int v10 = K.v();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < v10; i10++) {
            if ((i10 & 1) != 0 || i10 == 0) {
                if (a(K.n(f104385a.shiftLeft(i10))) != 0) {
                    arrayList.add(j.g(i10));
                    printStream = System.out;
                    sb2 = new StringBuilder();
                }
            } else if (arrayList.contains(j.g(i10 >>> 1))) {
                arrayList.add(j.g(i10));
                printStream = System.out;
                sb2 = new StringBuilder();
            }
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(i10);
            printStream.print(sb2.toString());
        }
        System.out.println();
        int i11 = 0;
        while (i11 < 1000) {
            BigInteger bigInteger = new BigInteger(v10, f104386b);
            int a10 = a(K.n(bigInteger));
            int i12 = 0;
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                if (bigInteger.testBit(((Integer) arrayList.get(i13)).intValue())) {
                    i12 ^= 1;
                }
            }
            if (a10 == i12) {
                i11++;
            } else {
                throw new IllegalStateException("Optimized-trace sanity check failed");
            }
        }
    }

    public static void d(String[] strArr) {
        TreeSet<String> treeSet = new TreeSet<>(b(org.bouncycastle.asn1.x9.e.e()));
        treeSet.addAll(b(a.m()));
        for (String str : treeSet) {
            l j10 = a.j(str);
            if (j10 == null) {
                j10 = org.bouncycastle.asn1.x9.e.b(str);
            }
            if (j10 != null && org.bouncycastle.math.ec.c.m(j10.K())) {
                PrintStream printStream = System.out;
                printStream.print(str + ":");
                c(j10);
            }
        }
    }

    public static void e(l lVar) {
        if (org.bouncycastle.math.ec.c.m(lVar.K())) {
            c(lVar);
            return;
        }
        throw new IllegalArgumentException("Trace only defined over characteristic-2 fields");
    }
}
