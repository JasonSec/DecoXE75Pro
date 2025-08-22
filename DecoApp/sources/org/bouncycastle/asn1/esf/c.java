package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f96267a;

    /* renamed from: b  reason: collision with root package name */
    private h f96268b;

    private c(f0 f0Var) {
        this.f96267a = (y) f0Var.c0(0);
        if (f0Var.size() > 1) {
            this.f96268b = f0Var.c0(1);
        }
    }

    public c(y yVar) {
        this(yVar, (h) null);
    }

    public c(y yVar, h hVar) {
        this.f96267a = yVar;
        this.f96268b = hVar;
    }

    public static c K(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return this.f96267a;
    }

    public h L() {
        return this.f96268b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96267a);
        h hVar = this.f96268b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
