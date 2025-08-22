package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class f0 extends w {

    /* renamed from: e  reason: collision with root package name */
    public static final int f97271e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97272f = 1;

    /* renamed from: a  reason: collision with root package name */
    h0 f97273a;

    /* renamed from: b  reason: collision with root package name */
    c0 f97274b;

    /* renamed from: c  reason: collision with root package name */
    o0 f97275c;

    /* renamed from: d  reason: collision with root package name */
    private int f97276d;

    private f0(org.bouncycastle.asn1.f0 f0Var) {
        this.f97276d = 1;
        if (f0Var.size() <= 3) {
            for (int i10 = 0; i10 != f0Var.size(); i10++) {
                n0 k02 = n0.k0(f0Var.c0(i10));
                int n10 = k02.n();
                if (n10 == 0) {
                    this.f97273a = h0.K(k02, false);
                } else if (n10 == 1) {
                    this.f97274b = c0.Q(k02, false);
                } else if (n10 == 2) {
                    this.f97275c = o0.Q(k02, false);
                } else {
                    throw new IllegalArgumentException("unknown tag in Holder");
                }
            }
            this.f97276d = 1;
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    private f0(n0 n0Var) {
        this.f97276d = 1;
        int n10 = n0Var.n();
        if (n10 == 0) {
            this.f97273a = h0.K(n0Var, true);
        } else if (n10 == 1) {
            this.f97274b = c0.Q(n0Var, true);
        } else {
            throw new IllegalArgumentException("unknown tag in Holder");
        }
        this.f97276d = 0;
    }

    public f0(c0 c0Var) {
        this(c0Var, 1);
    }

    public f0(c0 c0Var, int i10) {
        this.f97274b = c0Var;
        this.f97276d = i10;
    }

    public f0(h0 h0Var) {
        this(h0Var, 1);
    }

    public f0(h0 h0Var, int i10) {
        this.f97273a = h0Var;
        this.f97276d = i10;
    }

    public f0(o0 o0Var) {
        this.f97276d = 1;
        this.f97275c = o0Var;
    }

    public static f0 L(Object obj) {
        if (obj instanceof f0) {
            return (f0) obj;
        }
        if (obj instanceof n0) {
            return new f0(n0.k0(obj));
        }
        if (obj != null) {
            return new f0(org.bouncycastle.asn1.f0.a0(obj));
        }
        return null;
    }

    public h0 J() {
        return this.f97273a;
    }

    public c0 K() {
        return this.f97274b;
    }

    public o0 Q() {
        return this.f97275c;
    }

    public int S() {
        return this.f97276d;
    }

    public c0 o() {
        if (this.f97276d == 1) {
            i iVar = new i(3);
            h0 h0Var = this.f97273a;
            if (h0Var != null) {
                iVar.a(new n2(false, 0, (h) h0Var));
            }
            c0 c0Var = this.f97274b;
            if (c0Var != null) {
                iVar.a(new n2(false, 1, (h) c0Var));
            }
            o0 o0Var = this.f97275c;
            if (o0Var != null) {
                iVar.a(new n2(false, 2, (h) o0Var));
            }
            return new j2(iVar);
        }
        c0 c0Var2 = this.f97274b;
        return c0Var2 != null ? new n2(true, 1, (h) c0Var2) : new n2(true, 0, (h) this.f97273a);
    }
}
