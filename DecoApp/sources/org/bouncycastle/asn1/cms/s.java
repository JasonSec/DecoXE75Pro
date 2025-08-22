package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class s extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95965a;

    /* renamed from: b  reason: collision with root package name */
    private q f95966b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f95967c;

    public s(q qVar) {
        this(qVar, (h0) null);
    }

    public s(q qVar, h0 h0Var) {
        this.f95965a = new t(h0Var == null ? 0 : 2);
        this.f95966b = qVar;
        this.f95967c = h0Var;
    }

    private s(f0 f0Var) {
        this.f95965a = t.Z(f0Var.c0(0));
        this.f95966b = q.Q(f0Var.c0(1));
        if (f0Var.size() == 3) {
            this.f95967c = h0.a0((n0) f0Var.c0(2), false);
        }
    }

    public static s K(Object obj) {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj != null) {
            return new s(f0.a0(obj));
        }
        return null;
    }

    public q J() {
        return this.f95966b;
    }

    public h0 L() {
        return this.f95967c;
    }

    public t Q() {
        return this.f95965a;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95965a);
        iVar.a(this.f95966b);
        h0 h0Var = this.f95967c;
        if (h0Var != null) {
            iVar.a(new n1(false, 1, (h) h0Var));
        }
        return new i1(iVar);
    }
}
