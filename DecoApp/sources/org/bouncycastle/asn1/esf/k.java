package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class k extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f96295a;

    private k(f0 f0Var) {
        if (f0Var.size() == 1) {
            f0 f0Var2 = (f0) f0Var.c0(0);
            this.f96295a = f0Var2;
            Enumeration d02 = f0Var2.d0();
            while (d02.hasMoreElements()) {
                l.J(d02.nextElement());
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public k(l[] lVarArr) {
        this.f96295a = new j2((h[]) lVarArr);
    }

    public static k J(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(f0.a0(obj));
        }
        return null;
    }

    public l[] K() {
        int size = this.f96295a.size();
        l[] lVarArr = new l[size];
        for (int i10 = 0; i10 < size; i10++) {
            lVarArr[i10] = l.J(this.f96295a.c0(i10));
        }
        return lVarArr;
    }

    public c0 o() {
        return new j2((h) this.f96295a);
    }
}
