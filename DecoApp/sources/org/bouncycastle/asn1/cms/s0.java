package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class s0 extends w {

    /* renamed from: i  reason: collision with root package name */
    private static final t f95968i = new t(1);

    /* renamed from: j  reason: collision with root package name */
    private static final t f95969j = new t(3);

    /* renamed from: k  reason: collision with root package name */
    private static final t f95970k = new t(4);

    /* renamed from: l  reason: collision with root package name */
    private static final t f95971l = new t(5);

    /* renamed from: a  reason: collision with root package name */
    private t f95972a;

    /* renamed from: b  reason: collision with root package name */
    private h0 f95973b;

    /* renamed from: c  reason: collision with root package name */
    private n f95974c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f95975d;

    /* renamed from: e  reason: collision with root package name */
    private h0 f95976e;

    /* renamed from: f  reason: collision with root package name */
    private h0 f95977f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f95978g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f95979h;

    private s0(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f95972a = t.Z(d02.nextElement());
        this.f95973b = (h0) d02.nextElement();
        this.f95974c = n.L(d02.nextElement());
        while (d02.hasMoreElements()) {
            c0 c0Var = (c0) d02.nextElement();
            if (c0Var instanceof n0) {
                n0 n0Var = (n0) c0Var;
                int n10 = n0Var.n();
                if (n10 == 0) {
                    this.f95978g = n0Var instanceof n1;
                    this.f95975d = h0.a0(n0Var, false);
                } else if (n10 == 1) {
                    this.f95979h = n0Var instanceof n1;
                    this.f95976e = h0.a0(n0Var, false);
                } else {
                    throw new IllegalArgumentException("unknown tag value " + n0Var.n());
                }
            } else {
                this.f95977f = (h0) c0Var;
            }
        }
    }

    public s0(h0 h0Var, n nVar, h0 h0Var2, h0 h0Var3, h0 h0Var4) {
        this.f95972a = J(nVar.K(), h0Var2, h0Var3, h0Var4);
        this.f95973b = h0Var;
        this.f95974c = nVar;
        this.f95975d = h0Var2;
        this.f95976e = h0Var3;
        this.f95977f = h0Var4;
        this.f95979h = h0Var3 instanceof l1;
        this.f95978g = h0Var2 instanceof l1;
    }

    private t J(y yVar, h0 h0Var, h0 h0Var2, h0 h0Var3) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (h0Var != null) {
            Enumeration c02 = h0Var.c0();
            z12 = false;
            z11 = false;
            z10 = false;
            while (c02.hasMoreElements()) {
                Object nextElement = c02.nextElement();
                if (nextElement instanceof n0) {
                    n0 k02 = n0.k0(nextElement);
                    if (k02.n() == 1) {
                        z11 = true;
                    } else if (k02.n() == 2) {
                        z10 = true;
                    } else if (k02.n() == 3) {
                        z12 = true;
                    }
                }
            }
        } else {
            z12 = false;
            z11 = false;
            z10 = false;
        }
        if (z12) {
            return new t(5);
        }
        if (h0Var2 != null) {
            Enumeration c03 = h0Var2.c0();
            while (c03.hasMoreElements()) {
                if (c03.nextElement() instanceof n0) {
                    z13 = true;
                }
            }
        }
        return z13 ? f95971l : z10 ? f95970k : z11 ? f95969j : K(h0Var3) ? f95969j : !k.f95921t4.T(yVar) ? f95969j : f95968i;
    }

    private boolean K(h0 h0Var) {
        Enumeration c02 = h0Var.c0();
        while (c02.hasMoreElements()) {
            if (v0.S(c02.nextElement()).W().d0(3)) {
                return true;
            }
        }
        return false;
    }

    public static s0 V(Object obj) {
        if (obj instanceof s0) {
            return (s0) obj;
        }
        if (obj != null) {
            return new s0(f0.a0(obj));
        }
        return null;
    }

    public h0 L() {
        return this.f95976e;
    }

    public h0 Q() {
        return this.f95975d;
    }

    public h0 S() {
        return this.f95973b;
    }

    public n T() {
        return this.f95974c;
    }

    public h0 W() {
        return this.f95977f;
    }

    public t X() {
        return this.f95972a;
    }

    public c0 o() {
        i iVar = new i(6);
        iVar.a(this.f95972a);
        iVar.a(this.f95973b);
        iVar.a(this.f95974c);
        h0 h0Var = this.f95975d;
        if (h0Var != null) {
            iVar.a(this.f95978g ? new n1(false, 0, (h) h0Var) : new n2(false, 0, (h) h0Var));
        }
        h0 h0Var2 = this.f95976e;
        if (h0Var2 != null) {
            iVar.a(this.f95979h ? new n1(false, 1, (h) h0Var2) : new n2(false, 1, (h) h0Var2));
        }
        iVar.a(this.f95977f);
        return new i1(iVar);
    }
}
