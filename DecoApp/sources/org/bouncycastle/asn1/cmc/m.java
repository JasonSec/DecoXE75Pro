package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class m extends w {

    /* renamed from: a  reason: collision with root package name */
    private final c f95607a;

    /* renamed from: b  reason: collision with root package name */
    private final y f95608b;

    /* renamed from: c  reason: collision with root package name */
    private final h f95609c;

    public m(c cVar, y yVar, h hVar) {
        this.f95607a = cVar;
        this.f95608b = yVar;
        this.f95609c = hVar;
    }

    private m(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95607a = c.K(f0Var.c0(0));
            this.f95608b = y.e0(f0Var.c0(1));
            this.f95609c = f0Var.c0(2);
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static m Q(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(f0.a0(obj));
        }
        return null;
    }

    public c J() {
        return this.f95607a;
    }

    public h K() {
        return this.f95609c;
    }

    public y L() {
        return this.f95608b;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95607a);
        iVar.a(this.f95608b);
        iVar.a(this.f95609c);
        return new j2(iVar);
    }
}
