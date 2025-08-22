package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.cryptopro.b;
import org.bouncycastle.asn1.sec.c;
import org.bouncycastle.asn1.teletrust.a;
import org.bouncycastle.asn1.y;

public class e {
    private static void a(Vector vector, Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            vector.addElement(enumeration.nextElement());
        }
    }

    public static l b(String str) {
        l h10 = i.h(str);
        if (h10 == null) {
            h10 = c.j(str);
        }
        if (h10 == null) {
            h10 = org.bouncycastle.asn1.nist.c.b(str);
        }
        if (h10 == null) {
            h10 = a.h(str);
        }
        if (h10 == null) {
            h10 = org.bouncycastle.asn1.anssi.a.h(str);
        }
        if (h10 == null) {
            h10 = b.e(str);
        }
        return h10 == null ? org.bouncycastle.asn1.gm.a.h(str) : h10;
    }

    public static l c(y yVar) {
        l i10 = i.i(yVar);
        if (i10 == null) {
            i10 = c.k(yVar);
        }
        if (i10 == null) {
            i10 = a.i(yVar);
        }
        if (i10 == null) {
            i10 = org.bouncycastle.asn1.anssi.a.i(yVar);
        }
        if (i10 == null) {
            i10 = b.g(yVar);
        }
        return i10 == null ? org.bouncycastle.asn1.gm.a.i(yVar) : i10;
    }

    public static String d(y yVar) {
        String j10 = i.j(yVar);
        if (j10 == null) {
            j10 = c.l(yVar);
        }
        if (j10 == null) {
            j10 = org.bouncycastle.asn1.nist.c.d(yVar);
        }
        if (j10 == null) {
            j10 = a.j(yVar);
        }
        if (j10 == null) {
            j10 = org.bouncycastle.asn1.anssi.a.j(yVar);
        }
        if (j10 == null) {
            j10 = b.h(yVar);
        }
        if (j10 == null) {
            j10 = org.bouncycastle.asn1.gm.a.j(yVar);
        }
        return j10 == null ? org.bouncycastle.crypto.ec.a.l(yVar) : j10;
    }

    public static Enumeration e() {
        Vector vector = new Vector();
        a(vector, i.k());
        a(vector, c.m());
        a(vector, org.bouncycastle.asn1.nist.c.e());
        a(vector, a.k());
        a(vector, org.bouncycastle.asn1.anssi.a.k());
        a(vector, b.i());
        a(vector, org.bouncycastle.asn1.gm.a.k());
        return vector.elements();
    }

    public static y f(String str) {
        y l10 = i.l(str);
        if (l10 == null) {
            l10 = c.n(str);
        }
        if (l10 == null) {
            l10 = org.bouncycastle.asn1.nist.c.f(str);
        }
        if (l10 == null) {
            l10 = a.l(str);
        }
        if (l10 == null) {
            l10 = org.bouncycastle.asn1.anssi.a.l(str);
        }
        if (l10 == null) {
            l10 = b.j(str);
        }
        if (l10 == null) {
            l10 = org.bouncycastle.asn1.gm.a.l(str);
        }
        return (l10 != null || !str.equals("curve25519")) ? l10 : hn.a.f87765c;
    }
}
