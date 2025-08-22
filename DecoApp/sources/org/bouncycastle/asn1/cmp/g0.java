package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class g0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private w f95714a;

    /* renamed from: b  reason: collision with root package name */
    private s f95715b;

    public g0(w wVar, s sVar) {
        this.f95714a = wVar;
        this.f95715b = sVar;
    }

    private g0(f0 f0Var) {
        this.f95714a = w.Q(f0Var.c0(0));
        this.f95715b = s.L(f0Var.c0(1));
    }

    public static g0 L(Object obj) {
        if (obj instanceof g0) {
            return (g0) obj;
        }
        if (obj != null) {
            return new g0(f0.a0(obj));
        }
        return null;
    }

    public s J() {
        return this.f95715b;
    }

    public w K() {
        return this.f95714a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95714a);
        iVar.a(this.f95715b);
        return new j2(iVar);
    }
}
