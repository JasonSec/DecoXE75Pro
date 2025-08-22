package uo;

import java.io.PrintStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.TreeSet;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.ec.a;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.f;

public class b {
    private static ArrayList a(Enumeration enumeration) {
        ArrayList arrayList = new ArrayList();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        return arrayList;
    }

    private static void b(l lVar) {
        f n10 = lVar.K().n(BigInteger.valueOf(2));
        f o10 = n10.o();
        System.out.println(o10.v().toString(16).toUpperCase());
        if (!o10.p().equals(n10)) {
            throw new IllegalStateException("Optimized-sqrt sanity check failed");
        }
    }

    public static void c(String[] strArr) {
        TreeSet<String> treeSet = new TreeSet<>(a(e.e()));
        treeSet.addAll(a(a.m()));
        for (String str : treeSet) {
            l j10 = a.j(str);
            if (j10 == null) {
                j10 = e.b(str);
            }
            if (j10 != null && c.m(j10.K())) {
                PrintStream printStream = System.out;
                printStream.print(str + ":");
                b(j10);
            }
        }
    }

    public static void d(l lVar) {
        if (c.m(lVar.K())) {
            b(lVar);
            return;
        }
        throw new IllegalArgumentException("Sqrt optimization only defined over characteristic-2 fields");
    }
}
