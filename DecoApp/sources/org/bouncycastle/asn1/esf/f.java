package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f96273a;

    private f(f0 f0Var) {
        f0 f0Var2 = (f0) f0Var.c0(0);
        this.f96273a = f0Var2;
        Enumeration d02 = f0Var2.d0();
        while (d02.hasMoreElements()) {
            h.L(d02.nextElement());
        }
    }

    public f(h[] hVarArr) {
        this.f96273a = new j2((h[]) hVarArr);
    }

    public static f K(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public h[] J() {
        int size = this.f96273a.size();
        h[] hVarArr = new h[size];
        for (int i10 = 0; i10 < size; i10++) {
            hVarArr[i10] = h.L(this.f96273a.c0(i10));
        }
        return hVarArr;
    }

    public c0 o() {
        return new j2((h) this.f96273a);
    }
}
