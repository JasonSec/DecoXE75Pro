package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97250a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f97251b;

    private e(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97250a = y.e0(f0Var.c0(0));
            this.f97251b = h0.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public e(y yVar, h0 h0Var) {
        this.f97250a = yVar;
        this.f97251b = h0Var;
    }

    public static e Q(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public y J() {
        return new y(this.f97250a.d0());
    }

    public h0 K() {
        return this.f97251b;
    }

    public h[] L() {
        return this.f97251b.g0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97250a);
        iVar.a(this.f97251b);
        return new j2(iVar);
    }
}
