package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.w;

public class v extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f95811a;

    public v(String str) {
        this((r0) new p2(str));
    }

    private v(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            if (!(d02.nextElement() instanceof r0)) {
                throw new IllegalArgumentException("attempt to insert non UTF8 STRING into PKIFreeText");
            }
        }
        this.f95811a = f0Var;
    }

    public v(r0 r0Var) {
        this.f95811a = new j2((h) r0Var);
    }

    public v(String[] strArr) {
        i iVar = new i(strArr.length);
        for (String p2Var : strArr) {
            iVar.a(new p2(p2Var));
        }
        this.f95811a = new j2(iVar);
    }

    public v(r0[] r0VarArr) {
        this.f95811a = new j2((h[]) r0VarArr);
    }

    public static v J(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(f0.a0(obj));
        }
        return null;
    }

    public static v K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public p2 L(int i10) {
        r0 Q = Q(i10);
        return (Q == null || (Q instanceof p2)) ? (p2) Q : new p2(Q.getString());
    }

    public r0 Q(int i10) {
        return (r0) this.f95811a.c0(i10);
    }

    public c0 o() {
        return this.f95811a;
    }

    public int size() {
        return this.f95811a.size();
    }
}
