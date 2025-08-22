package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f96269a;

    private d(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            g.K(d02.nextElement());
        }
        this.f96269a = f0Var;
    }

    public d(g[] gVarArr) {
        this.f96269a = new j2((h[]) gVarArr);
    }

    public static d K(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public g[] J() {
        int size = this.f96269a.size();
        g[] gVarArr = new g[size];
        for (int i10 = 0; i10 < size; i10++) {
            gVarArr[i10] = g.K(this.f96269a.c0(i10));
        }
        return gVarArr;
    }

    public c0 o() {
        return this.f96269a;
    }
}
