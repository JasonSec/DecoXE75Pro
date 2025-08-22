package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f97058a;

    /* renamed from: b  reason: collision with root package name */
    private y f97059b;

    /* renamed from: c  reason: collision with root package name */
    private h f97060c;

    /* renamed from: d  reason: collision with root package name */
    private t f97061d;

    /* renamed from: e  reason: collision with root package name */
    private o f97062e;

    /* renamed from: f  reason: collision with root package name */
    private a f97063f;

    /* renamed from: g  reason: collision with root package name */
    private f f97064g;

    /* renamed from: h  reason: collision with root package name */
    private t f97065h;

    /* renamed from: i  reason: collision with root package name */
    private b0 f97066i;

    /* renamed from: j  reason: collision with root package name */
    private z f97067j;

    private j(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97058a = t.Z(d02.nextElement());
        this.f97059b = y.e0(d02.nextElement());
        this.f97060c = h.L(d02.nextElement());
        this.f97061d = t.Z(d02.nextElement());
        this.f97062e = o.d0(d02.nextElement());
        f c02 = f.c0(false);
        while (true) {
            this.f97064g = c02;
            while (d02.hasMoreElements()) {
                w wVar = (w) d02.nextElement();
                if (wVar instanceof n0) {
                    n0 n0Var = (n0) wVar;
                    int n10 = n0Var.n();
                    if (n10 == 0) {
                        this.f97066i = b0.L(n0Var, true);
                    } else if (n10 == 1) {
                        this.f97067j = z.Y(n0Var, false);
                    } else {
                        throw new IllegalArgumentException("Unknown tag value " + n0Var.n());
                    }
                } else if ((wVar instanceof f0) || (wVar instanceof a)) {
                    this.f97063f = a.J(wVar);
                } else if (wVar instanceof f) {
                    c02 = f.a0(wVar);
                } else if (wVar instanceof t) {
                    this.f97065h = t.Z(wVar);
                }
            }
            return;
        }
    }

    public j(y yVar, h hVar, t tVar, o oVar, a aVar, f fVar, t tVar2, b0 b0Var, z zVar) {
        this.f97058a = new t(1);
        this.f97059b = yVar;
        this.f97060c = hVar;
        this.f97061d = tVar;
        this.f97062e = oVar;
        this.f97063f = aVar;
        this.f97064g = fVar;
        this.f97065h = tVar2;
        this.f97066i = b0Var;
        this.f97067j = zVar;
    }

    public static j Q(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public a J() {
        return this.f97063f;
    }

    public z K() {
        return this.f97067j;
    }

    public o L() {
        return this.f97062e;
    }

    public h S() {
        return this.f97060c;
    }

    public t T() {
        return this.f97065h;
    }

    public f V() {
        return this.f97064g;
    }

    public y W() {
        return this.f97059b;
    }

    public t X() {
        return this.f97061d;
    }

    public b0 Y() {
        return this.f97066i;
    }

    public t Z() {
        return this.f97058a;
    }

    public c0 o() {
        i iVar = new i(10);
        iVar.a(this.f97058a);
        iVar.a(this.f97059b);
        iVar.a(this.f97060c);
        iVar.a(this.f97061d);
        iVar.a(this.f97062e);
        a aVar = this.f97063f;
        if (aVar != null) {
            iVar.a(aVar);
        }
        f fVar = this.f97064g;
        if (fVar != null && fVar.d0()) {
            iVar.a(this.f97064g);
        }
        t tVar = this.f97065h;
        if (tVar != null) {
            iVar.a(tVar);
        }
        b0 b0Var = this.f97066i;
        if (b0Var != null) {
            iVar.a(new n2(true, 0, (h) b0Var));
        }
        z zVar = this.f97067j;
        if (zVar != null) {
            iVar.a(new n2(false, 1, (h) zVar));
        }
        return new j2(iVar);
    }
}
