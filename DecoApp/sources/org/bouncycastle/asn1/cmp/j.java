package org.bouncycastle.asn1.cmp;

import gn.l;
import gn.m;
import gn.p;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private f f95730a;

    /* renamed from: b  reason: collision with root package name */
    private l f95731b;

    /* renamed from: c  reason: collision with root package name */
    private p f95732c;

    public j(f fVar) {
        this(fVar, (l) null, (p) null);
    }

    public j(f fVar, l lVar, p pVar) {
        if (fVar != null) {
            this.f95730a = fVar;
            this.f95731b = lVar;
            this.f95732c = pVar;
            return;
        }
        throw new IllegalArgumentException("'certOrEncCert' cannot be null");
    }

    public j(f fVar, m mVar, p pVar) {
        if (fVar != null) {
            this.f95730a = fVar;
            this.f95731b = mVar != null ? new l(mVar) : null;
            this.f95732c = pVar;
            return;
        }
        throw new IllegalArgumentException("'certOrEncCert' cannot be null");
    }

    private j(f0 f0Var) {
        c0 c0Var;
        this.f95730a = f.L(f0Var.c0(0));
        if (f0Var.size() >= 2) {
            if (f0Var.size() == 2) {
                n0 k02 = n0.k0(f0Var.c0(1));
                int n10 = k02.n();
                c0Var = k02.m0();
                if (n10 == 0) {
                    this.f95731b = l.J(c0Var);
                    return;
                }
            } else {
                this.f95731b = l.J(n0.k0(f0Var.c0(1)).m0());
                c0Var = n0.k0(f0Var.c0(2)).m0();
            }
            this.f95732c = p.K(c0Var);
        }
    }

    public static j K(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public f J() {
        return this.f95730a;
    }

    public l L() {
        return this.f95731b;
    }

    public p Q() {
        return this.f95732c;
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95730a);
        l lVar = this.f95731b;
        if (lVar != null) {
            iVar.a(new n2(true, 0, (h) lVar));
        }
        p pVar = this.f95732c;
        if (pVar != null) {
            iVar.a(new n2(true, 1, (h) pVar));
        }
        return new j2(iVar);
    }
}
