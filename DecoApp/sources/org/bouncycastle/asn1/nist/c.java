package org.bouncycastle.asn1.nist;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;

public class c {

    /* renamed from: a  reason: collision with root package name */
    static final Hashtable f96580a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    static final Hashtable f96581b = new Hashtable();

    static {
        a("B-571", d.F);
        a("B-409", d.D);
        a("B-283", d.f96971n);
        a("B-233", d.f96977t);
        a("B-163", d.f96969l);
        a("K-571", d.E);
        a("K-409", d.C);
        a("K-283", d.f96970m);
        a("K-233", d.f96976s);
        a("K-163", d.f96959b);
        a("P-521", d.B);
        a("P-384", d.A);
        a("P-256", d.H);
        a("P-224", d.f96983z);
        a("P-192", d.G);
    }

    static void a(String str, y yVar) {
        f96580a.put(str, yVar);
        f96581b.put(yVar, str);
    }

    public static l b(String str) {
        y yVar = (y) f96580a.get(Strings.o(str));
        if (yVar != null) {
            return c(yVar);
        }
        return null;
    }

    public static l c(y yVar) {
        return org.bouncycastle.asn1.sec.c.k(yVar);
    }

    public static String d(y yVar) {
        return (String) f96581b.get(yVar);
    }

    public static Enumeration e() {
        return f96580a.keys();
    }

    public static y f(String str) {
        return (y) f96580a.get(Strings.o(str));
    }
}
