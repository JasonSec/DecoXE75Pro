package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.c;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.s0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f97040a;

    /* renamed from: b  reason: collision with root package name */
    private final c f97041b;

    /* renamed from: c  reason: collision with root package name */
    private final f0 f97042c;

    /* renamed from: d  reason: collision with root package name */
    private final n f97043d;

    public b(n nVar) {
        this((org.bouncycastle.asn1.x509.b) null, (c) null, (i[]) null, nVar);
    }

    private b(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 4) {
            throw new IllegalArgumentException("wrong sequence size in constructor: " + f0Var.size());
        }
        org.bouncycastle.asn1.x509.b bVar = null;
        c cVar = null;
        f0 f0Var2 = null;
        for (int i10 = 0; i10 < f0Var.size() - 1; i10++) {
            h c02 = f0Var.c0(i10);
            if (c02 instanceof n0) {
                n0 k02 = n0.k0(c02);
                int n10 = k02.n();
                if (n10 == 0) {
                    bVar = org.bouncycastle.asn1.x509.b.L(k02, false);
                } else if (n10 == 1) {
                    cVar = c.L(k02, false);
                } else if (n10 == 2) {
                    f0Var2 = f0.b0(k02, false);
                } else {
                    throw new IllegalArgumentException("invalid tag no in constructor: " + k02.n());
                }
            }
        }
        this.f97040a = bVar;
        this.f97041b = cVar;
        this.f97042c = f0Var2;
        this.f97043d = n.L(f0Var.c0(f0Var.size() - 1));
    }

    public b(org.bouncycastle.asn1.x509.b bVar, c cVar, i[] iVarArr, n nVar) {
        this.f97040a = bVar;
        this.f97041b = cVar;
        this.f97042c = iVarArr != null ? new j2((h[]) iVarArr) : null;
        this.f97043d = nVar;
    }

    public b(org.bouncycastle.asn1.x509.b bVar, i[] iVarArr, n nVar) {
        this(bVar, (c) null, iVarArr, nVar);
    }

    public static b L(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public org.bouncycastle.asn1.x509.b J() {
        return this.f97040a;
    }

    public org.bouncycastle.asn1.x509.b K() {
        org.bouncycastle.asn1.x509.b bVar = this.f97040a;
        if (bVar != null) {
            return bVar;
        }
        if (this.f97043d.K().T(k.f95922u4)) {
            s0 V = s0.V(this.f97043d.J());
            if (V.T().K().T(s.B6)) {
                return j.Q(V.T()).S().J();
            }
            throw new IllegalStateException("cannot parse time stamp");
        }
        throw new IllegalStateException("cannot identify algorithm identifier for digest");
    }

    public i[] Q() {
        f0 f0Var = this.f97042c;
        if (f0Var == null) {
            return null;
        }
        int size = f0Var.size();
        i[] iVarArr = new i[size];
        for (int i10 = 0; i10 != size; i10++) {
            iVarArr[i10] = i.K(this.f97042c.c0(i10));
        }
        return iVarArr;
    }

    public n S() {
        return this.f97043d;
    }

    public c0 o() {
        i iVar = new i(4);
        org.bouncycastle.asn1.x509.b bVar = this.f97040a;
        if (bVar != null) {
            iVar.a(new n2(false, 0, (h) bVar));
        }
        c cVar = this.f97041b;
        if (cVar != null) {
            iVar.a(new n2(false, 1, (h) cVar));
        }
        f0 f0Var = this.f97042c;
        if (f0Var != null) {
            iVar.a(new n2(false, 2, (h) f0Var));
        }
        iVar.a(this.f97043d);
        return new j2(iVar);
    }
}
