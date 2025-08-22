package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class o extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f95748a;

    /* renamed from: b  reason: collision with root package name */
    private h f95749b;

    private o(f0 f0Var) {
        this.f95748a = y.e0(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f95749b = f0Var.c0(1);
        }
    }

    public o(y yVar) {
        this.f95748a = yVar;
        this.f95749b = null;
    }

    public o(y yVar, h hVar) {
        this.f95748a = yVar;
        this.f95749b = hVar;
    }

    public static o L(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f95748a;
    }

    public h K() {
        return this.f95749b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95748a);
        h hVar = this.f95749b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
