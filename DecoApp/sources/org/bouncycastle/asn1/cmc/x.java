package org.bouncycastle.asn1.cmc;

import gn.g;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class x extends w {

    /* renamed from: a  reason: collision with root package name */
    private final c f95642a;

    /* renamed from: b  reason: collision with root package name */
    private final b f95643b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f95644c;

    /* renamed from: d  reason: collision with root package name */
    private final g f95645d;

    public x(c cVar, b bVar, boolean z10, g gVar) {
        this.f95642a = cVar;
        this.f95643b = bVar;
        this.f95644c = z10;
        this.f95645d = gVar;
    }

    private x(f0 f0Var) {
        h hVar;
        if (f0Var.size() == 4 || f0Var.size() == 3) {
            this.f95642a = c.K(f0Var.c0(0));
            this.f95643b = b.K(f0Var.c0(1));
            if (f0Var.size() == 4) {
                this.f95644c = f.a0(f0Var.c0(2)).d0();
                hVar = f0Var.c0(3);
            } else {
                this.f95644c = true;
                hVar = f0Var.c0(2);
            }
            this.f95645d = g.K(hVar);
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static x L(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f95643b;
    }

    public g K() {
        return this.f95645d;
    }

    public c Q() {
        return this.f95642a;
    }

    public boolean S() {
        return this.f95644c;
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f95642a);
        iVar.a(this.f95643b);
        boolean z10 = this.f95644c;
        if (!z10) {
            iVar.a(f.c0(z10));
        }
        iVar.a(this.f95645d);
        return new j2(iVar);
    }
}
