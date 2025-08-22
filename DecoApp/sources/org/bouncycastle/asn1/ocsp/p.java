package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.u1;
import org.bouncycastle.asn1.x509.z;

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96679a;

    /* renamed from: b  reason: collision with root package name */
    private c f96680b;

    /* renamed from: c  reason: collision with root package name */
    private o f96681c;

    /* renamed from: d  reason: collision with root package name */
    private o f96682d;

    /* renamed from: e  reason: collision with root package name */
    private z f96683e;

    private p(f0 f0Var) {
        n0 n0Var;
        this.f96679a = b.K(f0Var.c0(0));
        this.f96680b = c.J(f0Var.c0(1));
        this.f96681c = o.d0(f0Var.c0(2));
        if (f0Var.size() > 4) {
            this.f96682d = o.e0((n0) f0Var.c0(3), true);
            n0Var = (n0) f0Var.c0(4);
        } else if (f0Var.size() > 3) {
            n0Var = (n0) f0Var.c0(3);
            if (n0Var.n() == 0) {
                this.f96682d = o.e0(n0Var, true);
                return;
            }
        } else {
            return;
        }
        this.f96683e = z.Y(n0Var, true);
    }

    public p(b bVar, c cVar, o oVar, o oVar2, u1 u1Var) {
        this(bVar, cVar, oVar, oVar2, z.X(u1Var));
    }

    public p(b bVar, c cVar, o oVar, o oVar2, z zVar) {
        this.f96679a = bVar;
        this.f96680b = cVar;
        this.f96681c = oVar;
        this.f96682d = oVar2;
        this.f96683e = zVar;
    }

    public static p L(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public static p Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, z10));
    }

    public b J() {
        return this.f96679a;
    }

    public c K() {
        return this.f96680b;
    }

    public o S() {
        return this.f96682d;
    }

    public z T() {
        return this.f96683e;
    }

    public o V() {
        return this.f96681c;
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f96679a);
        iVar.a(this.f96680b);
        iVar.a(this.f96681c);
        o oVar = this.f96682d;
        if (oVar != null) {
            iVar.a(new n2(true, 0, (h) oVar));
        }
        z zVar = this.f96683e;
        if (zVar != null) {
            iVar.a(new n2(true, 1, (h) zVar));
        }
        return new j2(iVar);
    }
}
