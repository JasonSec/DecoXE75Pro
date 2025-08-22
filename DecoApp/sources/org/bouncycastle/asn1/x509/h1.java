package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class h1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f97312a;

    private h1(f0 f0Var) {
        this.f97312a = f0Var;
    }

    public h1(i1 i1Var) {
        this.f97312a = new j2((h) i1Var);
    }

    public h1(g1[] g1VarArr) {
        this(new i1(g1VarArr));
    }

    public static h1 J(Object obj) {
        if (obj instanceof h1) {
            return (h1) obj;
        }
        if (obj != null) {
            return new h1(f0.a0(obj));
        }
        return null;
    }

    public i1[] K() {
        i1[] i1VarArr = new i1[this.f97312a.size()];
        Enumeration d02 = this.f97312a.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            i1VarArr[i10] = i1.J(d02.nextElement());
            i10++;
        }
        return i1VarArr;
    }

    public c0 o() {
        return this.f97312a;
    }
}
