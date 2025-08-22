package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;

public class w0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private o f97589a;

    /* renamed from: b  reason: collision with root package name */
    private o f97590b;

    private w0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            if (n0Var.n() == 0) {
                this.f97589a = o.e0(n0Var, false);
            } else if (n0Var.n() == 1) {
                this.f97590b = o.e0(n0Var, false);
            }
        }
    }

    public static w0 J(Object obj) {
        if (obj instanceof w0) {
            return (w0) obj;
        }
        if (obj != null) {
            return new w0(f0.a0(obj));
        }
        return null;
    }

    public o K() {
        return this.f97590b;
    }

    public o L() {
        return this.f97589a;
    }

    public c0 o() {
        i iVar = new i(2);
        o oVar = this.f97589a;
        if (oVar != null) {
            iVar.a(new n2(false, 0, (h) oVar));
        }
        o oVar2 = this.f97590b;
        if (oVar2 != null) {
            iVar.a(new n2(false, 1, (h) oVar2));
        }
        return new j2(iVar);
    }
}
