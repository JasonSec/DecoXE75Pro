package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class i1 extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f97323a;

    private i1(f0 f0Var) {
        this.f97323a = f0Var;
    }

    public i1(g1[] g1VarArr) {
        this.f97323a = new j2((h[]) g1VarArr);
    }

    public static i1 J(Object obj) {
        if (obj instanceof i1) {
            return (i1) obj;
        }
        if (obj != null) {
            return new i1(f0.a0(obj));
        }
        return null;
    }

    public g1[] K() {
        g1[] g1VarArr = new g1[this.f97323a.size()];
        Enumeration d02 = this.f97323a.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            g1VarArr[i10] = g1.J(d02.nextElement());
            i10++;
        }
        return g1VarArr;
    }

    public c0 o() {
        return this.f97323a;
    }
}
