package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class y0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private x0[] f96014a;

    public y0(x0 x0Var) {
        x0[] x0VarArr = new x0[1];
        this.f96014a = x0VarArr;
        x0VarArr[0] = x0Var;
    }

    private y0(f0 f0Var) {
        this.f96014a = new x0[f0Var.size()];
        Enumeration d02 = f0Var.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            this.f96014a[i10] = x0.L(d02.nextElement());
            i10++;
        }
    }

    public y0(x0[] x0VarArr) {
        this.f96014a = J(x0VarArr);
    }

    private x0[] J(x0[] x0VarArr) {
        int length = x0VarArr.length;
        x0[] x0VarArr2 = new x0[length];
        System.arraycopy(x0VarArr, 0, x0VarArr2, 0, length);
        return x0VarArr2;
    }

    public static y0 K(Object obj) {
        if (obj instanceof y0) {
            return (y0) obj;
        }
        if (obj != null) {
            return new y0(f0.a0(obj));
        }
        return null;
    }

    public static y0 L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public x0[] Q() {
        return J(this.f96014a);
    }

    public c0 o() {
        i iVar = new i(this.f96014a.length);
        int i10 = 0;
        while (true) {
            x0[] x0VarArr = this.f96014a;
            if (i10 == x0VarArr.length) {
                return new j2(iVar);
            }
            iVar.a(x0VarArr[i10]);
            i10++;
        }
    }
}
