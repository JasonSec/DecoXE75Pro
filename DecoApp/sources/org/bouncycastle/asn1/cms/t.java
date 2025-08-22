package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class t extends w {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.t f95980a;

    /* renamed from: b  reason: collision with root package name */
    private g0 f95981b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f95982c;

    /* renamed from: d  reason: collision with root package name */
    private q f95983d;

    /* renamed from: e  reason: collision with root package name */
    private h0 f95984e;

    public t(g0 g0Var, h0 h0Var, q qVar, c cVar) {
        this.f95980a = new org.bouncycastle.asn1.t((long) J(g0Var, h0Var, h0.Z(cVar)));
        this.f95981b = g0Var;
        this.f95982c = h0Var;
        this.f95983d = qVar;
        this.f95984e = h0.Z(cVar);
    }

    public t(g0 g0Var, h0 h0Var, q qVar, h0 h0Var2) {
        this.f95980a = new org.bouncycastle.asn1.t((long) J(g0Var, h0Var, h0Var2));
        this.f95981b = g0Var;
        this.f95982c = h0Var;
        this.f95983d = qVar;
        this.f95984e = h0Var2;
    }

    private t(f0 f0Var) {
        this.f95980a = (org.bouncycastle.asn1.t) f0Var.c0(0);
        h c02 = f0Var.c0(1);
        int i10 = 2;
        if (c02 instanceof n0) {
            this.f95981b = g0.Q((n0) c02, false);
            c02 = f0Var.c0(2);
            i10 = 3;
        }
        this.f95982c = h0.Z(c02);
        int i11 = i10 + 1;
        this.f95983d = q.Q(f0Var.c0(i10));
        if (f0Var.size() > i11) {
            this.f95984e = h0.a0((n0) f0Var.c0(i11), false);
        }
    }

    public static int J(g0 g0Var, h0 h0Var, h0 h0Var2) {
        if (g0Var != null || h0Var2 != null) {
            return 2;
        }
        Enumeration c02 = h0Var.c0();
        while (c02.hasMoreElements()) {
            if (!o0.K(c02.nextElement()).Q().d0(0)) {
                return 2;
            }
        }
        return 0;
    }

    public static t L(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(f0.a0(obj));
        }
        return null;
    }

    public static t Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public q K() {
        return this.f95983d;
    }

    public g0 S() {
        return this.f95981b;
    }

    public h0 T() {
        return this.f95982c;
    }

    public h0 V() {
        return this.f95984e;
    }

    public org.bouncycastle.asn1.t W() {
        return this.f95980a;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f95980a);
        g0 g0Var = this.f95981b;
        if (g0Var != null) {
            iVar.a(new n2(false, 0, (h) g0Var));
        }
        iVar.a(this.f95982c);
        iVar.a(this.f95983d);
        h0 h0Var = this.f95984e;
        if (h0Var != null) {
            iVar.a(new n2(false, 1, (h) h0Var));
        }
        return new i1(iVar);
    }
}
