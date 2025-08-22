package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;

public class i0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a f95588a;

    /* renamed from: b  reason: collision with root package name */
    private final n f95589b;

    public i0(a aVar, n nVar) {
        this.f95588a = aVar;
        this.f95589b = nVar;
    }

    private i0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95588a = a.L(f0Var.c0(0));
            this.f95589b = n.L(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public static i0 L(Object obj) {
        if (obj instanceof i0) {
            return (i0) obj;
        }
        if (obj != null) {
            return new i0(f0.a0(obj));
        }
        return null;
    }

    public static i0 Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public a J() {
        return this.f95588a;
    }

    public n K() {
        return this.f95589b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95588a);
        iVar.a(this.f95589b);
        return new j2(iVar);
    }
}
