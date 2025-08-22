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
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f95885a;

    /* renamed from: b  reason: collision with root package name */
    private g0 f95886b;

    /* renamed from: c  reason: collision with root package name */
    private h0 f95887c;

    /* renamed from: d  reason: collision with root package name */
    private b f95888d;

    /* renamed from: e  reason: collision with root package name */
    private b f95889e;

    /* renamed from: f  reason: collision with root package name */
    private n f95890f;

    /* renamed from: g  reason: collision with root package name */
    private h0 f95891g;

    /* renamed from: h  reason: collision with root package name */
    private z f95892h;

    /* renamed from: i  reason: collision with root package name */
    private h0 f95893i;

    public f(g0 g0Var, h0 h0Var, b bVar, b bVar2, n nVar, h0 h0Var2, z zVar, h0 h0Var3) {
        if (!(bVar2 == null && h0Var2 == null) && (bVar2 == null || h0Var2 == null)) {
            throw new IllegalArgumentException("digestAlgorithm and authAttrs must be set together");
        }
        this.f95885a = new t((long) J(g0Var));
        this.f95886b = g0Var;
        this.f95888d = bVar;
        this.f95889e = bVar2;
        this.f95887c = h0Var;
        this.f95890f = nVar;
        this.f95891g = h0Var2;
        this.f95892h = zVar;
        this.f95893i = h0Var3;
    }

    private f(f0 f0Var) {
        this.f95885a = (t) f0Var.c0(0);
        h c02 = f0Var.c0(1);
        int i10 = 2;
        if (c02 instanceof n0) {
            this.f95886b = g0.Q((n0) c02, false);
            c02 = f0Var.c0(2);
            i10 = 3;
        }
        this.f95887c = h0.Z(c02);
        int i11 = i10 + 1;
        this.f95888d = b.K(f0Var.c0(i10));
        int i12 = i11 + 1;
        h c03 = f0Var.c0(i11);
        if (c03 instanceof n0) {
            this.f95889e = b.L((n0) c03, false);
            h c04 = f0Var.c0(i12);
            i12++;
            c03 = c04;
        }
        this.f95890f = n.L(c03);
        int i13 = i12 + 1;
        h c05 = f0Var.c0(i12);
        if (c05 instanceof n0) {
            this.f95891g = h0.a0((n0) c05, false);
            int i14 = i13 + 1;
            c05 = f0Var.c0(i13);
            i13 = i14;
        }
        this.f95892h = z.Z(c05);
        if (f0Var.size() > i13) {
            this.f95893i = h0.a0((n0) f0Var.c0(i13), false);
        }
    }

    public static int J(g0 g0Var) {
        int i10 = 0;
        if (g0Var == null) {
            return 0;
        }
        Enumeration c02 = g0Var.K().c0();
        while (true) {
            if (!c02.hasMoreElements()) {
                break;
            }
            Object nextElement = c02.nextElement();
            if (nextElement instanceof n0) {
                n0 n0Var = (n0) nextElement;
                if (n0Var.n() == 2) {
                    i10 = 1;
                } else if (n0Var.n() == 3) {
                    i10 = 3;
                    break;
                }
            }
        }
        if (g0Var.J() != null) {
            Enumeration c03 = g0Var.J().c0();
            while (c03.hasMoreElements()) {
                Object nextElement2 = c03.nextElement();
                if ((nextElement2 instanceof n0) && ((n0) nextElement2).n() == 1) {
                    return 3;
                }
            }
        }
        return i10;
    }

    public static f S(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public static f T(n0 n0Var, boolean z10) {
        return S(f0.b0(n0Var, z10));
    }

    public h0 K() {
        return this.f95891g;
    }

    public b L() {
        return this.f95889e;
    }

    public n Q() {
        return this.f95890f;
    }

    public z V() {
        return this.f95892h;
    }

    public b W() {
        return this.f95888d;
    }

    public g0 X() {
        return this.f95886b;
    }

    public h0 Y() {
        return this.f95887c;
    }

    public h0 Z() {
        return this.f95893i;
    }

    public t a0() {
        return this.f95885a;
    }

    public c0 o() {
        i iVar = new i(9);
        iVar.a(this.f95885a);
        g0 g0Var = this.f95886b;
        if (g0Var != null) {
            iVar.a(new n2(false, 0, (h) g0Var));
        }
        iVar.a(this.f95887c);
        iVar.a(this.f95888d);
        b bVar = this.f95889e;
        if (bVar != null) {
            iVar.a(new n2(false, 1, (h) bVar));
        }
        iVar.a(this.f95890f);
        h0 h0Var = this.f95891g;
        if (h0Var != null) {
            iVar.a(new n2(false, 2, (h) h0Var));
        }
        iVar.a(this.f95892h);
        h0 h0Var2 = this.f95893i;
        if (h0Var2 != null) {
            iVar.a(new n2(false, 3, (h) h0Var2));
        }
        return new i1(iVar);
    }
}
